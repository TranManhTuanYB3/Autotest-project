package utils;

import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class DatabaseTest {

    @Test
    @Description("Sample DB query - skip if db not configured")
    public void sampleDatabaseQuery() {
        try {
            List<Map<String, Object>> rows =
                    DatabaseHelper.executeQuery("SELECT 1 AS value");
            Assert.assertFalse(rows.isEmpty());
            Object val = rows.get(0).get("value");
            Assert.assertTrue(
                    val.toString().equals("1") || val.equals(1L) || val.equals(1)
            );
        } catch (IllegalStateException e) {
            throw new SkipException("Database not configured - skip test", e);
        }
    }
}