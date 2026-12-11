package lifecycle.annotation;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class AnnotationServer {
    private String url;
    private boolean connected;
    private boolean destroyed;

    public AnnotationServer() {
    }

    @PostConstruct
    public void initialize() {
        if (url == null || url.isEmpty()) {
            throw new IllegalStateException();
        }
        connected = true;
        System.out.println("초기화");
    }

    @PreDestroy
    public void shutdown() {
        connected = false;
        destroyed = true;
        System.out.println("종료");
    }

    public String send(String message) {
        if (!isConnected()) {
            throw new IllegalStateException();
        }
        return "전송 성공: " + message;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public boolean isConnected() {
        return connected;
    }
}
