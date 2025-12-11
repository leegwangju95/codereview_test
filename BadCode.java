public class BadCode {
    public void processUser(String userId) {
        // NPE Risk: userId could be null
        if (userId.length() > 0) {
            System.out.println("User ID: " + userId);
        }
        
        // Resource Leak
        try {
            java.io.FileInputStream fis = new java.io.FileInputStream("test.txt");
            fis.read();
            // Close is missing
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
