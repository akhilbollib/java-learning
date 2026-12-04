public class bill{
    public static void main(String[] args) {
        double price = 500;
        int quantity = 3;
        double discount = 100;

        double subtotal = (price * quantity);
        double total = (subtotal - discount);
        System.err.println("your subtotal bill is : " + subtotal);
        System.err.println("Your total bill is : " + total);
    }
}