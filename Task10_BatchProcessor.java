public class Task10_BatchProcessor {

    public static void main(String[] args) {

        int[] records = {10, 20, -1, 30, 999, 40};

        for (int record : records) {

            if (record == -1) {
                System.out.println("Invalid record skipped");
                continue;
            }

            if (record == 999) {
                System.out.println("Critical error! Stopping job");
                break;
            }

            System.out.println("Processing record: " + record);
        }
    }
}
