package core;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class EmulatorManager {

    private static final String ADB =
            "C:\\Users\\Admin\\AppData\\Local\\Android\\Sdk\\platform-tools\\adb.exe";

    private static final String BAT =
            "C:\\Users\\Admin\\PraanaApps\\startEmulator.bat";

    public static void startEmulator() {

        try {

            if (isRunning()) {
                System.out.println("Emulator already running");
                return;
            }

            System.out.println("Launching emulator...");

            new ProcessBuilder("cmd", "/c", BAT).start();

            waitForDevice();
            waitForBoot();
            unlock();

            System.out.println("Emulator Ready");

        } catch (Exception e) {
            throw new RuntimeException("Failed to start emulator", e);
        }
    }

    private static boolean isRunning() throws Exception {

        Process p = new ProcessBuilder(ADB, "devices").start();

        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(p.getInputStream())
                );

        String line;

        while ((line = br.readLine()) != null) {
            if (line.startsWith("emulator-") && line.contains("device")) {
                return true;
            }
        }

        return false;
    }

    private static void waitForDevice() throws Exception {

        System.out.println("Waiting for device...");

        Process p = new ProcessBuilder(
                ADB, "wait-for-device"
        ).start();

        boolean ok = p.waitFor(
                Duration.ofMinutes(5).toMillis(),
                TimeUnit.MILLISECONDS
        );

        if (!ok) {
            throw new RuntimeException("Device not detected");
        }
    }

    private static void waitForBoot() throws Exception {

        System.out.println("Waiting for Android boot...");
        Thread.sleep(150000);

        long end =
                System.currentTimeMillis()
                        + Duration.ofMinutes(5).toMillis();

        while (System.currentTimeMillis() < end) {

            Process p = new ProcessBuilder(
                    ADB,
                    "shell",
                    "getprop",
                    "sys.boot_completed"
            ).start();

            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(
                                    p.getInputStream()
                            )
                    );

            String out = br.readLine();

            if ("1".equals(out != null ? out.trim() : "")) {
                return;
            }

            Thread.sleep(2000);
        }

        throw new RuntimeException("Boot timeout");
    }

    private static void unlock() throws Exception {

        new ProcessBuilder(
                ADB,
                "shell",
                "input",
                "keyevent",
                "82"
        ).start();
    }
}