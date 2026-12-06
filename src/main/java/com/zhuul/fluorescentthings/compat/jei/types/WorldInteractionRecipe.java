package com.zhuul.fluorescentthings.compat.jei.types;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.List;

/**
 * An in-world interaction shown in JEI (not a real recipe: built in code by the plugin).
 * Left and right slots show either an item or a fluid: the fluid is used when it is not empty.
 */
public record WorldInteractionRecipe(List<ItemStack> applied, ItemStack target, FluidStack targetFluid,
                                     BlockState displayedBlock, ItemStack result, FluidStack resultFluid) {

    public static WorldInteractionRecipe items(List<ItemStack> applied, ItemStack target, BlockState displayedBlock, ItemStack result) {
        return new WorldInteractionRecipe(applied, target, FluidStack.EMPTY, displayedBlock, result, FluidStack.EMPTY);
    }

    public static WorldInteractionRecipe fluids(List<ItemStack> applied, FluidStack target, BlockState displayedBlock, FluidStack result) {
        return new WorldInteractionRecipe(applied, ItemStack.EMPTY, target, displayedBlock, ItemStack.EMPTY, result);
    }
}
