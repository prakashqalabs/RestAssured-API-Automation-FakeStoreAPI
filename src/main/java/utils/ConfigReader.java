package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    public static void load(String filename)
    {
        try
            (InputStream input = new FileInputStream(
            System.getProperty("user.dir") + "/src/test/resources/" +filename)) {
            properties.load(input);
        } catch
            (IOException e) {
            e.printStackTrace();
        }
    }

    // Always return value as String
    public static String getStringValue(String filename, String key) {
        ConfigReader.load(filename);
        return properties.getProperty(key);
    }

    // Return value as int
    public static int getIntValue(String filename, String key) {
        ConfigReader.load(filename);
        return Integer.parseInt(properties.getProperty(key).trim());
    }
}
