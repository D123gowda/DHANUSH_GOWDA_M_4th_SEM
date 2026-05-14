

public class TypeCastingDemo {

    public static void main(String[] args) {

        // ---- STRING CONCATENATION ----
        String firstName = "Arjun";
        String lastName  = "Sharma";
        String city      = "Mumbai";

        String fullName = firstName + " " + lastName;
        System.out.println("Full Name: " + fullName);
        System.out.println("City: " + city);

       
        int marks = 85;
        double marksDouble = marks;
        System.out.println("Marks as double: " + marksDouble); 

      
        double cgpa = 8.75;
        int cgpaInt = (int) cgpa; 
        System.out.println("CGPA as int: " + cgpaInt); 


    }
}