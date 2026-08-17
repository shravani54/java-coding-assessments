import java.util.Scanner;

public class Main {
    static void main() {
        Inventory.addProduct(new Product(101, "Laptop", 55000, 10));
        Inventory.addProduct(new Product(102, "Mouse", 800, 25));
        Inventory.addProduct(new Product(103, "Keyboard", 1500, 15));
        Inventory.addProduct(new Product(104, "Monitor", 12000, 8));
        Inventory.addProduct(new Product(105, "Headphones", 2500, 20));
        Inventory.addProduct(new Product(106, "Webcam", 3500, 12));
        Inventory.addProduct(new Product(107, "USB Cable", 500, 30));
        Inventory.addProduct(new Product(108, "SSD", 6500, 10));
        Inventory.addProduct(new Product(109, "Printer", 15000, 5));
        Inventory.addProduct(new Product(110, "Power Bank", 2000, 18));

        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        System.out.println("**********Inventory Management System**********");

        System.out.println("1.Add Product");
        System.out.println("2.Remove Product");
        System.out.println("3.Update Product price");
        System.out.println("4.Get Total Inventory value");
        System.out.println("5.Find Product Details");
        System.out.println("6: Exit...");


        while (flag){
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice){
                case 1: {
                    System.out.println("Enter product details: ");
                    System.out.print("Enter Product ID: ");
                    int productId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String productName = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Product Quantity: ");
                    int quantity = sc.nextInt();

                    Product product = new Product(productId, productName, price, quantity);

                    Inventory.addProduct(product);

                    System.out.println("Product added successfully!");
                }
                    break;

                case 2:
                {System.out.println("Enter product Id: ");
                    int pId = sc.nextInt();

                    System.out.print("Enter Product Quantity: ");
                    int q = sc.nextInt();

                    Inventory.removeProduct(pId,q);
                }
                break;

                case 3:
                {System.out.println("Enter product Id: ");
                    int pId = sc.nextInt();

                    System.out.print("Enter updated price: ");
                    double price = sc.nextDouble();

                    Inventory.updatePrice(pId, price);
                    System.out.println("Price updated successfully!");
                }
                break;

                case 4:
                    System.out.println("Total Inventory Available: " + Inventory.getInventoryValue());
                    break;

                case 5: {
                    System.out.println("Enter product Id: ");
                    int pId = sc.nextInt();
                    System.out.println(Inventory.findProduct(pId));
                }break;

                case 6:
                    flag = false;
                    break;

                default:
                    System.out.println("Enter valid option");

            }

        }
    }
}
