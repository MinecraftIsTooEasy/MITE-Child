package net.wensc.mitemod.child.mixin.entity;

import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = EntityLivingBase.class, priority = 2000)
public class EntityLivingBaseMixin {

    @Redirect(method = "onDeathUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityLivingBase;isChild()Z"))
    public boolean isChildOnDeathUpdate(EntityLivingBase entityLivingBase)
    {
        // 解决缩小后不掉落经验：其他 mod 可能注入同一注入点，提高 priority 保证本注入生效
        if(entityLivingBase instanceof EntityPlayer)
        {
            return false;
        }

        return entityLivingBase.isChild();
    }

    @Redirect(method = "onDeath", at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityLivingBase;isChild()Z"))
    public boolean isChildOnDeath(EntityLivingBase entityLivingBase)
    {
        // 解决缩小后不掉落物品问题
        if(entityLivingBase instanceof EntityPlayer)
        {
            return false;
        }

        return entityLivingBase.isChild();
    }
}
