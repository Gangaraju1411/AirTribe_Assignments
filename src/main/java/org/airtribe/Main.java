package org.airtribe;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    // TODO: if the array is full (count is 10), print a message
                    if(count == 10){
                        System.out.println("The stock is full. You cannot add the product");
                        break;
                    }
                    else {
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Quantity: ");
                        int quantity = sc.nextInt();
                        if (price <= 0 || quantity <= 0) {
                            System.out.println("Price and quantity should not be zero (0)");
                        }

                        sc.nextLine();

                        // TODO: otherwise create the Product with the parameterized
                        //       constructor, store it at products[count] and increase count
                        Product p = new Product(name, price, quantity);
                        products[count] = p;
                        count++;
                        break;
                    }


                case 2:
                      if(count == 0){
                          System.out.println("There are no products to display....!");
                          break;
                      }

                    for(int printCount=0; printCount <count;printCount++){

                        System.out.println("Product No:"+ (printCount+1));
                        System.out.println(products[printCount]);
                    }
                    break;
                case 3:
                    if(count == 0){
                        System.out.println("There are no products in the stock");
                        break;
                    }
                    double stockValue =0;
                    for ( int i=0; i<count;i++) {
                        stockValue += products[i].price * products[i].quantity;
                    }
                    System.out.println("Total stock value: "+stockValue);
                    break;
                case 4:
                    // TODO: calculate the average price as a double and print it
                    //       also print it rounded down using an explicit cast
                    double totalPrice = 0;
                    double average = 0;
                    if(count == 0) {
                        System.out.println("There is no stock to calculate the average.");
                    }
                        for ( int i=0; i<count;i++) {
                            totalPrice += products[i].price;
                        }
                        average =  totalPrice / count;
                        System.out.println("Exact Average :" + average);
                        System.out.println("Rounded down:" + Math.floor(average));



                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                   if(num < 0 && num > 10){
                       System.out.println("Product number is invalid");
                   }else if (extra <= 0){
                       System.out.println("Quantity should be positive");
                   }else{
                       Product p = products[num-1];
                       p.setQuantity(p.getQuantity()+extra);
                       System.out.println("Product quantity is updated.....");
                   }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if(n > 0 && n < 10 && count < 10){
                        products[n] = new Product(products[n-1]);
                        count++;
                        System.out.println("Product is copied");

                    }
                    // TODO: check n is between 1 and count (and the array is not full)
                    // TODO: create a copy of products[n - 1] with the copy constructor,
                    //       add " (copy)" to the copy's name, store it at
                    //       products[count] and increase count
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}