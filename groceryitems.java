public class groceryitems {
    String itemname;
    double itemprice;
    int quantity;
    float price;
String action;
    public groceryitems(String itemname  , double itemprice, int quantity,float price) {
        this.itemname = itemname;
        this.itemprice = itemprice;
        this.quantity = quantity;
        this.price = price;



    }



    public String getitemname() {
return  itemname;
    }

    public double getitemprice() {
        return price;
    }
public int getquantity() {
        return quantity;
}
public double getprice() {
        return price;
}
}




/*/
The groveryitems in this class represent single item in the cart

This class provides getter method  to get details of the product


Example -> groceryitems orange= new groceryitems("Orange",2,5,10)
where in this 5 oranges are picked at 2$ each and the total is 10 dollars

/*/