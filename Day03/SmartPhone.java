package Day03;


public class SmartPhone extends BasicPhone {
    
    private boolean has5G;
    private int cameraMP;

    // 🏗️ Constructor
    public SmartPhone(String brand, String model, int cameraMP) {
        // 🧙‍♂️ 'super' calls the Parent's constructor
        super(brand, model);
        this.cameraMP = cameraMP;
    }

    // 🌐 Child specific methods
    public void browseInternet() {
        // We use getModel() because 'model' is private in Parent
        System.out.println("🌐 Browsing the web on " + getModel() + "...");
    }

    public void takePhoto() {
        System.out.println("📸 Taking a photo with " + cameraMP + "MP camera!");
    }

    public static void main(String[] args) {
        // We create a SmartPhone object using the constructor
        SmartPhone myPhone = new SmartPhone("Apple", "iPhone 15", 48);
        
        // 1. We use actions from the PARENT (BasicPhone)
        myPhone.makeCall("9999912345");
        
        // 2. We use NEW features only in the CHILD (SmartPhone)
        myPhone.takePhoto();
        myPhone.browseInternet();
        
        System.out.println("\n💡 CONCLUSION: Inheritance + Encapsulation = Clean, Secure Code!");
    }
}
