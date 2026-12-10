
public class Request {

    String username;
    boolean authenticated;
    boolean admin;
    boolean canCreateOrder;

    String productName;
    int quantity;

    public Request(String username,
                   boolean authenticated,
                   boolean admin,
                   boolean canCreateOrder,
                   String productName,
                   int quantity) {

        this.username = username;
        this.authenticated = authenticated;
        this.admin = admin;
        this.canCreateOrder = canCreateOrder;
        this.productName = productName;
        this.quantity = quantity;
    }
}
