package net.ron.zam;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ZAMMod {
    public static final String MOD_ID = "zam";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {

    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

}
