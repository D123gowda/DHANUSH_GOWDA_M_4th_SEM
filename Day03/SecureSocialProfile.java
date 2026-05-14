package Day03;


public class SecureSocialProfile {

    private String username;
    private String password;
    private int followersCount;
    private boolean isPrivate;

    public SecureSocialProfile(String name, String pass) {
        this.username = name;
        this.password = pass;
        this.followersCount = 0; 
        this.isPrivate = true;   
    }

    public String getUsername() {
        return username; 
    }

    public int getFollowersCount() {
        return followersCount;
    }

    public void updatePassword(String oldPass, String newPass) {
        
        if (this.password.equals(oldPass)) {
         
            if (newPass.length() >= 6) {
                this.password = newPass;
                System.out.println("✅ Success: Password updated.");
            } else {
                System.out.println("❌ Error: New password is too short (Minimum 6).");
            }
        } else {
            System.out.println("❌ Error: Wrong old password! You cannot change it.");
        }
    }

    // A safe way to add followers (Outsiders can't set it to -5000 anymore!)
    public void addFollower() {
        this.followersCount++; // Simply adds 1
    }

    // MAIN METHOD: Where we test our secure class
    public static void main(String[] args) {
        
        // 1. Create a secure profile
        SecureSocialProfile myProfile = new SecureSocialProfile("java_pro", "secure123");

        System.out.println("--- 🛡️ SECURE PROFILE SYSTEM ---");

        // ❌ TRYING TO HACK:
        // myProfile.password = "123";  <-- This line will now give a RED ERROR in Java.
        // It won't even let the hacker try! Because 'password' is PRIVATE.

        // ✅ THE RIGHT WAY: Use the official method
        System.out.println("Attempting password update...");
        myProfile.updatePassword("wrong_pass", "hacked!"); // This will fail validation
        myProfile.updatePassword("secure123", "new_strong_pass"); // This will succeed

        myProfile.addFollower(); // Adds 1 follower safely
        
        System.out.println("\nFinal Followers: " + myProfile.getFollowersCount());
        System.out.println("Username: " + myProfile.getUsername());
        
        System.out.println("\n💡 CONCLUSION: Encapsulation makes our code SAFE and BUG-FREE!");
    }
}

