/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package garagedriver;

/**
 *
 * @author ABC
 */
public  abstract class Service implements Accounts {
    //Service (abstract) → CarWash, PartFit
private double price;

    public Service(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
@Override
    public abstract void sell();
    
    
}
