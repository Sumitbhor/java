
public class Main {

    public static void main(String[] args) {

        // Create handler objects
        Handler authentication = new AuthenticationHandler();

        Handler authorization = new AuthorizationHandler();

        Handler validation = new ValidationHandler();

        Handler order = new OrderHandler();


        // Connect handlers into a chain
        authentication.setNextHandler(authorization);

        authorization.setNextHandler(validation);

        validation.setNextHandler(order);


        // Create user request
        Request request = new Request(
            "Sumit",
            true,
            false,
            true,
            "Laptop",
            2
        );


        // Start the chain
        System.out.println("Request Received!");

        boolean result = authentication.handle(request);


        // Display final result
        if (result) {
            System.out.println("Request Completed.");
        } else {
            System.out.println("Request Rejected.");
        }
    }
}
