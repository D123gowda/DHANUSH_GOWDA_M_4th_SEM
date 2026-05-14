

public class AgeCalculator1 {


    public static void main(String[] args) {

        
        int petrolLiters = 20;
        int distanceKm = 300;
        int petrolPrice = 100;

        int totalCost = petrolLiters * petrolPrice;


        int mileage = distanceKm / petrolLiters;
        int remainder = distanceKm % petrolLiters;



        System.out.println("PetrolLiters: " + petrolLiters);
        System.out.println("Distancekm: " + distanceKm);
        System.out.println("PetrolPrice: " + petrolPrice);
        System.out.println("TotalCost: " + totalCost);
        System.out.println("Mileage: " + mileage + " km/l");
        System.out.println("Remainder: " + remainder + " km");


    }
}