public class Task4_TypeCasting {

    public static void main(String[] args) {

        double amount = 459.75;

        int storedAmount = (int) amount;

        System.out.println("Original Amount: " + amount);
        System.out.println("Stored Amount: " + storedAmount);
        System.out.println("Precision Loss: " + (amount - storedAmount));

        int value = 100;
        double newValue = value;
        System.out.println("Implicit Cast Value: " + newValue);
    }
}
