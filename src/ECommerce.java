import java.util.ArrayList;
import java.util.Scanner;

public class ECommerce {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Electronics("Electronics", "Laptop", 1, 999.99, "Dell", 20));
        products.add(new Electronics("Electronics", "Smartphone", 2, 1499.99, "Samsung", 11));
        products.add(new Electronics("Electronics", "Headphones", 3, 799.99, "Sony", 29));
        products.add(new MaleClothing("MaleClothing", "T-shirt", 4, 99.99, "Uniqlo", "M", "Denim", 10));
        products.add(new MaleClothing("MaleClothing", "Shirt", 5, 199.99, "GU", "S", "Cotton", 10));
        products.add(new FemaleClothing("FemaleClothing", "Skirt", 6, 159.99, "Uniqlo", "L", "Floral", 12));
        products.add(new FemaleClothing("FemaleClothing", "Shirt", 7, 199.99, "GU", "XS", "Check", 10));

        Cart cart = new Cart();
        DiscountSystem discountSystem = new DiscountSystem();
        UserManager userManager = new UserManager();
        userManager.register("admin", "admin123", "Admin");
        userManager.register("customer", "cust123", "Customer");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome! Please log in:");
        System.out.print("Username: ");
        String username = scanner.next();
        System.out.print("Password: ");
        String password = scanner.next();

        User user = userManager.authenticate(username, password);


        if (user == null) {
            return;
        }
        String role = user.getRole();
        boolean exit = false;
        while (!exit) {
            if (role.equals("Admin")) {
                System.out.println("\n1. View Products\n2. Add Product\n3. Exit");
            } else {
                System.out.println("\n1. View Products\n2. Add to Cart\n3. View Cart\n4. Apply Discount\n5. Exit");
            }

            if (!scanner.hasNext()) {
                break;
            }
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Enter a menu number.");
                continue;
            }
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Select Category to View Products:");
                    System.out.println("1. Electronics");
                    System.out.println("2. Male Clothing");
                    System.out.println("3. Female Clothing");
                    int viewCategoryChoice = scanner.nextInt();

                    switch (viewCategoryChoice) {
                        case 1:
                            System.out.println("\nElectronics");
                            for (Product product : products) {
                                if (product instanceof Electronics) {
                                    System.out.println(product.getDescription());
                                }
                            }
                            break;
                        case 2:
                            System.out.println("\nMale Clothing");
                            for (Product product : products) {
                                if (product instanceof MaleClothing) {
                                    System.out.println(product.getDescription());
                                }
                            }
                            break;
                        case 3:
                            System.out.println("\nFemale Clothing");
                            for (Product product : products) {
                                if (product instanceof FemaleClothing) {
                                    System.out.println(product.getDescription());
                                }
                            }
                            break;
                        default:
                            System.out.println("Invalid choice");
                            break;
                    }
                    break;

                case 2:
                    if (role.equals("Admin")) {
                        System.out.println("Select Category:");
                        System.out.println("1. Electronics");
                        System.out.println("2. Male Clothing");
                        System.out.println("3. Female Clothing");
                        int categoryChoice = scanner.nextInt();
                        if (categoryChoice < 1 || categoryChoice > 3) {
                            System.out.println("Invalid category!");
                            break;
                        }

                        System.out.print("Enter Product Name: ");
                        String name = scanner.next();
                        System.out.print("Enter Product ID: ");
                        int id = scanner.nextInt();
                        System.out.print("Enter Price: ");
                        double price = scanner.nextDouble();
                        System.out.print("Enter Stock Count: ");
                        int stock = scanner.nextInt();

                        switch (categoryChoice) {
                            case 1:
                                System.out.print("Enter Brand: ");
                                String brand = scanner.next();
                                products.add(new Electronics("Electronics", name, id, price, brand, stock));
                                break;
                            case 2:
                                System.out.print("Enter Brand: ");
                                String maleBrand = scanner.next();
                                System.out.print("Enter Size: ");
                                String maleSize = scanner.next();
                                System.out.print("Enter Material: ");
                                String maleMaterial = scanner.next();
                                products.add(new MaleClothing("MaleClothing", name, id, price, maleBrand, maleSize, maleMaterial, stock));
                                break;
                            case 3:
                                System.out.print("Enter Brand: ");
                                String femaleBrand = scanner.next();
                                System.out.print("Enter Size: ");
                                String femaleSize = scanner.next();
                                System.out.print("Enter Material: ");
                                String femaleMaterial = scanner.next();
                                products.add(new FemaleClothing("FemaleClothing", name, id, price, femaleBrand, femaleSize, femaleMaterial, stock));
                                break;
                            default:
                                System.out.println("Invalid category!");
                                break;
                        }

                        System.out.println("Product added successfully!");
                    } else {
                        System.out.print("Enter Product ID: ");
                        int productId = scanner.nextInt();
                        System.out.print("Enter Quantity: ");
                        int quantity = scanner.nextInt();

                        Product product = null;
                        for (Product p : products) {
                            if (p.getId() == productId) {
                                product = p;
                                break;
                            }
                        }

                        if (quantity <= 0) {
                            System.out.println("Quantity must be at least 1.");
                        } else if (product != null) {
                            if (product.getProductCount() >= quantity) {
                                cart.addItem(product, quantity);
                                System.out.println("Added to cart successfully!");
                            } else {
                                System.out.println("Insufficient stock available!");
                            }
                        } else {
                            System.out.println("Product not found!");
                        }
                    }
                    break;

                case 3:
                    if (role.equals("Admin")) {
                        exit = true;
                    } else {
                        cart.viewCart();
                    }
                    break;

                case 4:
                    if (role.equals("Customer")) {
                        System.out.print("Enter Coupon Code: ");
                        String couponCode = scanner.next();
                        double discountedTotal = discountSystem.applyDiscount(cart.getTotalPrice(), couponCode);
                        System.out.printf("Discounted Total Price: $%.2f%n", discountedTotal);
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 5:
                    if (role.equals("Customer")) {
                        exit = true;
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
