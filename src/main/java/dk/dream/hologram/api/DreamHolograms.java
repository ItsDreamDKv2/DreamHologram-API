package dk.dream.hologram.api;

public class DreamHolograms {

    private static HologramAPI provider;

    public static HologramAPI getApi() {
        if (provider == null) throw new IllegalStateException("DreamHologram API is not loaded yet.");

        return provider;
    }

    public static boolean isLoaded() {
        return provider != null;
    }

    public static void setProvider(HologramAPI provider) {
        DreamHolograms.provider = provider;
    }

    public static void clearProvider() {
        DreamHolograms.provider = null;
    }
}
