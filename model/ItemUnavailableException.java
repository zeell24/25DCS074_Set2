package Kitchen.model;

public class ItemUnavailableException extends Exception
{
    ItemUnavailableException(String Item)
    {
        super(Item + " is not on Menu!");
    }
}