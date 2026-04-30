package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public final class ResponseValidator {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ResponseValidator() {}

    public static void assertStatusCode(Response response, int expected) {
        Assert.assertEquals(response.getStatusCode(), expected,
                "Status code mismatch — expected: " + expected + ", actual: " + response.getStatusCode());
    }

    public static void assertField(Response response, String jsonPath, Object expected) {
        Object actual = response.jsonPath().get(jsonPath);
        Assert.assertEquals(actual, expected, "Field mismatch at [" + jsonPath + "]");
    }

    public static void assertFieldNotNull(Response response, String jsonPath) {
        Object actual = response.jsonPath().get(jsonPath);
        Assert.assertNotNull(actual, "Expected non-null value at [" + jsonPath + "]");
    }

    public static void assertFieldContains(Response response, String jsonPath, String substring) {
        String actual = response.jsonPath().getString(jsonPath);
        Assert.assertTrue(actual != null && actual.contains(substring),
                "Expected [" + jsonPath + "] to contain '" + substring + "' but got: " + actual);
    }

    public static void logResponse(Response response) {
        LoggerUtil.info("Response Status : " + response.getStatusCode());
        LoggerUtil.info("Response Body   : " + response.getBody().asPrettyString());
    }

    public static List<String> logResponseKeys(Response response) {
        List<String> paths = new ArrayList<>();
        try {
            JsonNode root = MAPPER.readTree(response.getBody().asString());
            collectPaths(root, "", paths);
            LoggerUtil.info("Response keys → " + String.join(" | ", paths));
        } catch (Exception e) {
            LoggerUtil.error("Could not parse response keys: " + e.getMessage());
        }
        return paths;
    }

    public static void assertAllKeysNotNull(Response response) {
        List<String> paths = logResponseKeys(response);
        paths.forEach(path -> assertFieldNotNull(response, path));
    }

    private static void collectPaths(JsonNode node, String prefix, List<String> paths) {
        if (node.isObject()) {
            node.fieldNames().forEachRemaining(field -> {
                JsonNode child = node.get(field);
                String path = prefix.isEmpty() ? field : prefix + "." + field;
                if (!child.isNull()) paths.add(path);
                collectPaths(child, path, paths);
            });
        } else if (node.isArray() && node.size() > 0) {
            collectPaths(node.get(0), prefix + "[0]", paths);
        }
    }
}
