public class Main {
    public static void main(String[] args) {
        grocerylist lists = new grocerylist();
        groceryview view = new  groceryview();
        grocerycrontoller controller = new grocerycrontoller(view ,  lists );
        controller.operations();

    }
}