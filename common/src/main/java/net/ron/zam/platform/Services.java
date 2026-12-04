package net.ron.zam.platform;

import net.ron.zam.platform.services.IPlatformHelper;

import java.util.ServiceLoader;

public final class Services {
    public static final IPlatformHelper PLATFORM =
            ServiceLoader.load(IPlatformHelper.class, IPlatformHelper.class.getClassLoader()).findFirst().orElseThrow(
                    () -> new IllegalStateException("No ZAM platform implementation found"));

    private Services() {
    }
}