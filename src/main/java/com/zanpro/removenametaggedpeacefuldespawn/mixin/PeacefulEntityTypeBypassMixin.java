package com.zanpro.removenametaggedpeacefuldespawn.mixin;

import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Minecraft 26.2 rejects hostile entity types in Peaceful before saved NBT is
 * fully restored. That means a nametag check on the Mob instance is too late.
 *
 * This mixin deliberately lets entity objects be created in Peaceful. The
 * companion ServerLevel mixin then enforces the real Peaceful rule using the
 * actual entity instance: unnamed hostile entities are blocked, custom-named
 * hostile entities are allowed to exist.
 */
@Mixin(EntityType.class)
public abstract class PeacefulEntityTypeBypassMixin {

    @Inject(method = "isAllowedInPeaceful()Z", at = @At("HEAD"), cancellable = true)
    private void removenametaggedpeacefuldespawn$allowCreationSoNamedEntitiesCanBeChecked(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
