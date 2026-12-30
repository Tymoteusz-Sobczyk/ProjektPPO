package config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {

    private static final String CONFIG_FILE = "/db.properties";
    private static final Properties PROPS = loadProperties();

    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5432/prison_management";
    private static final String DEFAULT_USER = "student";
    private static final String DEFAULT_PASSWORD = "student";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException ignored) {
            // W nowszym JDBC sterownik zwykle rejestruje się sam, jeśli JAR jest w classpath.
        }
    }

    private DatabaseConfig() {
    }

    public static Connection getConnection() throws SQLException {
        String url = resolve("DB_URL", "db.url", DEFAULT_URL);
        String user = resolve("DB_USER", "db.user", DEFAULT_USER);
        String password = resolve("DB_PASSWORD", "db.password", DEFAULT_PASSWORD);

        return DriverManager.getConnection(url, user, password);
    }

    private static String resolve(String envKey, String propKey, String defaultValue) {
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) {
            return env;
        }
        String prop = PROPS.getProperty(propKey);
        if (prop != null && !prop.isBlank()) {
            return prop;
        }
        return defaultValue;
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = DatabaseConfig.class.getResourceAsStream(CONFIG_FILE)) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Nie udało się wczytać konfiguracji bazy: " + CONFIG_FILE, e);
        }
        return props;
    }
}