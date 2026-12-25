package com.zoo.rpg;

import net.minecraft.nbt.CompoundTag;

public class ZooEconomyData {
    private int coins = 500;
    private int xp = 0;
    private int level = 1;

    public int getCoins() { return coins; }
    public int getXp() { return xp; }
    public int getLevel() { return level; }

    public void addCoins(int amount) {
        this.coins = Math.max(0, this.coins + amount);
    }

    public boolean spendCoins(int amount) {
        if (this.coins < amount) return false;
        this.coins -= amount;
        return true;
    }

    public void addXp(int amount) {
        this.xp += amount;
        while (this.xp >= level * 100) {
            this.xp -= level * 100;
            this.level++;
        }
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Coins", coins);
        tag.putInt("Xp", xp);
        tag.putInt("Level", level);
        return tag;
    }

    public void load(CompoundTag tag) {
        this.coins = tag.getInt("Coins");
        this.xp = tag.getInt("Xp");
        this.level = Math.max(1, tag.getInt("Level"));
    }
}
