package net.rotgruengelb.buoys.util;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class BuoyProperties {

	public static final EnumProperty<ChainBuoyState> CHAIN_BUOY_STATE = EnumProperty.create("chain_buoy_state", ChainBuoyState.class);

	public enum ChainBuoyState implements StringRepresentable {
		UPPER,
		LOWER,
		LOWER_CHAIN_N,
		LOWER_CHAIN_E,
		LOWER_CHAIN_SE,
		LOWER_CHAIN_SW;

		private final String name = name().toLowerCase();

		public boolean isLower() {
			return this != UPPER;
		}

		@Override
		public String getSerializedName() {
			return name;
		}
	}
}
