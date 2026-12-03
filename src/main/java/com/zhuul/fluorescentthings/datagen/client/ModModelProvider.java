package com.zhuul.fluorescentthings.datagen.client;

import java.util.function.Function;
import java.util.stream.Stream;

import org.jetbrains.annotations.NotNull;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.food.FluorescentBerryBushBlock;
import com.zhuul.fluorescentthings.blocks.food.FluorescentWheatBlock;
import com.zhuul.fluorescentthings.component.ModDataComponents;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.armor.ModArmorMaterials;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.blockstates.Variant;
import net.minecraft.client.data.models.blockstates.VariantProperties;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ConditionalItemModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.HasComponent;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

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
        itemModels.generateFlatItem(ModItems.FLUORESCENT_BREAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_MELON_SLICE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_MELON_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_WHEAT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_BERRY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_STEAK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_STEAK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_PORKCHOP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_PORKCHOP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_MUTTON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_MUTTON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_CHICKEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_CHICKEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_SALMON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_SALMON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_COD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_RABBIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_COOKED_RABBIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_APPLE.get(), ModelTemplates.FLAT_ITEM);

        //ingredients
        itemModels.generateFlatItem(ModItems.AUTUNITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AUTUNITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAINBOW_FLUORITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAINBOW_FLUORITE_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUORESCENT_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);

        //tools
//        itemModels.generateFlatItem(ModItems.AUTUNITE_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        ItemModel.Unbaked unbakedChisel = ItemModelUtils.plainModel(itemModels.createFlatItemModel(ModItems.AUTUNITE_CHISEL.get(), ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked unbakedUsedChisel = ItemModelUtils.plainModel(itemModels.createFlatItemModel(ModItems.AUTUNITE_CHISEL.get(), "_used", ModelTemplates.FLAT_ITEM));
        itemModels.itemModelOutput.register(ModItems.AUTUNITE_CHISEL.get(),
                new ClientItem(
                        new ConditionalItemModel.Unbaked(new HasComponent(ModDataComponents.COORDINATES.get(), false), unbakedUsedChisel, unbakedChisel),
                        new ClientItem.Properties(false)
                )
        );

        itemModels.generateFlatItem(ModItems.FLUORESCENT_COAL.get(), ModelTemplates.FLAT_ITEM);

        // combat
        itemModels.generateFlatItem(ModItems.AUTUNITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AUTUNITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AUTUNITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AUTUNITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AUTUNITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateFlatItem(ModItems.AUTUNITE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        // Paxels (Pickaxe + Axe + Shovel)
        itemModels.generateFlatItem(ModItems.AUTUNITE_PAXEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_PAXEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_PAXEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_PAXEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        // Shaxes (Axe + Shovel)
        itemModels.generateFlatItem(ModItems.AUTUNITE_SHAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_SHAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_SHAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_SHAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        // Pickaxe+ (Pickaxe + Axe)
        itemModels.generateFlatItem(ModItems.AUTUNITE_PICKAXE_PLUS.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_PICKAXE_PLUS.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_PICKAXE_PLUS.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_PICKAXE_PLUS.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        // Pickovels (Pickaxe + Shovel)
        itemModels.generateFlatItem(ModItems.AUTUNITE_PICKOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.WERNERITE_PICKOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.SCHEELITE_PICKOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.AGRELLITE_PICKOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateFlatItem(ModItems.AUTUNITE_HORSE_ARMOR.get(), ModelTemplates.FLAT_ITEM);

        itemModels.createFlatItemModel(ModItems.FLUORESCENT_BOW.get(), ModelTemplates.BOW);
        itemModels.generateBow(ModItems.FLUORESCENT_BOW.get());

        // AUTUNITE ARMOR
        itemModels.generateTrimmableItem(ModItems.AUTUNITE_HELMET.get(), ModArmorMaterials.AUTUNITE, "helmet", false);
        itemModels.generateTrimmableItem(ModItems.AUTUNITE_CHESTPLATE.get(), ModArmorMaterials.AUTUNITE, "chestplate", false);
        itemModels.generateTrimmableItem(ModItems.AUTUNITE_LEGGINGS.get(), ModArmorMaterials.AUTUNITE, "leggings", false);
        itemModels.generateTrimmableItem(ModItems.AUTUNITE_BOOTS.get(), ModArmorMaterials.AUTUNITE, "boots", false);

        // SCHEELITE ARMOR
        itemModels.generateTrimmableItem(ModItems.SCHEELITE_HELMET.get(), ModArmorMaterials.SCHEELITE, "helmet", false);
        itemModels.generateTrimmableItem(ModItems.SCHEELITE_CHESTPLATE.get(), ModArmorMaterials.SCHEELITE, "chestplate", false);
        itemModels.generateTrimmableItem(ModItems.SCHEELITE_LEGGINGS.get(), ModArmorMaterials.SCHEELITE, "leggings", false);
        itemModels.generateTrimmableItem(ModItems.SCHEELITE_BOOTS.get(), ModArmorMaterials.SCHEELITE, "boots", false);

        // AGRELLITE ARMOR
        itemModels.generateTrimmableItem(ModItems.AGRELLITE_HELMET.get(), ModArmorMaterials.AGRELLITE, "helmet", false);
        itemModels.generateTrimmableItem(ModItems.AGRELLITE_CHESTPLATE.get(), ModArmorMaterials.AGRELLITE, "chestplate", false);
        itemModels.generateTrimmableItem(ModItems.AGRELLITE_LEGGINGS.get(), ModArmorMaterials.AGRELLITE, "leggings", false);
        itemModels.generateTrimmableItem(ModItems.AGRELLITE_BOOTS.get(), ModArmorMaterials.AGRELLITE, "boots", false);

        // WERNERITE ARMOR
        itemModels.generateTrimmableItem(ModItems.WERNERITE_HELMET.get(), ModArmorMaterials.WERNERITE, "helmet", false);
        itemModels.generateTrimmableItem(ModItems.WERNERITE_CHESTPLATE.get(), ModArmorMaterials.WERNERITE, "chestplate", false);
        itemModels.generateTrimmableItem(ModItems.WERNERITE_LEGGINGS.get(), ModArmorMaterials.WERNERITE, "leggings", false);
        itemModels.generateTrimmableItem(ModItems.WERNERITE_BOOTS.get(), ModArmorMaterials.WERNERITE, "boots", false);

        itemModels.generateFlatItem(ModItems.FLUONETHERITE_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLUONETHERITE_BOOTS.get(), ModelTemplates.FLAT_ITEM);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_HELMET.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_CHESTPLATE.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_LEGGINGS.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);
//        itemModels.generateTrimmableItem(ModItems.FLUONETHERITE_BOOTS.get(), ModArmorMaterials.FLUONETHERITE, "fluonetherite", false);

        itemModels.generateFlatItem(ModItems.QUOLL_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);

        // fluids
        itemModels.generateFlatItem(ModItems.FLUORESCENT_WATER_BUCKET.get(), ModelTemplates.FLAT_ITEM);

        //upgrades
        itemModels.generateFlatItem(ModItems.SPEED_UPGRADE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EFFICIENCY_UPGRADE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CAPACITY_UPGRADE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.REDSTONE_UPGRADE.get(), ModelTemplates.FLAT_ITEM);
    }

    private void registerBlocksModels(@NotNull BlockModelGenerators blockModels) {
        blockModels.createTrivialCube(ModBlocks.FLUORESCENT_LAMP.get());
        blockModels.createTrivialCube(ModBlocks.FLUORESCENT_CHISELED_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.FLUONETHERITE_BLOCK.get());

        blockModels.createGlassBlocks(ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(), ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE.get());
        blockModels.createGlassBlocks(ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(), ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE.get());
        blockModels.createGlassBlocks(ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(), ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE.get());
        blockModels.createGlassBlocks(ModBlocks.WERNERITE_FLUORESCENT_GLASS.get(), ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE.get());

        blockModels.createTrivialCube(ModBlocks.AUTUNITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.SCHEELITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.AGRELLITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.WERNERITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_AUTUNITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_WERNERITE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RAINBOW_FLUORITE_BLOCK.get());

        blockModels.createFurnace(ModBlocks.PULVERIZER.get(), TexturedModel.ORIENTABLE_ONLY_TOP);
        blockModels.createFurnace(ModBlocks.FLUORITE_SMELTER.get(), TexturedModel.ORIENTABLE_ONLY_TOP);

        blockModels.createTrivialBlock(ModBlocks.FLUORESCENT_MELON.get(), TexturedModel.COLUMN);
        blockModels.createStems(ModBlocks.FLUORESCENT_MELON_STEM.get(), ModBlocks.FLUORESCENT_ATTACHED_MELON_STEM.get());

        createMineralFarmland(ModBlocks.FLUORESCENT_FARMLAND.get(), blockModels);
        createMineralFarmland(ModBlocks.AUTUNITE_FARMLAND.get(), blockModels);
        createMineralFarmland(ModBlocks.WERNERITE_FARMLAND.get(), blockModels);
        createMineralFarmland(ModBlocks.SCHEELITE_FARMLAND.get(), blockModels);
        createMineralFarmland(ModBlocks.AGRELLITE_FARMLAND.get(), blockModels);

        blockModels.createNormalTorch(ModBlocks.FLUORESCENT_TORCH.get(), ModBlocks.FLUORESCENT_WALL_TORCH.get());

        blockModels.createCropBlock(ModBlocks.FLUORESCENT_WHEAT.get(), FluorescentWheatBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
        createCrossCropBlock(ModBlocks.FLUORESCENT_BERRY_BUSH.get(), FluorescentBerryBushBlock.AGE, blockModels);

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
        blockModels.family(ModBlocks.AUTUNITE_BLOCK.get())
                .door(ModBlocks.AUTUNITE_DOOR.get())
                .trapdoor(ModBlocks.AUTUNITE_TRAPDOOR.get());
        blockModels.family(ModBlocks.SCHEELITE_BLOCK.get())
                .door(ModBlocks.SCHEELITE_DOOR.get())
                .trapdoor(ModBlocks.SCHEELITE_TRAPDOOR.get());
        blockModels.family(ModBlocks.AGRELLITE_BLOCK.get())
                .door(ModBlocks.AGRELLITE_DOOR.get())
                .trapdoor(ModBlocks.AGRELLITE_TRAPDOOR.get());
        blockModels.family(ModBlocks.WERNERITE_BLOCK.get())
                .door(ModBlocks.WERNERITE_DOOR.get())
                .trapdoor(ModBlocks.WERNERITE_TRAPDOOR.get());

        blockModels.woodProvider(ModBlocks.FLUORESCENT_LOG.get()).logWithHorizontal(ModBlocks.FLUORESCENT_LOG.get()).wood(ModBlocks.FLUORESCENT_WOOD.get());
        blockModels.woodProvider(ModBlocks.FLUORESCENT_STRIPPED_LOG.get()).logWithHorizontal(ModBlocks.FLUORESCENT_STRIPPED_LOG.get()).wood(ModBlocks.FLUORESCENT_STRIPPED_WOOD.get());
        blockModels.createTintedLeaves(ModBlocks.FLUORESCENT_LEAVES.get(), TexturedModel.LEAVES, 0x95FFDAFF);
        blockModels.createCrossBlockWithDefaultItem(ModBlocks.FLUORESCENT_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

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
        // Exclure les blocs avec des blockstates/modèles créés manuellement
        return ModBlocks.BLOCKS.getEntries().stream()
                .filter(block -> !block.is(ModBlocks.PHOTONFARM_LENS)
                        && !block.is(ModBlocks.ADVANCED_PHOTONFARM_LENS)
                        && !block.is(ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS)
                        && !block.is(ModBlocks.PEDESTAL)
                        && !block.is(ModBlocks.FLUORESCENT_WATER));
    }

    @Override
    protected @NotNull Stream<? extends Holder<Item>> getKnownItems() {
        // Exclure les items avec des blockstates/modèles créés manuellement
        return ModItems.ITEMS.getEntries().stream().filter(i -> !i.is(ModItems.AUTUNITE_KNIFE) && !i.is(ModItems.WERNERITE_KNIFE) && !i.is(ModItems.SCHEELITE_KNIFE) && !i.is(ModItems.AGRELLITE_KNIFE));
    }

    public void createMineralFarmland(Block block, BlockModelGenerators blockModels) {
        final ResourceLocation FLUORESCENT_FARMLAND_SIDE_TEXTURE = TextureMapping.getBlockTexture(block, "_dirt");
        final ResourceLocation FLUORESCENT_FARMLAND_TOP_TEXTURE = TextureMapping.getBlockTexture(block);
        final ResourceLocation FLUORESCENT_FARMLAND_MOIST_TEXTURE = TextureMapping.getBlockTexture(block, "_moist");
        TextureMapping texturemapping = new TextureMapping().put(TextureSlot.DIRT, FLUORESCENT_FARMLAND_SIDE_TEXTURE).put(TextureSlot.TOP, FLUORESCENT_FARMLAND_TOP_TEXTURE);
        TextureMapping texturemapping1 = new TextureMapping().put(TextureSlot.DIRT, FLUORESCENT_FARMLAND_SIDE_TEXTURE).put(TextureSlot.TOP, FLUORESCENT_FARMLAND_MOIST_TEXTURE);
        ResourceLocation emptyVariant = ModelTemplates.FARMLAND.create(block, texturemapping, blockModels.modelOutput);
        ResourceLocation fullVariant = ModelTemplates.FARMLAND.create(FLUORESCENT_FARMLAND_MOIST_TEXTURE, texturemapping1, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(block)
                        .with(createEmptyOrFullDispatch(BlockStateProperties.MOISTURE, 7, fullVariant, emptyVariant))
        );
    }

    public static <T extends Comparable<T>> PropertyDispatch createEmptyOrFullDispatch(Property<T> property, T minimumValueForFullVariant, ResourceLocation fullVariantModelLocation, ResourceLocation emptyVariantModelLocation) {
        Variant variant = Variant.variant().with(VariantProperties.MODEL, fullVariantModelLocation);
        Variant variant1 = Variant.variant().with(VariantProperties.MODEL, emptyVariantModelLocation);
        return PropertyDispatch.property(property).generate(p -> {
            boolean flag = p.compareTo(minimumValueForFullVariant) >= 0;
            return flag ? variant : variant1;
        });
    }

    private void createCrossCropBlock(Block block, IntegerProperty ageProperty, BlockModelGenerators blockModels) {
        PropertyDispatch properties = PropertyDispatch.property(ageProperty).generate(
                p -> Variant.variant().with(VariantProperties.MODEL, this.createSuffixedVariant(block, "_stage" + p, ModelTemplates.CROSS, TextureMapping::cross, blockModels))
        );
        blockModels.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block).with(properties));
    }

    public ResourceLocation createSuffixedVariant(Block block, String suffix, ModelTemplate modelTemplate, Function<ResourceLocation, TextureMapping> textureMappingGetter, BlockModelGenerators blockModels) {
        return modelTemplate.createWithSuffix(block, suffix, textureMappingGetter.apply(TextureMapping.getBlockTexture(block, suffix)), blockModels.modelOutput);
    }
}