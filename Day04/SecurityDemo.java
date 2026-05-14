package Day04;

// Interface
interface Encryptable {

    void encryptData();
}

// Class 1
class CreditCard implements Encryptable {

    @Override
    public void encryptData() {
        System.out.println("Encrypting credit card information...");
    }
}

// Class 2 (Unrelated class)
class UserAccount implements Encryptable {

    @Override
    public void encryptData() {
        System.out.println("Encrypting user account details...");
    }
}

// Main class
public class SecurityDemo {

    public static void main(String[] args) {

        CreditCard card = new CreditCard();
        UserAccount user = new UserAccount();

        card.encryptData();

        user.encryptData();
    }
}
