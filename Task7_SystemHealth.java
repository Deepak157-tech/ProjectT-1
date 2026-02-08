public class Task7_SystemHealth {

    public static void main(String[] args) {

        int cpuUsed = 65;
        int cpuTotal = 100;

        int memoryUsed = 70;
        int memoryTotal = 100;

        int cpuUsage = (cpuUsed * 100) / cpuTotal;
        int memoryUsage = (memoryUsed * 100) / memoryTotal;

        System.out.println("CPU Usage: " + cpuUsage + "%");
        System.out.println("Memory Usage: " + memoryUsage + "%");

        String status = (cpuUsage < 80 && memoryUsage < 80) ? "HEALTHY" : "CRITICAL";
        System.out.println("System Status: " + status);
    }
}
