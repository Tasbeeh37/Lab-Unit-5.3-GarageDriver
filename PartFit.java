/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package garagedriver;

/**
 *
 * @author ABC
 */
public class PartFit extends Service  {
    //class and has a Part attribute
 private Part part;

    public PartFit(Part part, double price) {
        super(price);
        this.part = part;
    }
            
    public PartFit(double price) {
        super(price);
    }
    
    //The sell method makes a call(.) to the sell method of the Part attribute
 @Override
     public void sell(){
part.sell();
 }
     
    
    public String totalPrice(int getPrice){
         return part.totalPrice() + getPrice;
     }
}