package Kitchen.model;

public class DaySales 
{
    private int totalBills = 0;
    private int totalAmt = 0;

    public synchronized int issueBill(int amount)
    {
        totalBills++;
        totalAmt += amount;
        return totalBills;
    }

    public synchronized int getBillCount()
    {
        return totalBills;
    }

    public synchronized int getTotal()
    {
        return totalAmt;
    }
}