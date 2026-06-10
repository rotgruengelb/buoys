package net.rotgruengelb.buoys;

import net.minecraft.resources.Identifier;
import net.rotgruengelb.buoys.platform.Platform;
import net.rotgruengelb.buoys.platform.fabric.FabricPlatform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Buoys {
	public static final String MOD_ID = /*$ mod_id*/ "buoys";
	public static final String MOD_VERSION = /*$ mod_version*/ "2.0.0";
	public static final String MOD_FRIENDLY_NAME = /*$ mod_name*/ "Buoys";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final Platform PLATFORM = createPlatformInstance();

	public static void onInitialize() {
		LOGGER.info("Initializing {} on {}", MOD_ID, Buoys.xplat().loader());
		LOGGER.debug("{}: { version: {}; friendly_name: {} }", MOD_ID, MOD_VERSION, MOD_FRIENDLY_NAME);
	}

	public static void onInitializeClient() {
		LOGGER.info("Initializing {} Client on {}", MOD_ID, Buoys.xplat().loader());
	}

	static Platform xplat() {
		return PLATFORM;
	}

	private static Platform createPlatformInstance() {
		//? fabric {
		return new FabricPlatform();
		//?}
	}

	public static Identifier id(String path) {
		//? > 1.19.2 {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
		//?} <= 1.19.2 {
		/*return new Identifier(MOD_ID, path);
		 *///?}
	}
}
