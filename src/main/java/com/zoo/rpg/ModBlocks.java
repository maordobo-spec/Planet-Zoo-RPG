package com.zoo.rpg;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ZooRpgMod.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ZooRpgMod.MODID);

    public static final DeferredBlock<Block> ANIMAL_FEEDER = BLOCKS.register(
            "animal_feeder",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(2.0f)
                    .sound(SoundType.WOOD))
    );

    public static final DeferredItem<BlockItem> ANIMAL_FEEDER_ITEM = ITEMS.register(
            "animal_feeder",
            () -> new BlockItem(ANIMAL_FEEDER.get(), new Item.Properties())
    );

    public static final DeferredBlock<FenceBlock> ENCLOSURE_FENCE = BLOCKS.register(
            "enclosure_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of()
                    .strength(3.0f)
                    .sound(SoundType.METAL))
    );

    public static final DeferredItem<BlockItem> ENCLOSURE_FENCE_ITEM = ITEMS.register(
            "enclosure_fence",
            () -> new BlockItem(ENCLOSURE_FENCE.get(), new Item.Properties())
    );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }
}
