import java.util.*;

class Product {

    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {

        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;

    }

    void display() {

        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);

    }
}

public class InventoryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Product> inventory = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {

                // ================= ADD PRODUCT =================
                case 1 ->{

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    Product p = new Product(id, name, quantity, price);
                    inventory.add(p);

                    System.out.println("Product Added Successfully");

                    break;
                }

                // ================= VIEW PRODUCT =================
                case 2-> {

                    if (inventory.isEmpty()) {

                        System.out.println("No Products Found");

                    } else {

                        for (Product i : inventory) {

                            i.display();
                            System.out.println("--------------------------------");

                        }
                    }

                    break;
                }

                // ================= SEARCH PRODUCT =================
                case 3->{

                    System.out.print("Enter Product ID to search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Product i : inventory) {

                        if (i.id == searchId) {

                            i.display();
                            found = true;

                        }
                    }

                    if (!found) {

                        System.out.println("Product Not Found");

                    }

                    break;
                }

                // ================= UPDATE PRODUCT =================
                case 4-> {

                    System.out.print("Enter Product ID to update: ");
                    int updateId = sc.nextInt();

                    boolean updated = false;

                    for (Product i : inventory) {

                        if (i.id == updateId) {

                            sc.nextLine();

                            System.out.print("Enter New Name: ");
                            i.name = sc.nextLine();

                            System.out.print("Enter New Quantity: ");
                            i.quantity = sc.nextInt();

                            System.out.print("Enter New Price: ");
                            i.price = sc.nextDouble();

                            updated = true;

                            System.out.println("Product Updated Successfully");

                        }
                    }

                    if (!updated) {

                        System.out.println("Product Not Found");

                    }

                    break;
                }

                // ================= DELETE PRODUCT =================
                case 5->
                {

                    System.out.print("Enter Product ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < inventory.size(); i++) 
                    {

                        if (inventory.get(i).id == deleteId) 
                        {

                            inventory.remove(i);
                            deleted = true;

                            System.out.println("Product Deleted Successfully");
                            break;

                        }
                    }

                    if (!deleted) 
                    {

                        System.out.println("Product Not Found");

                    }

                    break;
                }

                // ================= EXIT =================
                case 6-> 
                {

                    System.out.println("Exiting Program...");
                    break;

                }

                default->
                {

                    System.out.println("Invalid Choice");

                }
            }

        } while (choice != 6);

    }
}