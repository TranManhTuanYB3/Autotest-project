package config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.util.Properties;

/**
 * Reads config from config-{env}.properties. Use -Denv=dev|staging|prod or ENV env var.
 * Falls back to config.properties if env-specific file not found.
 */
public class ConfigReader {

    private static final Logger log = LoggerFactory.getLogger(ConfigReader.class);
    static Properties prop = new Properties();

    static{
        String env = System.getProperty("env");
        if (env == null || env.isEmpty()) {
            env = System.getenv("ENV");
        }
        if (env == null || env.isEmpty()) {
            env = "dev";
        }

        String configFile = "src/test/resources/config/config-" + env + ".properties";
        try{
            FileInputStream fis = new FileInputStream(configFile);
            prop.load(fis);
            log.info("Loaded config from {}", configFile);
        }catch(Exception e){
            try {
                FileInputStream fis =
                        new FileInputStream("src/test/resources/config/config.properties");
                prop.load(fis);
                log.info("Loaded default config.properties (env file not found: {})", configFile);
            } catch (Exception ex) {
                log.error("Failed to load config", ex);
            }
        }
    }

    public static String get(String key){
        return prop.getProperty(key);
    }

    public static String get(String key, String defaultValue){
        return prop.getProperty(key, defaultValue);
    }
}
