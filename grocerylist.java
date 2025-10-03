import java.util.*;

public class grocerylist {
    private List<groceryitems>items= new ArrayList<>();


    public void additem(groceryitems item){
        items.add(item);
    }

    public boolean removeitem(String  itemname){
       Iterator<groceryitems> itr = items.iterator();
       while (itr.hasNext()) {
           groceryitems item = itr.next();
           if(item.getitemname().equals(itemname))
           {
               itr.remove();
               return true;
           }

       }
       return false;
    }

    public List<groceryitems> getitems(){
        return items;
    }

    public double gettotal()
    {
        double sum=0;
        for (int i = 0; i < items.size(); i++)
        {
            sum+=items.get(i).getprice();
        }
        return sum;
    }
}



/*/
Represents a shopping cart that holds multiple grocery items

Provides functions to add , remove , list items and calculate total cost

References:

1)Arraylist syntaxes referred from w3 schools (https://www.w3schools.com/java/java_arraylist.asp)

2) Iterator syntaxes referred  from gfg (https://www.geeksforgeeks.org/java/difference-between-next-and-hasnext-method-in-java-collections/)
 */

