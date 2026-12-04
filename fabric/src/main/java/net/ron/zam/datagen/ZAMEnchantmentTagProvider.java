package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.ron.zam.registry.ZAMEnchantments;

import java.util.concurrent.CompletableFuture;

public class ZAMEnchantmentTagProvider extends FabricTagProvider<Enchantment> {
    public ZAMEnchantmentTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.ENCHANTMENT, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(EnchantmentTags.TREASURE)
                .add(ZAMEnchantments.REELING)
                .add(ZAMEnchantments.DOUBLE_CATCH);
    }
}
