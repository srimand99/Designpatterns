public class ClientMain {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("nature.jpg");
        Image image2 = new ProxyImage("mountain.png");

        System.out.println("First call (lazy load):");
        image1.display(); // Loads and displays image

        System.out.println("\nSecond call (already loaded):");
        image1.display(); // Directly displays, no loading

        System.out.println("\nFirst call for second image:");
        image2.display(); // Loads and displays image
    }
}
