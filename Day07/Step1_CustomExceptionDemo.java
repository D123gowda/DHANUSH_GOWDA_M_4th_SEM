package Day07;

/**
 * 💎 TOPIC 3 - STEP 1: CUSTOM EXCEPTIONS (DOMAIN LOGIC)
 * 🚀 RUN ORDER: [TOPIC 3 - A] - RUN THIS FIRST IN TOPIC 3.
 * 🎯 GOAL: Create our own Exception class tailored to our business rules.
 */

// ========================================================================
// 1️⃣ CREATE THE EXCEPTION CLASS
// To create a custom exception, we simply extend the 'Exception' class.
// ========================================================================
@SuppressWarnings("serial")
class InvalidScoreException extends Exception {
    
    // We create a constructor that takes a custom error message
    public InvalidScoreException(String message) {
        // We pass the message up to the parent 'Exception' class to handle it
        super(message); 
    }
}

// ========================================================================
// 2️⃣ USE THE EXCEPTION IN OUR PROGRAM
// ========================================================================
public class Step1_CustomExceptionDemo {

    // A method that enforces our business logic: Scores must be 0 to 100.
    // If a score is invalid, we MANUALLY trigger our custom exception using 'throw'.
    public static void verifyScore(int score) throws InvalidScoreException {
        System.out.println("🔎 [VALIDATING]: Verifying score: " + score);
        
        if (score < 0 || score > 100) {
            // 🧨 The 'throw' keyword is like pulling a fire alarm manually.
            // We create a new instance of our custom exception with a detailed message.
            throw new InvalidScoreException("Score " + score + " is invalid! Must be 0 to 100.");
        }
        
        System.out.println("✅ [VALID]: Score verified successfully!");
    }

    public static void main(String[] args) {
        
        // Let's test it with a valid score and an invalid score
        int[] studentScores = {85, 105}; 
        
        for (int score : studentScores) {
            try {
                // Call the dangerous method
                verifyScore(score);
                
            } catch (InvalidScoreException e) {
                // Catch our specific custom exception and print the message
                System.out.println("🚨 [CAUGHT]: InvalidScoreException: " + e.getMessage());
            }
            System.out.println("-------------------------------------------------");
        }
    }
}
