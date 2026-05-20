package com.zhuul.fluorescentthings.compat.jade;

import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElementHelper;

public enum PedestalBlockComponentProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag serverData = accessor.getServerData();

        if (serverData.contains("HasItem")) {
            boolean hasItem = serverData.getBoolean("HasItem");

            if (hasItem) {
                boolean iconFound = false;
                if (serverData.contains("ItemId")) { // Display item icon if available
                    String itemId = serverData.getString("ItemId");
                    try {
                        Item item = BuiltInRegistries.ITEM.getValue(ResourceLocation.parse(itemId));
                        ItemStack itemStack = new ItemStack(item);
                        if (!itemStack.isEmpty()) {
                            iconFound = true;
                            tooltip.add(Component.translatable("jade.fluorescentthings.pedestal.contains"));
                            tooltip.append(IElementHelper.get().item(itemStack, 0.5f));
                            tooltip.append(IElementHelper.get().text(itemStack.getItemName()));

                        }
                    } catch (Exception e) {
                        // Skip if invalid item ID
                    }
                }
                if (!iconFound) {
                    tooltip.add(Component.translatable("jade.fluorescentthings.pedestal.item_detected").withStyle(ChatFormatting.GREEN));
                }
            } else {
                tooltip.add(Component.translatable("jade.fluorescentthings.pedestal.no_item").withStyle(ChatFormatting.GRAY));
            }
        }
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof PedestalBlockEntity pedestalBlockEntity) {
            data.putBoolean("HasItem", pedestalBlockEntity.hasItem());

            // Get item ID (ResourceLocation as String)
            String itemId = pedestalBlockEntity.getItemIdInInventory(0);
            if (itemId != null) {
                data.putString("ItemId", itemId);
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return ResourceLocation.fromNamespaceAndPath("fluorescentthings", "pedestal");
    }
}

