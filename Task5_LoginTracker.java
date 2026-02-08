public class Task5_LoginTracker {

    static int totalLogins = 0;
    int sessionId;

    Task5_LoginTracker(int sessionId) {
        this.sessionId = sessionId;
        totalLogins++;

        System.out.println("User logged in | Session ID: " + sessionId);
        System.out.println("Total Logins: " + totalLogins);
    }

    public static void main(String[] args) {
        new Task5_LoginTracker(101);
        new Task5_LoginTracker(102);
        new Task5_LoginTracker(103);
    }
}

