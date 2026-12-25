package com.zoo.rpg;

public class AnimalCareData {
    private float hunger = 100f;      // 0 = רעב מאוד, 100 = שבע
    private float happiness = 75f;    // 0-100
    private float cleanliness = 90f;  // 0-100

    public void tickDecay() {
        hunger = Math.max(0f, hunger - 0.15f);
        cleanliness = Math.max(0f, cleanliness - 0.08f);

        if (hunger > 45f && cleanliness > 45f) {
            happiness = Math.min(100f, happiness + 0.05f);
        } else {
            happiness = Math.max(0f, happiness - 0.2f);
        }
    }

    public void feed(float amount) {
        hunger = Math.min(100f, hunger + amount);
        happiness = Math.min(100f, happiness + 8f);
    }

    public void clean() {
        cleanliness = 100f;
        happiness = Math.min(100f, happiness + 10f);
    }

    public boolean needsAttention() {
        return hunger < 35f || cleanliness < 35f || happiness < 40f;
    }

    public float getHunger() { return hunger; }
    public float getHappiness() { return happiness; }
    public float getCleanliness() { return cleanliness; }
}
