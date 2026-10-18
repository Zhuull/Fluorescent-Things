package com.zhuul.fluorescentthings.blocks.functional.common;

/**
 * Which features a crafting machine uses. Chain the {@code with*} methods on {@link #DEFAULT} to override only
 * what you need, e.g. {@code CraftingFeatures.DEFAULT.withInputs(2).withoutSideConfig()}.
 * <p>
 * Upgrades (including the redstone control, which comes with the REDSTONE upgrade) are not here: they are
 * declared with the list of {@code UpgradeSlotSpec} passed to the machine constructor.
 * <p>
 * Slot layout: [inputs][outputs][battery (optional)][upgrades].
 *
 * @param batterySlot a slot where an energy item (battery) can be put to charge the machine
 * @param sideConfig  faces can be configured (none / input / output / both) and auto output is available.
 *                    Without it, every face is "both" and there is no side panel.
 */
public record CraftingFeatures(int inputSlots, int outputSlots, boolean batterySlot, boolean sideConfig) {

    public static final CraftingFeatures DEFAULT = new CraftingFeatures(1, 1, true, true);

    public CraftingFeatures withInputs(int v) {
        return new CraftingFeatures(v, outputSlots, batterySlot, sideConfig);
    }

    public CraftingFeatures withOutputs(int v) {
        return new CraftingFeatures(inputSlots, v, batterySlot, sideConfig);
    }

    public CraftingFeatures withoutBatterySlot() {
        return new CraftingFeatures(inputSlots, outputSlots, false, sideConfig);
    }

    public CraftingFeatures withoutSideConfig() {
        return new CraftingFeatures(inputSlots, outputSlots, batterySlot, false);
    }

    /** Number of machine slots placed before the upgrade slots. */
    public int leadingSlots() {
        return inputSlots + outputSlots + (batterySlot ? 1 : 0);
    }
}