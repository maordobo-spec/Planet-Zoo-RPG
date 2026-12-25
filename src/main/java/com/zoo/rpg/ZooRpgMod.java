package com.zoo.rpg;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod(ZooRpgMod.MODID)
public class ZooRpgMod {
    public static final String MODID = "planetzoorpg";

    private static final Map<UUID, AnimalCareData> CARE_MAP = new HashMap<>();
    private static int tickCounter = 0;

    public ZooRpgMod(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(this::onInteractEntity);
        NeoForge.EVENT_BUS.addListener(this::onServerTick);
    }

    private void onServerTick(ServerTickEvent.Post event) {
        tickCounter++;
        if (tickCounter % 20 != 0) return;

        for (AnimalCareData care : CARE_MAP.values()) {
            care.tickDecay();
        }
    }

    private void onInteractEntity(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getLevel() instanceof ServerLevel serverLevel)) return;
        if (!(event.getTarget() instanceof Animal animal)) return;

        Player player = event.getEntity();
        AnimalCareData care = CARE_MAP.computeIfAbsent(animal.getUUID(), id -> new AnimalCareData());
        ZooSavedData economyData = ZooSavedData.get(serverLevel);

        if (player.isShiftKeyDown()) {
            care.clean();
            economyData.economy.addXp(15);
            economyData.economy.addCoins(10);
        } else {
            care.feed(25f);
            economyData.economy.addXp(25);
            economyData.economy.addCoins(20);
        }

        economyData.setDirty();

        player.displayClientMessage(
                Component.literal(String.format(
                        "רעב: %.0f%% | שמחה: %.0f%% | ניקיון: %.0f%% | כסף: %d | רמה: %d",
                        care.getHunger(),
                        care.getHappiness(),
                        care.getCleanliness(),
                        economyData.economy.getCoins(),
                        economyData.economy.getLevel()
                )),
                true
        );

        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }

    public static class ZooSavedData extends SavedData {
        private static final String DATA_NAME = MODID + "_economy";
        public final ZooEconomyData economy = new ZooEconomyData();

        public static ZooSavedData get(ServerLevel level) {
            ServerLevel overworld = level.getServer().overworld();
            return overworld.getDataStorage().computeIfAbsent(
                    new Factory<>(ZooSavedData::new, ZooSavedData::load),
                    DATA_NAME
            );
        }

        public static ZooSavedData load(CompoundTag tag, HolderLookup.Provider lookupProvider) {
            ZooSavedData data = new ZooSavedData();
            if (tag.contains("Economy")) {
                data.economy.load(tag.getCompound("Economy"));
            }
            return data;
        }

        @Override
        public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
            tag.put("Economy", economy.save());
            return tag;
        }
    }
}
