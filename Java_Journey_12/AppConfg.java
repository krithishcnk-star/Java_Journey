
class AppConfig {

    static String appName;
    static String version;
    static int maxSessions;

    // Static block
    static {
        appName = "Student Management System";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Configuration Initialized");
    }

    // Display configuration details
    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    // Check supported version
    static boolean isVersionSupported(String v) {
        return version.equals(v);
    }

    public static void main(String[] args) {

        AppConfig.displayConfig();

        System.out.println();

        String checkVersion = "2.0";

        if (AppConfig.isVersionSupported(checkVersion)) {
            System.out.println(checkVersion + " is supported");
        } else {
            System.out.println(checkVersion + " is not supported");
        }
    }
}
