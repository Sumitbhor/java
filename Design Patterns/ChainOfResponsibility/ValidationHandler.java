
public class ValidationHandler implements Handler {

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handle(Request request) {

        System.out.println("Validating Order Data...");

        if (request.productName == null ||
            request.productName.trim().isEmpty() ||
            request.quantity <= 0) {

            System.out.println("Invalid Order Data!");
            return false;
        }

        System.out.println("Order Data Valid!");

        if (nextHandler != null) {
            return nextHandler.handle(request);
        }

        return true;
    }
}
