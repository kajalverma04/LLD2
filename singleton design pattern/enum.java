import java.util.ArrayList;
import java.util.List;

public enum DbConnectionPool {

    INSTANCE("url", "pass", 5);

    private final String url;
    private final String password;
    private final List<String> connections;
    private final int maxPoolSize;

    // enum constructors are implicitly private
    DbConnectionPool(String url, String password, int maxPoolSize) {
        this.url = url;
        this.password = password;
        this.maxPoolSize = maxPoolSize;
        this.connections = new ArrayList<>(maxPoolSize);
    }
}