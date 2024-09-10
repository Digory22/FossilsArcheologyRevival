package fossilsarcheology.server.event;


import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.EntityEvent;
import dev.architectury.event.events.common.InteractionEvent;
import fossilsarcheology.Revival;
import fossilsarcheology.mixin.MobAccessor;
import fossilsarcheology.server.block.FABlockRegistry;
import fossilsarcheology.server.entity.ai.AnimalAIFearDinosaur;
import fossilsarcheology.server.entity.prehistoric.EntityPrehistoric;
import fossilsarcheology.server.entity.prehistoric.EntityQuagga;
import fossilsarcheology.server.entity.prehistoric.IScaryDinosaur;
import fossilsarcheology.server.entity.prehistoric.PrehistoricEntityType;
import fossilsarcheology.server.entity.utility.FossilsMammalProperties;
import fossilsarcheology.server.entity.utility.FossilsPlayerProperties;
import fossilsarcheology.server.fabric.EntityProperties;
import fossilsarcheology.server.fabric.event.LivingTickEvent;
import fossilsarcheology.server.item.FAItemRegistry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;

public class FossilLivingEvent {

    public static final UUID ALEX_UUID = UUID.fromString("71363abe-fd03-49c9-940d-aae8b8209b7c");
    private static final Predicate<LivingEntity> ANIMAL_FEAR_DINOSAUR = entity -> entity != null && entity instanceof IScaryDinosaur;

    public FossilLivingEvent() {
        PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
            FossilsPlayerProperties properties = EntityProperties.getProperties(player, FossilsPlayerProperties.class);
            if (world.dimension() == Revival.CONFIG_OPTIONS.dimensionIDDarknessLair && !isBreakableInAnuLair(state) && state.getBlock() != Blocks.OBSIDIAN && state.getBlock() != FABlockRegistry.FAKE_OBSIDIAN && (properties != null && !properties.killedAnu)) {
                player.displayClientMessage(Component.translatable("anu.breakblock"), true);
                return false;
            }

            if (properties != null && properties.killedBiofossilCooldown > 0) {
                return false;
            }

            return true;
        });

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof Animal animal && Revival.CONFIG_OPTIONS.animalsFearDinosaurs) {
                ((MobAccessor) animal).getGoalSelector().addGoal(1, new AnimalAIFearDinosaur(animal, LivingEntity.class, 12.0f, 1.2d, 1.5d, ANIMAL_FEAR_DINOSAUR));
            }
        });

        InteractionEvent.INTERACT_ENTITY.register((player, entity, hand) -> {
            var stack = player.getItemInHand(hand);

            if (stack.is(FAItemRegistry.DINOPEDIA) && entity instanceof Animal animal) {
                FossilsMammalProperties properties = EntityProperties.getProperties(animal, FossilsMammalProperties.class);
                if (properties != null && properties.isPregnant()) {
                    Revival.PEDIA_OBJECT = entity;
                    Revival.PROXY.openPedia();
                }
            }

            return EventResult.pass();
        });

        LivingTickEvent.EVENT.register(entity -> onMob(entity));

        EntityEvent.LIVING_DEATH.register((entity, source) -> {
            onEntityDie(entity);

            return EventResult.pass();
        });
    }

    private boolean isBreakableInAnuLair(BlockState state) {
        return state.getBlock().getDescriptionId().toLowerCase().contains("grave");
    }

    public void onMob(LivingEntity entity) {
        if (entity instanceof Player player) {
            try {
                FossilsPlayerProperties properties = EntityProperties.getProperties(player, FossilsPlayerProperties.class);
                if (properties != null && properties.killedBiofossilCooldown > 0) {
                    properties.killedBiofossilCooldown--;
                }
            } catch (Exception e) {
                Revival.LOGGER.warn("could not instantiate fossils player properties for " + entity.getName());
            }
        }
        if (!entity.isBaby() && entity instanceof Animal animal) {
            try {
                FossilsMammalProperties properties = EntityProperties.getProperties(animal, FossilsMammalProperties.class);
                if (properties != null && properties.embryo != null) {
                    ++properties.embryoProgress;
                    if (properties.embryoProgress >= Revival.CONFIG_OPTIONS.pregnancyTime) {
                        growEntity(properties.embryo, entity);
                        properties.embryoProgress = 0;
                        properties.embryo = null;
                    }
                }
            } catch (Exception e) {
                Revival.LOGGER.warn("could not instantiate fossils entity properties for " + entity.getName());
            }
        }
    }

    public void growEntity(PrehistoricEntityType embryo, LivingEntity entity) {
        float rnd = new Random().nextInt(100);
        Entity birthEntity;
        birthEntity = embryo.invokeClass(entity.level());
        if (embryo == PrehistoricEntityType.DONKEY) {
            if (entity instanceof Donkey) {
                if (rnd < 5) {
                    birthEntity = EntityType.DONKEY.create(entity.level());
                    if (((AbstractHorse) entity).getOwnerUUID() != null) {
                        ((Donkey) birthEntity).setOwnerUUID(((AbstractHorse) entity).getOwnerUUID());
                        ((Donkey) birthEntity).setTamed(true);
                    }
                } else if (rnd < 10) {
                    birthEntity = EntityType.DONKEY.create(entity.level());
                    if (((AbstractHorse) entity).getOwnerUUID() != null) {
                        ((Donkey) birthEntity).setOwnerUUID(((AbstractHorse) entity).getOwnerUUID());
                        ((Donkey) birthEntity).setTamed(true);
                    }
                } else {
                    birthEntity = ((Donkey) entity).getBreedOffspring((ServerLevel) entity.level(), EntityType.DONKEY.create(entity.level()));
                }
            } else {
                Donkey entityHorse = EntityType.DONKEY.create(entity.level());
                birthEntity = entityHorse.getBreedOffspring((ServerLevel) entity.level(), EntityType.DONKEY.create(entity.level()));
            }
        }
        if (embryo == PrehistoricEntityType.HORSE) {
            if (entity instanceof Horse) {
                if (rnd < 5) {
                    birthEntity = EntityType.HORSE.create(entity.level());
                    ((Horse) birthEntity).setVariant(Variant.byId(3));
                    if (((AbstractHorse) entity).getOwnerUUID() != null) {
                        ((Horse) birthEntity).setOwnerUUID(((AbstractHorse) entity).getOwnerUUID());
                        ((Horse) birthEntity).setTamed(true);
                    }
                } else if (rnd < 10) {
                    birthEntity = EntityType.HORSE.create(entity.level());
                    ((Horse) birthEntity).setVariant(Variant.byId(4));
                    if (((AbstractHorse) entity).getOwnerUUID() != null) {
                        ((Horse) birthEntity).setOwnerUUID(((AbstractHorse) entity).getOwnerUUID());
                        ((Horse) birthEntity).setTamed(true);
                    }
                } else {
                    birthEntity = ((Horse) entity).getBreedOffspring((ServerLevel) entity.level(), EntityType.HORSE.create(entity.level()));
                }
            } else {
                Horse entityHorse = EntityType.HORSE.create(entity.level());
                birthEntity = entityHorse.getBreedOffspring((ServerLevel) entity.level(), EntityType.HORSE.create(entity.level()));
            }
        }
        if (embryo == PrehistoricEntityType.LLAMA) {
            if (entity instanceof Llama) {
                if (rnd < 5) {
                    birthEntity = EntityType.LLAMA.create(entity.level());
                    if (((AbstractHorse) entity).getOwnerUUID() != null) {
                        ((Llama) birthEntity).setOwnerUUID(((AbstractHorse) entity).getOwnerUUID());
                        ((Llama) birthEntity).setTamed(true);
                    }
                } else if (rnd < 10) {
                    birthEntity = EntityType.LLAMA.create(entity.level());
                    if (((AbstractHorse) entity).getOwnerUUID() != null) {
                        ((Llama) birthEntity).setOwnerUUID(((AbstractHorse) entity).getOwnerUUID());
                        ((Llama) birthEntity).setTamed(true);
                    }
                } else {
                    birthEntity = ((Llama) entity).getBreedOffspring((ServerLevel) entity.level(), EntityType.LLAMA.create(entity.level()));
                }
            } else {
                Llama entityHorse = EntityType.LLAMA.create(entity.level());
                entityHorse.setVariant(Llama.Variant.byId(entityHorse.getRandom().nextInt(4)));
                birthEntity = entityHorse;
            }
        }
        if (birthEntity instanceof EntityPrehistoric) {
            if (entity.level().getNearestPlayer(entity, 15) != null) {
                ((EntityPrehistoric) birthEntity).setTame(true, true);
                ((EntityPrehistoric) birthEntity).setOwnerUUID(entity.level().getNearestPlayer(entity, 15).getUUID());
            }
        }
        if (birthEntity instanceof EntityQuagga) {
            int d0 = (int) (entity.getAttribute(Attributes.MAX_HEALTH).getBaseValue() + ((EntityQuagga) birthEntity).getAttribute(Attributes.MAX_HEALTH).getBaseValue() + (int) ((EntityQuagga) birthEntity).getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue());
            ((EntityQuagga) birthEntity).getAttribute(Attributes.MAX_HEALTH).setBaseValue(d0 / 3.0D);
            double d2 = entity.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() + ((EntityQuagga) birthEntity).getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() + ((EntityQuagga) birthEntity).getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue();
            ((EntityQuagga) birthEntity).getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(d2 / 3.0D);
        }
        if (birthEntity instanceof EntityPrehistoric) {
            ((EntityPrehistoric) birthEntity).setGender(new Random().nextInt(2));
            ((EntityPrehistoric) birthEntity).setAgeinTicks(0);
            ((EntityPrehistoric) birthEntity).setAgeInDays(0);
        } else if (birthEntity instanceof Animal) {
            ((Animal) birthEntity).setAge(-24000);
        }
        birthEntity.absMoveTo(entity.xo, entity.yo, entity.zo, entity.getYRot(), entity.getXRot());
        for (int var3 = 0; var3 < 7; ++var3) {
            double var4 = entity.getRandom().nextGaussian() * 0.02D;
            double var6 = entity.getRandom().nextGaussian() * 0.02D;
            double var8 = entity.getRandom().nextGaussian() * 0.02D;
            entity.level().addParticle(ParticleTypes.HEART, entity.xo + (double) (entity.getRandom().nextFloat() * entity.getBbWidth() * 2.0F) - (double) entity.getBbWidth(), entity.yo + 0.5D + (double) (entity.getRandom().nextFloat() * entity.getBbHeight()), entity.zo + (double) (entity.getRandom().nextFloat() * entity.getBbWidth() * 2.0F) - (double) entity.getBbWidth(), var4, var6, var8);
        }
        if (!entity.level().isClientSide) {
            entity.level().addFreshEntity(birthEntity);
        }
    }

    public void onEntityDie(LivingEntity entity) {
        if (entity.getUUID().equals(ALEX_UUID)) {
            var itemEntity = new ItemEntity(entity.level(), entity.getX(), entity.getY(), entity.getZ(), new ItemStack(FAItemRegistry.PINKERTON));
            entity.level().addFreshEntity(itemEntity);
        }
    }

}
