package net.ron.zam.registry;

import net.ron.zam.platform.Services;
import net.ron.zam.util.RegistryEntry;

import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.advancement.CaseAdvancementTrigger;

public final class ZAMCriteriaTriggers {
    public static final RegistryEntry<CaseAdvancementTrigger> CASE = register("case", CaseAdvancementTrigger::new);

    public static <T extends CriterionTrigger<?>> RegistryEntry<T> register(String name, java.util.function.Supplier<T> trigger) {
        return Services.PLATFORM.register(BuiltInRegistries.TRIGGER_TYPES, ZAMMod.id(name), trigger);
    }

    public static void registerCriteriaTriggers() {
        ZAMMod.LOGGER.info("Registering Criteria Triggers for {}", ZAMMod.MOD_ID);
    }
}