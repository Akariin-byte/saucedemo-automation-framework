package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    static{
        try{
            FileInputStream fis=new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("未能找到或读取 config.properties 文件");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
