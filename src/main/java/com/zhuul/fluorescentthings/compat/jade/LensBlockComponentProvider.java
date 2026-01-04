package com.zhuul.fluorescentthings.compat.jade;

import com.zhuul.fluorescentthings.blocks.functional.lens.BaseLensBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElementHelper;

public enum LensBlockComponentProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag serverData = accessor.getServerData();

        if (serverData.contains("CropDetected")) {
            boolean cropDetected = serverData.getBoolean("CropDetected");
            float efficiency = serverData.getFloat("CurrentEfficiency");

            boolean iconFound = false;
            if (cropDetected) {
                if (serverData.contains("DetectedCropId")) { // Display crop item icon if available
                    String cropId = serverData.getString("DetectedCropId");
                    try {
                        Block block = BuiltInRegistries.BLOCK.getValue(ResourceLocation.parse(cropId));
                        if (block != null) {
                            ItemStack blockItem = new ItemStack(block.asItem());
                            if (!blockItem.isEmpty()) {
                                iconFound = true;
                                tooltip.add(IElementHelper.get().item(blockItem, 0.5f));
                                tooltip.append(IElementHelper.get().spacer(1,1));
                                tooltip.append(Component.translatable("jade.fluorescentthings.lens.crop_detected").withStyle(ChatFormatting.GREEN));
                            }
                        }
                    } catch (Exception e) {
                        // Skip if invalid block ID
                    }
                }
                if (!iconFound) {
                    tooltip.add(Component.translatable("jade.fluorescentthings.lens.crop_detected").withStyle(ChatFormatting.GREEN));
                }

                int efficiencyPercent = Math.round(efficiency * 100);
                tooltip.add(Component.translatable("jade.fluorescentthings.lens.efficiency", efficiencyPercent).withStyle(getColor(efficiencyPercent)));
            } else {
                tooltip.add(Component.translatable("jade.fluorescentthings.lens.no_crop").withStyle(ChatFormatting.GRAY));
            }
        }
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof BaseLensBlockEntity lensEntity) {
            data.putBoolean("CropDetected", lensEntity.isCropDetected());
            data.putBoolean("CropMature", lensEntity.isCropMature());
            data.putFloat("CurrentEfficiency", lensEntity.getCurrentEfficiency());

            // Get detected crop ID (ResourceLocation as String)
            if (accessor.getLevel() instanceof ServerLevel serverLevel) {
                String cropId = lensEntity.getDetectedCropId(serverLevel);
                if (cropId != null) {
                    data.putString("DetectedCropId", cropId);
                }
            }
        }
    }

    private static @NotNull ChatFormatting getColor(int efficiencyPercent) {
        ChatFormatting color;
        if (efficiencyPercent >= 80) {
            color = ChatFormatting.GREEN;
        } else if (efficiencyPercent >= 50) {
            color = ChatFormatting.YELLOW;
        } else if (efficiencyPercent >= 25) {
            color = ChatFormatting.GOLD;
        } else if (efficiencyPercent > 0) {
            color = ChatFormatting.RED;
        } else {
            color = ChatFormatting.DARK_RED;
        }
        return color;
    }

    @Override
    public ResourceLocation getUid() {
        return ResourceLocation.fromNamespaceAndPath("fluorescentthings", "lens_block");
    }
}

