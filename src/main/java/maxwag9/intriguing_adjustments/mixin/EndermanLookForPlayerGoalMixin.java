package maxwag9.intriguing_adjustments.mixin;

import maxwag9.intriguing_adjustments.config.IntriguingAdjustmentsConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.entity.monster.EnderMan$EndermanLookForPlayerGoal")
public abstract class EndermanLookForPlayerGoalMixin {
    @Shadow
    @Final
    private EnderMan enderman;

    @Shadow
    @Final
    private TargetingConditions startAggroTargetConditions;

    @Shadow
    private Player pendingTarget;

    @Inject(
            method = "canUse",
            at = @At("HEAD"),
            cancellable = true
    )
    private void intriguingAdjustments$findPlayersAtConfiguredRange(
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (!(this.enderman.level() instanceof ServerLevel serverLevel)) {
            cir.setReturnValue(false);
            return;
        }

        int configuredRange =
                IntriguingAdjustmentsConfig.getEndermanGazeRange();

        double range = configuredRange == 0
                ? Double.POSITIVE_INFINITY
                : configuredRange;

        this.startAggroTargetConditions.range(range);

        Player nearestPlayer = null;
        double nearestDistance = Double.POSITIVE_INFINITY;

        for (Player player : serverLevel.players()) {
            if (!this.startAggroTargetConditions.test(
                    serverLevel,
                    this.enderman,
                    player
            )) {
                continue;
            }

            double distance = this.enderman.distanceToSqr(player);

            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestPlayer = player;
            }
        }

        this.pendingTarget = nearestPlayer;
        cir.setReturnValue(nearestPlayer != null);
    }

    @ModifyConstant(
            method = "start",
            constant = @Constant(intValue = 5)
    )
    private int intriguingAdjustments$changeActivationTime(int original) {
        return IntriguingAdjustmentsConfig.getEndermanActivationTicks();
    }
}