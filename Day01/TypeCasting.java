

public class TypeCasting {

    public static void main(String[] args) {

        
        String firstName = "Dhanush";
        String lastName  = "Gowda M";
        String city      = "Kolar";

        String fullName = firstName + " " + lastName;
        System.out.println("Full Name: " + fullName);
        System.out.println("City: " + city);

        int age = 21;
        double ageDouble = age;
        System.out.println("Age as double: " + ageDouble);

        String email = "dhanush@gmail.com";
        System.out.println("Email: " + email);

        String phoneno = "7411493230";
        System.out.println("Phone Number: " + phoneno);

        int marks = 85;
        double marksDouble = marks;
        System.out.println("Marks as double: " + marksDouble); 

      
        double cgpa = 8.75;
        int cgpaInt = (int) cgpa; 
        System.out.println("CGPA as int: " + cgpaInt); 


    }
}