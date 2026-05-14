package Day04;


// Interface
interface Encryptable {

    // Abstract method
    void encryptData();

    // Default method (Java 8+)
    default void showSecurityLevel() {
        System.out.println("Standard Encryption");
    }
}

// Class 1
class CreditCard implements Encryptable {

    @Override
    public void encryptData() {
        System.out.println("Encrypting credit card information...");
    }
}

// Class 2
class UserAccount implements Encryptable {

    @Override
    public void encryptData() {
        System.out.println("Encrypting user account details...");
    }
}

// Main class
public class DefaultMethodDemo {

    public static void main(String[] args) {

        CreditCard card = new CreditCard();
        UserAccount user = new UserAccount();

        // Using implemented method
        card.encryptData();

        // Using default interface method
        card.showSecurityLevel();

        System.out.println();

        user.encryptData();
        user.showSecurityLevel();
    }
}
