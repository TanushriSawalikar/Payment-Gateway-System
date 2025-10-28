// Abstract class
abstract class PaymentMethod {
    protected String type;

    public PaymentMethod(String type) {
        this.type = type;
    }

    // Abstract method to be implemented by subclasses
    public abstract void processPayment(double amount);
}

// Derived class for Credit Card Payment
class CreditCardPayment extends PaymentMethod {

    public CreditCardPayment() {
        super("Credit Card");
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing " + type + " payment of ₹" + amount);
        System.out.println("Verifying card number and CVV...");
        System.out.println("Transaction approved via Credit Card.\n");
    }
}

// Derived class for Debit Card Payment
class DebitCardPayment extends PaymentMethod {

    public DebitCardPayment() {
        super("Debit Card");
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing " + type + " payment of ₹" + amount);
        System.out.println("Verifying account balance...");
        System.out.println("Payment successfully completed using Debit Card.\n");
    }
}

// Derived class for Digital Wallet Payment
class DigitalWalletPayment extends PaymentMethod {

    public DigitalWalletPayment() {
        super("Digital Wallet");
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing " + type + " payment of ₹" + amount);
        System.out.println("Authenticating user wallet...");
        System.out.println("Payment done using Digital Wallet.\n");
    }
}

// Main class
public class PaymentGatewaySystem {

    // Method that accepts any payment type
    public void makePayment(PaymentMethod payment, double amount) {
        System.out.println("Initiating payment using: " + payment.type);
        payment.processPayment(amount);
        System.out.println("----------------------------------");
    }

    // Main method
    public static void main(String[] args) {
        PaymentGatewaySystem system = new PaymentGatewaySystem();

        // Different payment types
        PaymentMethod credit = new CreditCardPayment();
        PaymentMethod debit = new DebitCardPayment();
        PaymentMethod wallet = new DigitalWalletPayment();

        // Process payments
        system.makePayment(credit, 1500.00);
        system.makePayment(debit, 2500.00);
        system.makePayment(wallet, 999.00);
    }
}
