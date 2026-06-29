public class CheckJava {
    public static void main(String[] args) {
        // Fetches the current Java version from the system properties
        String javaVersion = System.getProperty("java.version");
        
        System.out.println("✅ Success! Java is compiling and running.");
        System.out.println("Your current Java version is: " + javaVersion);
    }
}