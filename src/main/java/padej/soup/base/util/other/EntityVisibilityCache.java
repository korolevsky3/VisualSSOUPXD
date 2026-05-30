package padej.soup.base.util.other;

public final class EntityVisibilityCache {

    private static final float STEP = 0.05f;
    private static final float MIN  = 0.0f;
    private static final float MAX  = 3.0f;

    private static boolean active = false;
    private static float pad = 0.5f;

    private EntityVisibilityCache() {
    }

    public static boolean isActive() {
        return active;
    }

    public static float getPad() {
        return pad;
    }

    public static void toggle() {
        active = !active;
    }

    public static void inc() {
        pad = Math.min(MAX, pad + STEP);
    }

    public static void dec() {
        pad = Math.max(MIN, pad - STEP);
    }
}
