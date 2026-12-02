package Kitchen.model;

public class OnlineCounter extends Counter {

    public OnlineCounter(String[] items, DaySales daySales) 
    {
        super("Online", items, daySales);
    }

    @Override
    int extraCharge() 
    {
        return 40;
    }
}
