package utils;

import config.ConfigReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.*;

public class DatabaseHelper {

    private static final Logger log = LoggerFactory.getLogger(DatabaseHelper.class);

    private static Connection getConnection() throws SQLException {
        String url = ConfigReader.get("db.url");
        String user = ConfigReader.get("db.user");
        String password = ConfigReader.get("db.password");

        if (url == null || url.isEmpty()) {
            throw new IllegalStateException("db.url not configured in config");
        }
        return DriverManager.getConnection(url,
                user != null ? user : "",
                password != null ? password : "");
    }

    public static List<Map<String, Object>> executeQuery(String sql, Object... params) {
        List<Map<String, Object>> rows = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();
                int columnCount = meta.getColumnCount();
                while (rs.next()) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        row.put(meta.getColumnLabel(i), rs.getObject(i));
                    }
                    rows.add(row);
                }
            }
        } catch (SQLException e) {
            log.error("Query failed: {}", sql, e);
            throw new RuntimeException("Database query failed", e);
        }
        return rows;
    }

    public static int executeUpdate(String sql, Object... params) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }
            return stmt.executeUpdate();
        } catch (SQLException e) {
            log.error("Execute failed: {}", sql, e);
            throw new RuntimeException("Database execute failed", e);
        }
    }

    public static Object getScalar(String sql, Object... params) {
        List<Map<String, Object>> rows = executeQuery(sql, params);
        if (rows.isEmpty()) return null;
        return rows.get(0).values().iterator().next();
    }
}