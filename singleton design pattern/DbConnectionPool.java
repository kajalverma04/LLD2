import java.util.ArrayList;
import java.util.List;

public class DbConnectionPool {

    private String url;
    private String password;
    private List<String> connections;
    private int maxPoolSize;

    /**
     * Eager intialized singleton
     */
      //   private static final DbConnectionPool instance = new DbConnectionPool("url", "pass", 5);//this will work for multithread environment, static will make sure it is initialize wwhile the class loading and accessible by everyone and final make sure it is immutable
    private static DbConnectionPool instance;

    private DbConnectionPool(String url, String password, int maxPoolSize) {
        this.url = url;
        this.password = password;
        this.maxPoolSize = maxPoolSize;
        this.connections = new ArrayList<>(maxPoolSize);
    }

    /**
     * Double checked locking
     * @return
     */
    public static DbConnectionPool getInstance() {
        if (instance == null) {
            synchronized (DbConnectionPool.class) { //without this line the code will work in a single threaded environment, but not in multithreaded environment beecause as soon as a new thread come previous db connection will reset
                if (instance == null) {
                    instance = new DbConnectionPool("url", "pass", 5);
                }
            }
        }
        return instance;
    }


//    public static DbConnectionPool getInstance() {
//        return instance;
//    }
}
