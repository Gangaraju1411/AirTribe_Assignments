package org.airtribe;

public class Product {
    static int totalProducts = 0;   // static variable: one copy shared by all products
    String name;                    // instance variables: each product has its own
    double price;
    int quantity;
    // 1. No-argument constructor: sets default values
    Product() {
        name = "Unknown";
        price = 0;
        quantity = 0;
        totalProducts++;
    }
    // 2. Parameterized constructor
    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        totalProducts++;
    }
    // 3. Copy constructor
    Product(Product other) {
        this.name = other.name;
        this.price = other.price;
        this.quantity = other.quantity;
        totalProducts++;
        // TODO: copy name, price and quantity from other into this object
        // TODO: remember to increase totalProducts too
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public Integer getQuantity(){
        return this.quantity;
    }
    // price * quantity (the int quantity is widened to double automatically)
    double stockValue(Product other) {

        return other.price * other.quantity;
    }
    void display(Product product) {
        System.out.println(product.name + "|" + product.price + "|"+ product.quantity);
    }

    @Override
   public String toString(){
        return "product {name="+name+",price="+price+",quantity="+quantity+"}";
    }
}
