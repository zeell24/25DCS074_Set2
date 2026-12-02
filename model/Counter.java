package Kitchen.model;
import Kitchen.model.Menu;
import Kitchen.model.DaySales;

public abstract class Counter implements Runnable{
    private String counterName;
    private DaySales daySales;
    private String[] items;

    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    
    public Counter(String counterName , String items[] , DaySales daySales)
    {
        this.counterName = counterName;
        this.items = items;
        this.daySales = daySales;
    }

    abstract int extraCharge();

    @Override 
    public void run()
    {
        try {
            for(String item : items)
            {
                int price = Menu.price(item) + extraCharge();

                Thread.sleep(50);

                int billNo = daySales.issueBill(price);
                bills++;
                amount += price;

                System.out.printf("B%02d %s %s Rs. %d%n", billNo, counterName, item, price);
                System.out.println("");
            }
        }
        catch(InterruptedException e)
        {
            rejected++;
            System.out.println(counterName + " rejected: " + e.getMessage());
        }
    }
    
    public String getName() 
    {
        return counterName;
    }

    public int getBills() 
    {
        return bills;
    }

    public int getRejected() 
    {
        return rejected;
    }

    public double getAmount() 
    {
        return amount;
    }
}
