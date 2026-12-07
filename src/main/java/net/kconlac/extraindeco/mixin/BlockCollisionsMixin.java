package net.kconlac.extraindeco.mixin;

import net.minecraft.core.Cursor3D;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockCollisions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BlockCollisions.class)
public abstract class BlockCollisionsMixin {

	@Redirect(method = "computeNext", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Cursor3D;getNextType()I"))
	private int extraindeco$treatEdgesAsFaces(Cursor3D cursor) {
		return Math.min(cursor.getNextType(), Cursor3D.TYPE_FACE);
	}

	@Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;floor(D)I", ordinal = 2))
	private int extraindeco$expandMinY(double value) {
		return Mth.floor(value) - 2;
	}

	@Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;floor(D)I", ordinal = 3))
	private int extraindeco$expandMaxY(double value) {
		return Mth.floor(value) + 2;
	}
}
