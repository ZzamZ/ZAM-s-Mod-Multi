package net.ron.zam.registry;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

import java.util.List;

public final class ZAMVillagerTrades {
    private ZAMVillagerTrades() {
    }

    public static void registerOffers() {
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.CARTOGRAPHER, 5, offers ->
                offers.add(ZAMVillagerTrades::randomCaseOffer));
        TradeOfferHelper.registerWanderingTraderOffers(1, offers -> {
            offers.add((entity, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 18),
                    new ItemStack(ZAMItems.CASE_KEY.get()), 3, 1, 0.0F));
            offers.add((entity, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, 2),
                    new ItemStack(ZAMItems.SEA_JELLY.get()), 5, 1, 0.0F));
        });
    }

    private static MerchantOffer randomCaseOffer(Entity entity, RandomSource random) {
        if (!(entity.level() instanceof ServerLevel level)) {
            return null;
        }

        List<Item> cases = level.registryAccess().lookupOrThrow(Registries.ITEM).get(ZAMTags.CASES)
                .map(items -> items.stream().map(Holder::value).toList()).orElseGet(List::of);
        if (cases.isEmpty()) {
            return null;
        }

        ItemStack result = new ItemStack(cases.get(random.nextInt(cases.size())));
        return new MerchantOffer(new ItemCost(Items.EMERALD, 12), result, 8, 30, 0.05F);
    }
}
