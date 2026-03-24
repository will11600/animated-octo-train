package wb.betterThanSilence.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.world.WorldClient;
import net.minecraft.core.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wb.betterThanSilence.AudioConductor;

@Mixin(Minecraft.class)
public final class WorldLifecycleMixin {
	@Unique
	private AudioConductor activeAudioConductor;

	@Inject(method = "run", at = @At(
		value = "INVOKE",
		target = "Lnet/minecraft/core/util/helper/Time;tick()V"
	))
	private void onTick(CallbackInfo ci) {
		if (activeAudioConductor == null) {
			return;
		}

		activeAudioConductor.Update();
	}

	@Inject(method = "changeWorld(Lnet/minecraft/client/world/WorldClient;Ljava/lang/String;Lnet/minecraft/core/entity/player/Player;)V",
		at = @At("TAIL"))
	private void onWorldChanged(WorldClient world, String loadingTitle, Player player, CallbackInfo ci) {
		if (world == null || player == null) {
			activeAudioConductor = null;
			return;
		}
	}
}
