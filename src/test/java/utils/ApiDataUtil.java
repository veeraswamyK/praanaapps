package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.datafaker.Faker;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public final class ApiDataUtil {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final Faker        FAKER  = new Faker();

    private ApiDataUtil() {}

    @SuppressWarnings("unchecked")
    public static Map<String, Object> loadAsMap(String fileName) {
        String resourcePath = "api/" + fileName + ".json";
        try (InputStream is = ApiDataUtil.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) throw new RuntimeException("Payload file not found: " + resourcePath);
            LoggerUtil.info("Loading payload: " + resourcePath);
            Map<String, Object> raw = MAPPER.readValue(is, Map.class);
            return resolveValues(raw);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse: " + resourcePath, e);
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Object> modify(Map<String, Object> base, String dotPath, Object newValue) {
        String[] keys = dotPath.split("\\.");
        Map<String, Object> current = base;
        for (int i = 0; i < keys.length - 1; i++) {
            current = (Map<String, Object>) current.computeIfAbsent(keys[i], k -> new LinkedHashMap<>());
        }
        current.put(keys[keys.length - 1], newValue);
        return base;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> resolveValues(Map<String, Object> map) {
        Map<String, Object> resolved = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key   = entry.getKey();
            Object value = entry.getValue();
            if (isPlaceholder(value)) {
                resolved.put(key, resolvePlaceholder((String) value));
            } else if (value instanceof Map) {
                resolved.put(key, resolveValues((Map<String, Object>) value));
            } else {
                resolved.put(key, value);
            }
        }
        return resolved;
    }

    private static boolean isPlaceholder(Object value) {
        return value instanceof String && ((String) value).matches("\\{\\{[A-Z]+\\}\\}");
    }

    private static Object resolvePlaceholder(String placeholder) {
        switch (placeholder) {
            case "{{RANDOMSTRING}}":  return FAKER.lorem().word() + "_" + FAKER.number().digits(6);
            case "{{RANDOMNUMBER}}":  return FAKER.number().numberBetween(1, 99999);
            case "{{RANDOMFLOAT}}":   return Double.parseDouble(FAKER.commerce().price(1.0, 9999.0));
            case "{{RANDOMBOOLEAN}}": return FAKER.bool().bool();
            case "{{RANDOMEMAIL}}":   return FAKER.internet().emailAddress();
            case "{{RANDOMUUID}}":    return UUID.randomUUID().toString();
            default: throw new IllegalArgumentException("Unsupported random type: " + placeholder);
        }
    }
}
