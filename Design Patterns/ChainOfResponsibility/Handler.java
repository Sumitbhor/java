
public interface Handler {

    void setNextHandler(Handler nextHandler);

    boolean handle(Request request);

}
