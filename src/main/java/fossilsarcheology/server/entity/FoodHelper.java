package fossilsarcheology.server.entity;

import fossilsarcheology.Revival;
import fossilsarcheology.server.entity.prehistoric.Diet;
import fossilsarcheology.server.util.FoodMappings;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;

public class FoodHelper {

    public static int getMobFoodPoints(LivingEntity entity, Diet diet) {
        if(entity != null){
            int mappingPoints = FoodMappings.INSTANCE.getEntityFoodAmount(entity.getClass(), diet);
            int widthPoints = Math.round(entity.getBbWidth() * entity.getBbHeight() * 10);
            if (mappingPoints == 0 && Revival.CONFIG_OPTIONS.dinoEatModdedMobs) {
                if (entity instanceof Animal && !isAquaticMob(entity)) {
                    if (diet == Diet.OMNIVORE || diet == Diet.CARNIVORE || diet == Diet.PISCCARNIVORE) {
                        return widthPoints;
                    }
                }
                if (diet == Diet.PISCIVORE || diet == Diet.PISCCARNIVORE) {
                    return isAquaticMob(entity) ? widthPoints : 0;
                }
            }
            return mappingPoints;
        }
       return 0;
    }

    private static boolean isAquaticMob(LivingEntity entity) {
        return entity.canBreatheUnderwater() || entity instanceof WaterAnimal || entity instanceof Mob && ((Mob) entity).getNavigation() instanceof WaterBoundPathNavigation;
    }
}
