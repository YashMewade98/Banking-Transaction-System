import java.io.*;
import java.util.HashMap;

public class FileUtil {

    static final String FILE_NAME = "accounts.dat";

    public static HashMap loadAccounts() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return new HashMap();

            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));
            HashMap map = (HashMap) ois.readObject();
            ois.close();
            return map;
        } catch (Exception e) {
            return new HashMap();
        }
    }

    public static void saveAccounts(HashMap map) {
        try {
            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            oos.writeObject(map);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
