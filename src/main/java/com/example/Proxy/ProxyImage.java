public class ProxyImage implements Image {
    private final String filename;
    private RealImage realImage; // Composition (HAS-A)

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) { // Lazy loading
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}
