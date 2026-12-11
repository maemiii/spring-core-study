package lifecycle.annotation;

public class ExternalServer {
    private boolean connected;
    private boolean destroyed;

    public void connect() {
        connected = true;
        System.out.println("초기화");
    }

    public void disconnect() {
        connected = false;
        destroyed = true;
        System.out.println("종료");
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public boolean isConnected() {
        return connected;
    }
}
