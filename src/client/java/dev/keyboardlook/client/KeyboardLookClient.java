package dev.keyboardlook.client;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KeyboardLookClient implements ClientModInitializer {
	public static final String MOD_ID = "keyboardlook";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static KeyMapping lookLeft;
	private static KeyMapping lookRight;
	private static KeyMapping lookUp;
	private static KeyMapping lookDown;

	@Override
	public void onInitializeClient() {
		KeyboardLookConfig.load();

		// Shows up as its own section in Options > Controls > Key Binds.
		KeyMapping.Category category = KeyMapping.Category.register(
				Identifier.fromNamespaceAndPath(MOD_ID, "main"));

		lookLeft = register("look_left", InputConstants.KEY_J, category);
		lookRight = register("look_right", InputConstants.KEY_L, category);
		lookUp = register("look_up", InputConstants.KEY_I, category);
		lookDown = register("look_down", InputConstants.KEY_K, category);

		ClientTickEvents.END_CLIENT_TICK.register(KeyboardLookClient::onEndTick);
	}

	private static KeyMapping register(String name, int defaultKey, KeyMapping.Category category) {
		return KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key." + MOD_ID + "." + name,
				InputConstants.Type.KEYBOARD,
				defaultKey,
				category));
	}

	private static void onEndTick(Minecraft client) {
		LocalPlayer player = client.player;
		// Only turn while actually playing (no inventory, chat, pause menu...).
		if (player == null || client.gui.screen() != null) {
			return;
		}

		// Speed is stored in degrees per second; the tick runs 20 times per second.
		float step = KeyboardLookConfig.speed / 20.0F;

		float yaw = 0.0F;
		float pitch = 0.0F;
		if (lookRight.isDown()) yaw += step;
		if (lookLeft.isDown()) yaw -= step;
		if (lookDown.isDown()) pitch += step;
		if (lookUp.isDown()) pitch -= step;
		if (KeyboardLookConfig.invertY) pitch = -pitch;

		if (yaw == 0.0F && pitch == 0.0F) {
			return;
		}

		// Only touch the current rotation (not the "old" one), so the game's normal
		// per-frame interpolation between ticks keeps the motion smooth.
		player.setYRot(player.getYRot() + yaw);
		player.setXRot(Mth.clamp(player.getXRot() + pitch, -90.0F, 90.0F));
	}
}
