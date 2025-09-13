package com.zhuul.fluorescentthings.datagen.client;

import java.util.stream.Stream;

import net.minecraft.client.data.models.model.TexturedModel;
import org.jetbrains.annotations.NotNull;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.component.ModDataComponents;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ConditionalItemModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.HasComponent;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, FluorescentThings.MOD_ID);
    }

    @Override
    protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
        registerItemsModels(itemModels);
        registerBlocksModels(blockModels);
    }

    /* ITEMS */
    private void registerItemsModels(@NotNull ItemModelGenerators itemModels) {
        //food
        itemModels.generateFlatItem(ModItems.FLUORESCENT_STEAK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_STEAK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_BREAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_MELON_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_MELON_SEEDS.get(), ModelTemplates.FLAT_ITEM);

        //ingredients
        itemModels.generateFlatItem(ModItems.GREEN_FLUORITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BLUE_FLUORITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PINK_FLUORITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.YELLOW_FLUORITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GREEN_FLUORITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BLUE_FLUORITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PINK_FLUORITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.YELLOW_FLUORITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);

        //tools
//        itemModels.generateFlatItem(ModItems.FLUORITE_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        ItemModel.Unbaked unbakedChisel = ItemModelUtils.plainModel(itemModels.createFlatItemModel(ModItems.FLUORITE_CHISEL.get(), ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked unbakedUsedChisel = ItemModelUtils.plainModel(itemModels.createFlatItemModel(ModItems.FLUORITE_CHISEL.get(), "_used", ModelTemplates.FLAT_ITEM));
        itemModels.itemModelOutput.register(ModItems.FLUORITE_CHISEL.get(),
                new ClientItem(
                        new ConditionalItemModel.Unbaked(new HasComponent(ModDataComponents.COORDINATES.get(), false), unbakedUsedChisel, unbakedChisel),
                        new ClientItem.Properties(false)
                )
        );

        itemModels.generateFlatItem(ModItems.FLUORESCENT_COAL.get(), ModelTemplates.FLAT_ITEM);

        // combat
        itemModels.generateFlatItem(ModItems.FLUORITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_HAMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORITE_NETHERITE_HAMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateFlatItem(ModItems.FLUORITE_HORSE_ARMOR.get(), ModelTemplates.FLAT_ITEM);

        itemModels.createFlatItemModel(ModItems.FLUORITE_BOW.get(), ModelTemplates.BOW);
        itemModels.generateBow(ModItems.FLUORITE_BOW.get());

        itemModels.generateTrimmableItem(ModItems.FLUORITE_HELMET.get(), ModArmorMaterials.FLUORITE, "helmet", false);
        itemModels.generateTrimmableItem(ModItems.FLUORITE_CHESTPLATE.get(), ModArmorMaterials.FLUORITE, "chestplate", false);
        itemModels.generateTrimmableItem(ModItems.FLUORITE_LEGGINGS.get(), ModArmorMaterials.FLUORITE, "leggings", false);
        itemModels.generateTrimmableItem(ModItems.FLUORITE_BOOTS.get(), ModArmorMaterials.FLUORITE, "boots", false);

        itemModels.generateFlatItem(ModItems.FLUONETHERITE_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_BOOTS.get(), ModelTemplates.FLAT_ITEM);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_HELMET.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_CHESTPLATE.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_LEGGINGS.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_BOOTS.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);

//Example music disc
//        itemModels.generateFlatItem(ModItems.BAR_BRAWL_MUSIC_DISC.get(), ModelTemplates.FLAT_ITEM);
    }

    private void registerBlocksModels(@NotNull BlockModelGenerators blockModels) {
        blockModels.createTrivialCube(ModBlocks.FLUORESCENT_LAMP.get());
        blockModels.createTrivialCube(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.FLUORESCENT_WOOD.get());
        blockModels.createTrivialCube(ModBlocks.FLUONETHERITE_BLOCK.get());

        blockModels.createTrivialCube(ModBlocks.GREEN_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.BLUE_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.PINK_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.YELLOW_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.GREEN_DEEPSLATE_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.BLUE_DEEPSLATE_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.PINK_DEEPSLATE_FLUORITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.YELLOW_DEEPSLATE_FLUORITE_ORE.get());

        blockModels.createTrivialBlock(ModBlocks.FLUORESCENT_MELON.get(), TexturedModel.COLUMN);
        blockModels.createStems(ModBlocks.FLUORESCENT_MELON_STEM.get(), ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.get());

        blockModels.createNormalTorch(ModBlocks.FLUORESCENT_TORCH.get(), ModBlocks.FLUORESCENT_WALL_TORCH.get());

        blockModels.family(ModBlocks.FLUORESCENT_SMOOTH_STONE.get())
                .stairs(ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.get())
                .slab(ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.get())
                .wall(ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get());
        blockModels.family(ModBlocks.FLUORESCENT_COBBLESTONE.get())
                .stairs(ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.get())
                .slab(ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.get())
                .wall(ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get());
        blockModels.family(ModBlocks.FLUORESCENT_STONE.get())
                .stairs(ModBlocks.FLUORESCENT_STAIRS.get())
                .slab(ModBlocks.FLUORESCENT_SLAB.get())
                .button(ModBlocks.FLUORESCENT_STONE_BUTTON.get())
                .pressurePlate(ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE.get());
        blockModels.family(ModBlocks.FLUORESCENT_BRICKS.get())
                .stairs(ModBlocks.FLUORESCENT_BRICK_STAIRS.get())
                .slab(ModBlocks.FLUORESCENT_BRICK_SLAB.get())
                .wall(ModBlocks.FLUORESCENT_BRICK_WALL.get());
        blockModels.family(ModBlocks.GREEN_FLUORITE_BLOCK.get())
                .door(ModBlocks.GREEN_FLUORESCENT_DOOR.get())
                .trapdoor(ModBlocks.GREEN_FLUORESCENT_TRAPDOOR.get());
        blockModels.family(ModBlocks.BLUE_FLUORITE_BLOCK.get())
                .door(ModBlocks.BLUE_FLUORESCENT_DOOR.get())
                .trapdoor(ModBlocks.BLUE_FLUORESCENT_TRAPDOOR.get());
        blockModels.family(ModBlocks.PINK_FLUORITE_BLOCK.get())
                .door(ModBlocks.PINK_FLUORESCENT_DOOR.get())
                .trapdoor(ModBlocks.PINK_FLUORESCENT_TRAPDOOR.get());
        blockModels.family(ModBlocks.YELLOW_FLUORITE_BLOCK.get())
                .door(ModBlocks.YELLOW_FLUORESCENT_DOOR.get())
                .trapdoor(ModBlocks.YELLOW_FLUORESCENT_TRAPDOOR.get());
        blockModels.family(ModBlocks.FLUORESCENT_PLANKS.get())
                .fence(ModBlocks.FLUORESCENT_WOODEN_FENCE.get())
                .fenceGate(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get())
                .stairs(ModBlocks.FLUORESCENT_WOOD_STAIRS.get())
                .slab(ModBlocks.FLUORESCENT_WOOD_SLAB.get())
                .button(ModBlocks.FLUORESCENT_WOOD_BUTTON.get())
                .pressurePlate(ModBlocks.FLUORESCENT_WOOD_PRESSURE_PLATE.get());
    }

    @Override
    protected @NotNull Stream<? extends Holder<Block>> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream();
    }

    @Override
    protected @NotNull Stream<? extends Holder<Item>> getKnownItems() {
        return ModItems.ITEMS.getEntries().stream();
    }
}