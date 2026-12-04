package net.ron.zam.common.block.banner;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.registry.ZAMBlockEntities;

public class CompletionBannerBlockEntity extends BlockEntity {
    private CustomData customData = CustomData.EMPTY;
    private ItemLore lore = ItemLore.EMPTY;

    public CompletionBannerBlockEntity(BlockPos pos, BlockState state) {
        super(ZAMBlockEntities.COMPLETION_BANNER.get(), pos, state);
    }

    public void setItemComponents(ItemStack stack) {
        this.customData = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        this.lore = stack.getOrDefault(DataComponents.LORE, ItemLore.EMPTY);
        this.setChanged();
    }
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.put("CustomData", CustomData.CODEC.encodeStart(NbtOps.INSTANCE, this.customData).getOrThrow());
        tag.put("Lore", ItemLore.CODEC.encodeStart(NbtOps.INSTANCE, this.lore).getOrThrow());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        this.customData = CustomData.CODEC.parse(NbtOps.INSTANCE, tag.get("CustomData")).result().orElse(CustomData.EMPTY);
        this.lore = ItemLore.CODEC.parse(NbtOps.INSTANCE, tag.get("Lore")).result().orElse(ItemLore.EMPTY);
    }

    @Override
    protected void applyImplicitComponents(DataComponentInput components) {
        super.applyImplicitComponents(components);
        this.customData = components.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        this.lore = components.getOrDefault(DataComponents.LORE, ItemLore.EMPTY);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        if (!this.customData.isEmpty()) {
            components.set(DataComponents.CUSTOM_DATA, this.customData);
        }
        if (!this.lore.lines().isEmpty()) {
            components.set(DataComponents.LORE, this.lore);
        }
    }
}
