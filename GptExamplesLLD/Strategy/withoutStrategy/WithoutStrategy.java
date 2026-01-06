package GptExamplesLLD.Strategy.withoutStrategy;

// This example shows how payment logic is tightly coupled without using Strategy Pattern.
// This is the non-Strategy version — all logic is hardcoded inside PaymentProcessor.
// Adding a new payment type (e.g., "UPI") means modifying this class again -> violates Open/Closed Principle.
// Next, we'll refactor this using the Strategy Pattern (cleaner, extensible design).

class PaymentProcessor {
    public void pay(String type, double amount) {
        if (type.equals("credit")) {
            System.out.println("Paying " + amount + " using Credit Card");
        } else if (type.equals("paypal")) {
            System.out.println("Paying " + amount + " using PayPal");
        } else if (type.equals("cash")) {
            System.out.println("Paying " + amount + " using Cash");
        } else {
            System.out.println("Invalid payment type!");
        }
    }
}

public class WithoutStrategy {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.pay("credit", 100);
        processor.pay("paypal", 200);
        processor.pay("cash", 50);
    }
}
