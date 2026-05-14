public class Loops {
    public static void main(String[] args) {
       
        String[] fruits = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};
        System.out.println("--- FOR LOOP: Iterating over fruits ---");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("Fruit: " + fruits[i]);
        }

        System.out.println("\n--- WHILE LOOP: Countdown ---");
        int count = 5;
        while (count > 0) {
            System.out.println("Count: " + count);
            count--;  
        }
        System.out.println("Blast off!");
        System.out.println("\n--- DO-WHILE: Runs at least once ---");
        int x = 10;
        do {
            System.out.println("x = " + x);
            x++;
        } while (x < 5);
        System.out.println("x = " + x);
        

    }
    
}
