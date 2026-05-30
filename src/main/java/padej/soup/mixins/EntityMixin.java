package padej.soup.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import padej.soup.api.accessor.IEntity;
import padej.soup.base.QuickImports;
import padej.soup.base.util.other.EntityVisibilityCache;
import padej.soup.implement.features.modules.visuals.Trails;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

@Mixin(Entity.class)
public class EntityMixin implements QuickImports, IEntity {
    @Unique
    private final List<Trails.Trail> trails = new ArrayList<>();

    @Override
    public List<Trails.Trail> getTrails() {
        return trails;
    }

    @ModifyExpressionValue(method = "move", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;isControlledByPlayer()Z"))
    private boolean fixFallDistanceCalculation(boolean original) {
        if ((Object) this == mc.player) {
            return false;
        }

        return original;
    }

    @ModifyReturnValue(method = "getBoundingBox()Lnet/minecraft/util/math/Box;", at = @At("RETURN"))
    private Box soup$widenForPlayers(Box original) {
        try {
            if (!EntityVisibilityCache.isActive()) {
                return original;
            }
            float pad = EntityVisibilityCache.getPad();
            if (pad <= 0.0f) {
                return original;
            }
            Entity self = (Entity) (Object) this;
            if (!(self instanceof PlayerEntity)) {
                return original;
            }
            if (self.getWorld() == null || !self.getWorld().isClient()) {
                return original;
            }
            if (self == mc.player) {
                return original;
            }
            return new Box(
                    original.minX - pad, original.minY, original.minZ - pad,
                    original.maxX + pad, original.maxY, original.maxZ + pad
            );
        } catch (Throwable ignored) {
            return original;
        }
    }
}
