public class groceryview {
groceryview()
{
    System.out.println("Welcome to the grocery Store Text Adventure Game !!!");
    System.out.println("Give commands like : pick <item> , remove <item> , show , quit !!!");

}

public void showpick(String item , double price)
{
    System.out.println("You picked up " +item+ "for $"+price);
}

public void showdropped(String item , boolean yes)
{
    if(yes)
    {
        System.out.println("You Dropped : " +item );
    }
    else {
        System.out.println(item+ "Not found in your basket");
    }
}
public void showlist(grocerylist gs)
{
    if(gs.getitems().size()==0)
    {
        System.out.println("No items found");
    }

    else {
      //  System.out.println("Your basket contains");

        for(int i=0;i<gs.getitems().size();i++)
        {
            groceryitems items= gs.getitems().get(i);
            System.out.println("-" +items.getitemname()+ "($" + items.getitemprice()+ ")");
        }
        System.out.println("Total price is $ " +gs.gettotal());
    }
}
}



/*/
In this view class a constructor for welcome message and the requirements for user comments is mentioned

Also in this class the picked item as well as dropped item is been displayed

When the "show"  is typed by user this calls the showlist function  and the items in the cart is displayed displayed
 */