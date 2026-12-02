// javac app/*.java model/*.java 
//java app/Main.java

package Kitchen.app;
import Kitchen.model.*;

public class Main
{
    public static void main(String[] args) 
    {
        DaySales daySales = new DaySales();
        int DineIn = 0;
        int Online = 0;

        String[] order1 = {"Pizza" , "Soup" , "Sushi" , "Pasta"};
        String[] order2 = {"Soup" , "Pasta" , "Burger" , "Pizza"};

        Counter c1 = new DineInCounter(order1, daySales);
        Counter c2 = new OnlineCounter(order2, daySales);

        if(c1.getName() == "Dine-In")
            DineIn++;
        if(c2.getName() == "Dine-In")
            DineIn++;

        if(c1.getName() == "Online")
            Online++;
        if(c2.getName() == "Online")
            Online++;

        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        try 
        {
            t1.start();
            t2.start();

            t1.join();
            t2.join();
        } 
        catch (Exception e) 
        {
            System.out.println("Error: " + e);
        }

        System.out.println("----- Day Summary -----");
        System.out.println("Dine-In : " + DineIn);
        System.out.println("Online  : " + Online);
        System.out.println("Total Bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + (c1.getRejected() + c2.getRejected()));
        System.out.println("Day total: Rs." + daySales.getTotal());
    }
}


