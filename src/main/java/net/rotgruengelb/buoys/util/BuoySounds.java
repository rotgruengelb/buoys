package net.rotgruengelb.buoys.util;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.SoundType;
import net.rotgruengelb.buoys.Buoys;

public class BuoySounds {

	public static final SoundEvent BUOY_BLOCK_BREAK = registerSoundEvent("buoy_block_break");
	public static final SoundEvent BUOY_BLOCK_STEP = registerSoundEvent("buoy_block_step");
	public static final SoundEvent BUOY_BLOCK_PLACE = registerSoundEvent("buoy_block_place");
	public static final SoundEvent BUOY_BLOCK_HIT = registerSoundEvent("buoy_block_hit");
	public static final SoundEvent BUOY_BLOCK_FALL = registerSoundEvent("buoy_block_fall");

	private static SoundEvent registerSoundEvent(String name) {
		Identifier id = Buoys.id(name);
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
	}

	public static class ModSoundGroups {
		public static final SoundType BUOY_BLOCK_SOUNDS = new SoundType(1f, 1f, BUOY_BLOCK_BREAK, BUOY_BLOCK_STEP, BUOY_BLOCK_PLACE, BUOY_BLOCK_HIT, BUOY_BLOCK_FALL);
	}
}
