
public class OrderHandler implements Handler {

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handle(Request request) {

        System.out.println("Processing Order...");

        System.out.println(
            "Order placed successfully!"
        );

        System.out.println(
            "Customer: " + request.username
        );

        System.out.println(
            "Product: " + request.productName
        );

        System.out.println(
            "Quantity: " + request.quantity
        );

        return true;
    }
}