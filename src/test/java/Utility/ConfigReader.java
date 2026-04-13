package Utility;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    static Properties prop = new Properties();

    public static void readconfig() throws IOException {
        FileReader fr = new FileReader("src/test/resources/Config.properties");
        prop.load(fr);
    }

    public static String getKey(String key) {
        return prop.getProperty(key);
    }
}