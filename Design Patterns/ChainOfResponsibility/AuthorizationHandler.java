
public class AuthorizationHandler implements Handler {

    private Handler nextHandler;

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handle(Request request) {

        System.out.println("Checking Authorization...");

        if (!request.admin && !request.canCreateOrder) {
            System.out.println("Access Denied!");
            return false;
        }

        System.out.println("Authorization Successful!");

        if (nextHandler != null) {
            return nextHandler.handle(request);
        }

        return true;
    }
}
