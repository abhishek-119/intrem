package com.selenium.utils;

import java.io.InputStream;
import java.util.Properties;
public class ConfigReader {
    public static Properties loadConfig() {
        Properties prop = new Properties();
        try {
            InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
            prop.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop;
    }
}