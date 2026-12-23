package ua.edu.sumdu.j2se.clothes;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Properties;

/**
 * Saving of objects in the PostgreSQL database.
 */
public class DatabaseManager {
    private static final String INSERT = "INSERT INTO clothes "
            + "(type, name, size, price, color, length, sleeve, fit, printed) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String url;
    private final String user;
    private final String password;

    /**
     * Reads connection parameters from a configuration file.
     *
     * @param config path to the file
     * @throws IOException              if the file cannot be read
     * @throws IllegalArgumentException if a parameter is missing
     */
    public DatabaseManager(Path config) throws IOException {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(config, StandardCharsets.UTF_8)) {
            properties.load(reader);
        }
        url = require(properties, "db.url");
        user = require(properties, "db.user");
        password = require(properties, "db.password");
        DriverManager.setLoginTimeout(5);
    }

    private static String require(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("У конфігурації немає параметра " + key);
        }
        return value.trim();
    }

    /**
     * Inserts one object into the table; the column type keeps the class of the object.
     *
     * @param item object
     * @throws SQLException if the connection or the query fails
     */
    public void insert(Clothes item) throws SQLException {
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(INSERT)) {
            statement.setString(1, item.getClass().getSimpleName());
            statement.setString(2, item.getName());
            statement.setString(3, item.getSize().name());
            statement.setDouble(4, item.getPrice());
            statement.setString(5, item.getColor());
            statement.setNull(6, Types.INTEGER);
            statement.setNull(7, Types.VARCHAR);
            statement.setNull(8, Types.VARCHAR);
            statement.setNull(9, Types.BOOLEAN);
            if (item instanceof Pants) {
                statement.setInt(6, ((Pants) item).getLength());
            }
            if (item instanceof Shirts) {
                statement.setString(7, ((Shirts) item).getSleeve().name());
            }
            if (item instanceof Jeans) {
                statement.setString(8, ((Jeans) item).getFit().name());
            }
            if (item instanceof TShirt) {
                statement.setBoolean(9, ((TShirt) item).isPrinted());
            }
            statement.executeUpdate();
        }
    }
}
