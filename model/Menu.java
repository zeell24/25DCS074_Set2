package Kitchen.model;

final public class Menu {
    private String Item;
    private int Price;

    private Menu(String Item , int Price)
    {
        this.Item = Item;
        this.Price = Price;
    }

    public static int price(String item)
    {
        int price = 0;
        if(item.equals("Pizza"))
            price = 300;

        if(item.equals("Pasta"))
            price = 250;

        if(item.equals("Soup"))
            price = 150;
        
        if(price != 0)
        {
            return price;
        }
        else{
            try 
            {
                throw new ItemUnavailableException(item);
            }
            catch (ItemUnavailableException e) {
                System.out.println(e);
            }
        }
        return price;
    }
}
