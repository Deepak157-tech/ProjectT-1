public class Task3_ConfigLoader {

    public static void main(String[] args) {

        int maxUsers = 120;
        double threshold = 75.5;
        boolean featureFlag = true;
        String environment = "PRODUCTION";

        System.out.println("Max Users: " + maxUsers);
        System.out.println("Threshold: " + threshold);
        System.out.println("Feature Enabled: " + featureFlag);
        System.out.println("Environment: " + environment);

        if (maxUsers > threshold) {
            System.out.println("⚠ WARNING: User limit exceeds threshold!");
        }
    }
}
