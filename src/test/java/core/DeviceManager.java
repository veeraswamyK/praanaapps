package core;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class DeviceManager {

    private DeviceManager() {}

    public static List<String> getConnectedDevices() {
        List<String> devices = new ArrayList<>();
        try {
            Process process = new ProcessBuilder("adb", "devices")
                    .redirectErrorStream(true)
                    .start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.endsWith("\tdevice")) {
                    devices.add(line.split("\\s+")[0]);
                }
            }
            process.waitFor();
        } catch (Exception e) {
            throw new RuntimeException("Failed to detect connected devices via ADB", e);
        }
        return devices;
    }

    public static String resolveUdid() {
        List<String> devices = getConnectedDevices();
        if (devices.isEmpty()) throw new RuntimeException("No devices connected. Connect a device or start an emulator.");
        return devices.get(0);
    }

    public static String resolveDeviceName(String udid) {
        try {
            Process process = new ProcessBuilder("adb", "-s", udid, "shell", "getprop", "ro.product.model")
                    .redirectErrorStream(true)
                    .start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String name = reader.readLine();
            process.waitFor();
            return (name != null && !name.isBlank()) ? name.trim() : udid;
        } catch (Exception e) {
            return udid;
        }
    }
}
