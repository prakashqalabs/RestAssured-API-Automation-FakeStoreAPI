package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();
    private static Map<String, String> MAP = new HashMap<>();
    // Eager initialization i.e it will run first even before main method or initializing before any methode
    static {
        System.out.println(System.getProperty("user.dir"));
        // to catch run time Exception of file not found case we are sing it it try methode itself , so that it will not throw null pointer exception
        try (FileInputStream fileInputStream = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties")) {
            System.out.println(System.getProperty("user.dir"));
            properties.load(fileInputStream);
            //properties.entry set will work like a hash Table i.e {key : value}
            // so using foreach loop we will get all value of properties file in Hash map as below
            for (Map.Entry<Object, Object> entry : properties.entrySet()) {
                String key = String.valueOf(entry.getKey());
                String value = String.valueOf(entry.getValue()).trim();  // remove the trailing and leading space
                MAP.put(key, value);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(0);
        }
    }

    public static String getValue(String key){
        return MAP.get(key);
    }


}

