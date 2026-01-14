package utility;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyFileOperations {

    public static String getPropertyValue(String key) throws Exception {
        FileInputStream fis = new FileInputStream(Constants.PROPERTY_FILE_PATH);
        Properties prop = new Properties();
        prop.load(fis);
        return prop.getProperty(key);
    }
}
