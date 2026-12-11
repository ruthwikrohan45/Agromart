
package util;

import java.io.InputStream;
import java.util.Properties;

public class PropertyUtil {

    private static Properties loadProperties() {
        Properties properties = new Properties();

        try (InputStream input = PropertyUtil.class.getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new RuntimeException("db.properties file not found");
            }

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Unable to load database properties", e);
        }

        return properties;
    }

    public static String getPropertyString() {
        Properties properties = loadProperties();

        return "jdbc:mysql://"
                + properties.getProperty("hostname") + ":"
                + properties.getProperty("port") + "/"
                + properties.getProperty("database");
    }

    public static String getProperty(String key) {
        return loadProperties().getProperty(key);
    }
}
