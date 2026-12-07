package net.wensc.mitemod.child.mixin.entity;

import net.minecraft.Entity;
import net.minecraft.EntityArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityArrow.class)
public class EntityArrowMixin {

    @Shadow
    public Entity shootingEntity;

    // 箭的出生点前移偏移对于 hitbox 极小的缩小玩家会导致判定未命中，改为从射手实际位置发射
    @Redirect(
        method = "<init>(Lnet/minecraft/World;Lnet/minecraft/EntityLivingBase;Lnet/minecraft/EntityLivingBase;FFLnet/minecraft/ItemArrow;Z)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityArrow;setLocationAndAngles(DDDFF)V")
    )
    private void redirectSetLocationAndAngles(EntityArrow instance, double x, double y, double z, float yaw, float pitch)
    {
        Entity shooter = this.shootingEntity;
        if (shooter != null)
        {
            instance.setLocationAndAngles(shooter.posX, y, shooter.posZ, yaw, pitch);
        }
        else
        {
            instance.setLocationAndAngles(x, y, z, yaw, pitch);
        }
    }
}
