package dk.tinker.digstapi;

/**
 * Entry point for the digst-api library.
 */
public final class DigstApi {

    private DigstApi() {
    }

    public static String version() {
        return DigstApi.class.getPackage().getImplementationVersion();
    }
}
