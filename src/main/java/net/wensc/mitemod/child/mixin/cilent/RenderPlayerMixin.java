package net.wensc.mitemod.child.mixin.cilent;

import net.minecraft.EntityLivingBase;
import net.minecraft.RenderPlayer;

import org.lwjgl.opengl.GL11;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderPlayer.class)
public class RenderPlayerMixin {

    @Inject(method = "renderEquippedItems(Lnet/minecraft/EntityLivingBase;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/RenderPlayer;renderSpecials(Lnet/minecraft/AbstractClientPlayer;F)V", shift = At.Shift.BEFORE))
    public void renderEquippedItems(EntityLivingBase par1EntityLivingBase, float par2, CallbackInfo ci)
    {
        if(par1EntityLivingBase.isChild())
        {
            GL11.glScalef(0.5F, 0.5F, 0.5F);
            GL11.glTranslatef(0.0F, 1.5F, 0.0F);
        }
    }
}
