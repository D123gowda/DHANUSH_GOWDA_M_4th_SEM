package Day04;

// Interface
interface Encryptable {

    void encryptData();
}

// Parent class
class PaymentMethod {

    public void pay() {
        System.out.println("Processing payment...");
    }
}

// Child class implementing interface
class CreditCard extends PaymentMethod implements Encryptable {

    @Override
    public void encryptData() {
        System.out.println("Encrypting credit card details...");
    }
}

// Another child class
class Cash extends PaymentMethod {

    // No encryption support
}

// Another child class implementing interface
class OnlineWallet extends PaymentMethod implements Encryptable {

    @Override
    public void encryptData() {
        System.out.println("Encrypting online wallet data...");
    }
}

// Main class
public class SecurityAuditDemo {

    public static void main(String[] args) {

        // Array of PaymentMethod objects
        PaymentMethod[] payments = {
            new CreditCard(),
            new Cash(),
            new OnlineWallet()
        };

        // Loop through all payment methods
        for (PaymentMethod p : payments) {

            p.pay();

            // Runtime type checking
            if (p instanceof Encryptable) {

                // Type casting
                Encryptable e = (Encryptable) p;

                e.encryptData();
            }
            else {
                System.out.println("No encryption supported.");
            }

            System.out.println();
        }
    }
}
