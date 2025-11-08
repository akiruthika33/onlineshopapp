import com.maveric.onlineshop.pojos.Product;
import com.maveric.onlineshop.services.ProductServices;
import com.maveric.onlineshop.services.ProductServicesImpl;
import com.maveric.onlineshop.exceptions.ProductDetailsNotFoundException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Online Shopping Product Management System ===\n");

        // Create instance of ProductServicesImpl
        ProductServices productService = new ProductServicesImpl();

        try {
            // 1. Create some sample products
            System.out.println("1. Creating sample products...");
            Product product1 = new Product(1, 999, 5, "Latest smartphone with advanced features", "iPhone 15");
            Product product2 = new Product(2, 799, 4, "High-performance laptop for professionals", "Dell XPS 13");
            Product product3 = new Product(3, 299, 3, "Wireless headphones with noise cancellation", "Sony WH-1000XM4");
            Product product4 = new Product(4, 1299, 5, "Professional camera for photography enthusiasts",
                    "Canon EOS R5");
            Product product5 = new Product(5, 599, 4, "Smart TV with 4K resolution", "Samsung 55\" QLED");

            // Accept product details
            productService.acceptProductDetails(product1);
            productService.acceptProductDetails(product2);
            productService.acceptProductDetails(product3);
            productService.acceptProductDetails(product4);
            productService.acceptProductDetails(product5);
            System.out.println("✓ 5 products created successfully!\n");

            // 2. Get all product details
            System.out.println("2. Getting all product details...");
            List<Product> allProducts = productService.getAllProductDetails();
            System.out.println("Total products: " + allProducts.size());
            allProducts.forEach(
                    product -> System.out.println("  - " + product.getName() + " (ID: " + product.getId() + ")"));
            System.out.println();

            // 3. Get product by ID
            System.out.println("3. Getting product by ID (ID: 2)...");
            Product productById = productService.getProductDetails(2);
            System.out.println("✓ Found: " + productById.getName() + " - $" + productById.getPrice());
            System.out.println();

            // 4. Update product details
            System.out.println("4. Updating product details (ID: 3)...");
            Product updatedProduct = new Product(3, 349, 4, "Updated: Premium wireless headphones with ANC",
                    "Sony WH-1000XM4");
            productService.updateProductDetails(updatedProduct);
            System.out.println("✓ Product updated successfully!");
            System.out.println();

            // 5. Get products by rating
            System.out.println("5. Getting products with 5-star rating...");
            List<Product> highRatedProducts = productService.getProductDetailsWithRating(5);
            System.out.println("Products with 5-star rating:");
            highRatedProducts.forEach(product -> System.out.println("  - " + product.getName()));
            System.out.println();

            // 6. Get products with name containing specific word
            System.out.println("6. Getting products with name containing 'phone'...");
            List<Product> phoneProducts = productService.getProductDetailsWithNameContain("phone");
            System.out.println("Products containing 'phone':");
            phoneProducts.forEach(product -> System.out.println("  - " + product.getName()));
            System.out.println();

            // 7. Get product by exact name
            System.out.println("7. Getting product by exact name ('Dell XPS 13')...");
            Product namedProduct = productService.getProductDetailsWithName("Dell XPS 13");
            System.out.println("✓ Found: " + namedProduct.getName() + " - $" + namedProduct.getPrice());
            System.out.println();

            // 8. Remove product
            System.out.println("8. Removing product (ID: 5)...");
            productService.removeProductDetails(5);
            System.out.println("✓ Product removed successfully!");
            System.out.println("Current product count: " + productService.getAllProductDetails().size());
            System.out.println();

            // 9. Demonstrate exception handling
            System.out.println("9. Testing exception handling...");
            try {
                productService.getProductDetails(99); // Non-existent ID
            } catch (ProductDetailsNotFoundException e) {
                System.out.println("✓ Exception caught: " + e.getMessage());
            }

            try {
                productService.getProductDetailsWithName("Non-existent Product");
            } catch (ProductDetailsNotFoundException e) {
                System.out.println("✓ Exception caught: " + e.getMessage());
            }

            System.out.println("\n=== All operations completed successfully! ===");

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}