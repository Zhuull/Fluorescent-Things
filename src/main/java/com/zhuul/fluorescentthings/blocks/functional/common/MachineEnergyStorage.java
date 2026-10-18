package com.zhuul.fluorescentthings.blocks.functional.common;

import net.neoforged.neoforge.energy.EnergyStorage;

public class MachineEnergyStorage extends EnergyStorage {

    private final Runnable onChanged;
    private int lastReceived = 0;
    private int receivedThisTick = 0;

    public MachineEnergyStorage(int capacity, int maxReceive, int maxExtract, int initial, Runnable onChanged) {
        super(capacity, maxReceive, maxExtract, initial);
        this.onChanged = onChanged;
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        int received = super.receiveEnergy(toReceive, simulate);
        if (!simulate && received > 0) {
            receivedThisTick += received;
            onChanged.run();
        }
        return received;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        int extracted = super.extractEnergy(toExtract, simulate);
        if (!simulate && extracted > 0) {
            onChanged.run();
        }
        return extracted;
    }

    /**
     * Remove energy from the buffer for the machine's own needs, ignoring the maxExtract limit.
     */
    public int consumeEnergy(int amount) {
        int consumed = Math.min(this.energy, amount);
        this.energy -= consumed;
        if (consumed > 0) onChanged.run();
        return consumed;
    }

    /**
     * Inject energy bypassing the maxReceive limit. Used for "all-or-nothing"
     * batteries (e.g. EnergeticSheeps wool) that only deliver in single bursts.
     * Excess that overflows the capacity is discarded.
     */
    public int forceReceiveEnergy(int amount) {
        int accepted = Math.min(amount, this.capacity - this.energy);
        if (accepted > 0) {
            this.energy += accepted;
            receivedThisTick += accepted;
            onChanged.run();
        }
        return accepted;
    }

    /**
     * Change the limits (e.g. when a capacity upgrade is inserted or removed).
     * Energy exceeding the new capacity is voided.
     */
    public void updateLimits(int capacity, int maxReceive) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        if (this.energy > this.capacity) {
            this.energy = this.capacity; // void energy over the limit
            onChanged.run();
        }
    }

    public int getMaxReceive() {
        return this.maxReceive;
    }

    /** To be called once per tick: publishes what was received during this tick and starts a new count. */
    public void endTick() {
        lastReceived = receivedThisTick;
        receivedThisTick = 0;
    }

    public int getLastReceived() {
        return lastReceived;
    }

}
