/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package garagedriver;
import java.util.Scanner;
/**
 *
 * @author ABC
 */
public class GarageDriver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        Scanner sc = new Scanner(System.in);
        // Initial stock and prices
        int tyreStock = 100, tyrePrice = 20;
        int exhaustStock = 50, exhaustPrice = 40;
        int fittingPrice = 25;
        int carWashPrice = 10; // assume

        System.out.println("Select option: 1) Part  2) Car Wash");
        int choice = sc.nextInt();

        if (choice == 2) {
            CarWash wash = new CarWash(carWashPrice);
            wash.sell();
            System.out.println("Car Wash price: " + wash.getPrice());
        } else {
            System.out.println("Select Part: 1) Tyre  2) Exhaust");
            int partChoice = sc.nextInt();
            System.out.println("Enter quantity:");
            int qty = sc.nextInt();

            Part part;
            if (partChoice == 1) {
                part = new Tyre(tyreStock, tyrePrice, qty);
            } else {
                part = new Exhaust(exhaustStock, exhaustPrice, qty);
            }

            System.out.println("Select option: 1) Sale Only  2) Sale & Fit");
            int saleChoice = sc.nextInt();

            if (saleChoice == 1) {
                part.sell();
                System.out.println("Price: " + part.totalPrice());
                System.out.println("New stock: " + part.getStock());
            } else {
                PartFit fit = new PartFit(part, fittingPrice);
                fit.sell();
                System.out.println("Price: " + fit.totalPrice());
                System.out.println("New stock: " + part.getStock());
            }
        }
        sc.close();
    }
}

   
    

