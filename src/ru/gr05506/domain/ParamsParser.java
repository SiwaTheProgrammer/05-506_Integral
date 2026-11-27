package ru.gr05506.domain;

import java.util.LinkedHashMap;
import java.util.Map;

public class ParamsParser {
    public static Map<String, Double> parseParams(String text) {
        Map<String, Double> params = new LinkedHashMap<>();
        if (text == null || text.isBlank()) {
            return params;
        }

        String[] lines = text.split("\\R");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].strip();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            // Имя и значение разделены пробелами/табами
            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                throw new IllegalArgumentException(
                        "Строка " + (i + 1) + ": ожидается ровно два слова (имя значение), получено: \"" + line + "\"");
            }

            String name = parts[0];
            if (!isValidName(name)) {
                throw new IllegalArgumentException(
                        "Строка " + (i + 1) + ": недопустимое имя параметра \"" + name + "\"");
            }

            double value;
            try {
                value = Double.parseDouble(parts[1]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "Строка " + (i + 1) + ": значение \"" + parts[1] + "\" не является числом", e);
            }
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                        "Строка " + (i + 1) + ": значение должно быть конечным, получено " + value);
            }

            if (params.putIfAbsent(name, value) != null) {
                throw new IllegalArgumentException(
                        "Строка " + (i + 1) + ": параметр \"" + name + "\" уже определён");
            }
        }
        return params;
    }


    public static String formatParams(Map<String, Double> params) {
        if (params == null || params.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, Double> e : params.entrySet()) {
            String name = e.getKey();
            Double value = getADouble(e, name);

            if (!first) {
                sb.append('\n');
            }
            first = false;
            sb.append(name).append(' ').append(formatDouble(value));
        }
        return sb.toString();
    }

    private static Double getADouble(Map.Entry<String, Double> e, String name) {
        Double value = e.getValue();

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Пустое имя параметра в карте");
        }
        if (value == null) {
            throw new IllegalArgumentException("Значение параметра \"" + name + "\" равно null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(
                    "Значение параметра \"" + name + "\" не конечно: " + value);
        }
        return value;
    }

    private static boolean isValidName(String name) {
        if (name.isEmpty()) return false;
        if (!Character.isLetter(name.charAt(0)) && name.charAt(0) != '_') return false;
        for (int i = 1; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_') return false;
        }
        return true;
    }

    private static String formatDouble(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return Long.toString((long) value);
        }
        return Double.toString(value);
    }
}
