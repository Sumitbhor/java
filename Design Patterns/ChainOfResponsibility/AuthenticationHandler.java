
public class AuthenticationHandler implements Handler {

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handle(Request request) {

        System.out.println("Checking Authentication...");

        if (!request.authenticated) {
            System.out.println("Authentication Failed!");
            return false;
        }

        System.out.println("Authentication Successful!");

        if (nextHandler != null) {
            return nextHandler.handle(request);
        }

        return true;
    }
}
