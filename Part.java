/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package garagedriver;

/**
 *
 * @author ABC
 */
public abstract class Part {
    //Part (abstract) → Tyre, Exhaust
    private int stock;
    private int price;
    private int quantity;

    public Part(int stock, int price, int quantity) {
        this.stock = stock;
        this.price = price;
        this.quantity = quantity;
    }

    public int getStock() {
        return stock;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    //sell price of sale, return value
    public int totalSalePrice(){
        
        return 0;
        
    }
    
    public void sell(){
        stock -= quantity;
    }

    String totalPrice() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
