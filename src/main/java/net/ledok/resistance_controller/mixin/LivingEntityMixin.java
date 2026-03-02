package net.ledok.resistance_controller.mixin;

import net.ledok.resistance_controller.ResistanceControllerConfig;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    /**
     * Modifies the resistance calculation based on the configuration.
     * Vanilla uses a divisor of 25.0F (resulting in 20% reduction per level).
     * We calculate the new divisor as: 500.0F / reductionPercentage.
     * For 5% reduction, the divisor becomes 100.0F.
     */

    @ModifyConstant(method = "getDamageAfterMagicAbsorb", constant = @Constant(intValue = 25))
    private int modifyResistanceInt(int constant) {
        return 500 / Math.max(1, ResistanceControllerConfig.reductionPercentage);
    }

    @ModifyConstant(method = "getDamageAfterMagicAbsorb", constant = @Constant(floatValue = 25.0F))
    private float modifyResistanceFloat(float constant) {
        return 500.0F / Math.max(1, ResistanceControllerConfig.reductionPercentage);
    }
}
