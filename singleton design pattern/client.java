import java.util.Map;
import java.util.logging.Logger;

public class client {

    public static void main(String[] args) {
        
        DbConnectionPool pool = DbConnectionPool.INSTANCE;
        DbConnectionPool another = DbConnectionPool.INSTANCE;

        System.out.println(pool);            // INSTANCE
        System.out.println(pool == another); // true
    }
}
    