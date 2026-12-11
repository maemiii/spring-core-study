package lifecycle.lab;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class ServerConnection implements InitializingBean, DisposableBean {
    private String url;
    private boolean connected = false;
    private boolean destroyed = false;

    public ServerConnection() {
        System.out.println("객체 생성");
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public void destroy() {
        destroyed = true;
        connected = false;
        System.out.println("연결 종료");
    }

    @Override
    public void afterPropertiesSet() {
        if (url == null || url.isEmpty()) {
            throw new IllegalStateException();
        }

        connected = true;
        System.out.println("연결 시작");
    }

    public String send(String message) {
        if (!isConnected()) {
            throw new IllegalStateException();
        }
        return "전송 성공: " + message;
    }

    public boolean isConnected() {
        return connected;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public String getUrl() {
        return url;
    }
}
