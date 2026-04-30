package utils;

import java.util.Random;

public class RandomDataGenerator {

    public static String mobile;
    public static String name;

    public static String generateRandomMobile() {
        Random random = new Random();

        int firstDigit = 6 + random.nextInt(4);
        long remaining = 100000000L + (long)(random.nextDouble() * 900000000L);

        mobile = firstDigit + String.valueOf(remaining);
        return mobile;
    }

    public static String getMobile() {
        return mobile;
    }
    public static String generateFirstName() {

        return "OWQA";
    }

    public static String generateRandomName() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder nameBuilder = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < 6; i++) {
            nameBuilder.append(letters.charAt(random.nextInt(letters.length())));
        }

        name = nameBuilder.toString();
        return name;
    }
}