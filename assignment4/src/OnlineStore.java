public class OnlineStore {
    public static void main(String[] args) {
        // Create Product object
        Product product = new Product("30025", "Laptop Acer Nitro 5", 70000.0, true);

        // Display initial info using getters
        System.out.println("=== Product Information ===");
        System.out.println("ID: " + product.getProductId());
        System.out.println("Name: " + product.getProductName());
        System.out.println("Price: " + product.getPrice());
        System.out.println("In Stock: " + product.isInStock());

        System.out.println("\n--- Trying to update price ---");
        product.setPrice(71000); // valid
        product.setPrice(-1000.0);  // invalid

        System.out.println("\n--- Updating Stock Status ---");
        product.setInStock(false); // change to false
    }
}
