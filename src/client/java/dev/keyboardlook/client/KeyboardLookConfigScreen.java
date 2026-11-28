package dev.keyboardlook.client;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Cloth Config screen with the turn speed slider. Only loaded when Cloth Config is installed. */
public final class KeyboardLookConfigScreen {
	public static Screen create(Screen parent) {
		ConfigBuilder builder = ConfigBuilder.create()
				.setParentScreen(parent)
				.setTitle(Component.translatable("config.keyboardlook.title"))
				.setSavingRunnable(KeyboardLookConfig::save);

		ConfigCategory general = builder.getOrCreateCategory(
				Component.translatable("config.keyboardlook.category.general"));
		ConfigEntryBuilder entries = builder.entryBuilder();

		general.addEntry(entries
				.startIntSlider(Component.translatable("config.keyboardlook.speed"),
						KeyboardLookConfig.speed,
						KeyboardLookConfig.MIN_SPEED,
						KeyboardLookConfig.MAX_SPEED)
				.setDefaultValue(KeyboardLookConfig.DEFAULT_SPEED)
				.setTooltip(Component.translatable("config.keyboardlook.speed.tooltip"))
				.setTextGetter(value -> Component.translatable("config.keyboardlook.speed.value", value))
				.setSaveConsumer(value -> KeyboardLookConfig.speed = value)
				.build());

		general.addEntry(entries
				.startBooleanToggle(Component.translatable("config.keyboardlook.invert_y"),
						KeyboardLookConfig.invertY)
				.setDefaultValue(false)
				.setTooltip(Component.translatable("config.keyboardlook.invert_y.tooltip"))
				.setSaveConsumer(value -> KeyboardLookConfig.invertY = value)
				.build());

		return builder.build();
	}

	private KeyboardLookConfigScreen() {
	}
}
