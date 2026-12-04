package net.ron.zam.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.Optional;

public class SeaJellyItem extends AirTimeIncreasingItem {

    public SeaJellyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        if (!(state.getBlock() instanceof WeatheringCopper weatheringCopper)) {
            return InteractionResult.PASS;
        }

        Optional<BlockState> nextState = weatheringCopper.getNext(state);

        if (nextState.isEmpty()) {
            return InteractionResult.PASS;
        }

        if (level instanceof ServerLevel serverLevel) {
            if (context.getPlayer() instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, context.getItemInHand());
            }

            serverLevel.setBlock(pos, nextState.get(), 11);
            serverLevel.gameEvent(context.getPlayer(), GameEvent.BLOCK_CHANGE, pos);

            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 16, 0.35, 0.35, 0.35, 0.03);

            serverLevel.sendParticles(ParticleTypes.SPLASH, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 10, 0.35, 0.25, 0.35, 0.06);

            serverLevel.playSound(null, pos, SoundEvents.WET_GRASS_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);

            Player player = context.getPlayer();

            if (!player.getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        if (!BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getPath().equals("copper_golem")) {
            return InteractionResult.PASS;
        }

        WeatheringCopper.WeatherState currentState;
        try {
            Object state = entity.getClass().getMethod("getWeatherState").invoke(entity);
            if (!(state instanceof WeatheringCopper.WeatherState weatherState)) {
                return InteractionResult.PASS;
            }
            currentState = weatherState;
        } catch (ReflectiveOperationException ignored) {
            return InteractionResult.PASS;
        }

        WeatheringCopper.WeatherState nextState = getNextWeatherState(currentState);

        if (nextState == null) {
            return InteractionResult.PASS;
        }

        if (player.level() instanceof ServerLevel serverLevel) {
            try {
                entity.getClass().getMethod("setWeatherState", WeatheringCopper.WeatherState.class)
                        .invoke(entity, nextState);
            } catch (ReflectiveOperationException ignored) {
                return InteractionResult.PASS;
            }
            entity.gameEvent(GameEvent.ENTITY_INTERACT, player);

            serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(), 20,
                    entity.getBbWidth() * 0.6, entity.getBbHeight() * 0.4, entity.getBbWidth() * 0.6, 0.03);
            serverLevel.sendParticles(ParticleTypes.SPLASH, entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(), 12,
                    entity.getBbWidth() * 0.5, entity.getBbHeight() * 0.35, entity.getBbWidth() * 0.5, 0.06);
            serverLevel.playSound(null, entity.blockPosition(), SoundEvents.WET_GRASS_PLACE, SoundSource.NEUTRAL, 1.0F, 1.0F);

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        return InteractionResult.SUCCESS;
    }

    private static WeatheringCopper.WeatherState getNextWeatherState(WeatheringCopper.WeatherState state) {
        return switch (state) {
            case UNAFFECTED -> WeatheringCopper.WeatherState.EXPOSED;
            case EXPOSED -> WeatheringCopper.WeatherState.WEATHERED;
            case WEATHERED -> WeatheringCopper.WeatherState.OXIDIZED;
            case OXIDIZED -> null;
        };
    }
}