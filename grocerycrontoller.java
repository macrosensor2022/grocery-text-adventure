import java.util.*;

public class grocerycrontoller {
public groceryview view;
public  groceryitems items;
public grocerylist list;


public grocerycrontoller(groceryview view,grocerylist list){
    this.view=view;
    this.list=list;
}

Scanner sc=new Scanner(System.in);

public void operations() {
    System.out.println("You Enter into the grocery store , there are lots of items you can buy !!");
    while (true) {
        System.out.println("What would you like to do?(pick , drop , show , checkout , exit)");
        String input=sc.nextLine().toLowerCase();
        String[] splitparts = input.split(" ");

        String verb = splitparts[0].toLowerCase();
        String itemname = splitparts.length>1 ? splitparts[splitparts.length-1]  : "";

        if(verb.equals("pick")) {
            if(itemname.isEmpty())
            {
                System.out.println("Please enter the item you would like to pick");
                continue;
            }

            System.out.println("How many " +itemname+ " You would like to pick");
            int quantity =  sc.nextInt();
            if(quantity<=0)
            {
                System.out.println("Please enter the quantity you would like to pick");
                continue;
            }
            System.out.println("Enter the price for each "+itemname+" you're taking:");
            double price = sc.nextDouble();
            sc.nextLine();
float total;
total= (float) (quantity*price);
            groceryitems item = new groceryitems(itemname,price,quantity,total);
            list.additem(item);
            System.out.println("You're item "+itemname+"of quantity  "+quantity+"added to your basket");



        }
        else if(verb.equals("drop")) {
            if(itemname.isEmpty())
            {
                System.out.println("There is no item to drop ");
                continue;
            }
            boolean itemremoved= list.removeitem(itemname);
            if(itemremoved)
            {
                System.out.println("You dropped "+itemname+" from your basket");
            }
            else {
                System.out.println("You dont have  "+itemname+" from your basket to be dropped");
            }
        }

        else if(verb.equals("show")) {
            System.out.println("Your basket contains :) ");
            view.showlist(list);
        }

        else if(verb.equals("checkout")) {
            System.out.println("Your total bill is : $"+list.gettotal()+" Thanks for shopping");
            break;
        }
        else if(verb.equals("exit")) {
            System.out.println("OK YOU're done with your shopping byeeee");
            break;
        }
        else {
            System.out.println("I dont understand your command");
        }
}


}
}




/*/

In grocerycontroller class

It is acting as a controller between model and view --> grocerylist and groceryview class

help in handling user commands like pick , drop , show , checkout and exit

type casting in "total" variable  referred from gfg(https://www.geeksforgeeks.org/java/typecasting-in-java/)

Split() syntax and idea referred from both chatgpt and vultr( https://docs.vultr.com/java/standard-library/java/lang/String/split)



 */