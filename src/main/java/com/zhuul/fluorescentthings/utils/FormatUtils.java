package com.zhuul.fluorescentthings.utils;

import java.text.NumberFormat;
import java.util.Locale;

public final class FormatUtils {
    private static final String[] SUFFIXES = {"", "k", "M", "G"};

    private FormatUtils() {
    }

    /**
     * Short form for small spaces: 950 -> "950", 2560 -> "2.56K", 1000000 -> "1M"
     * Up to 2 decimals, without trailing zeros.
     */
    public static String compact(long value) {
        double scaled = value;
        int suffix = 0;
        // 999.995 and not 1000, so that a value rounded to "1000.00" moves to the next unit ("1M")
        while (Math.abs(scaled) >= 999.995 && suffix < SUFFIXES.length - 1) {
            scaled /= 1000;
            suffix++;
        }
        if (suffix == 0) {
            return Long.toString(value);
        }
        String text = String.format(Locale.ROOT, "%.2f", scaled);
        text = text.replaceAll("0+$", "").replaceAll("\\.$", "");
        return text + SUFFIXES[suffix];
    }

    /**
     * Exact value with thousands separators, for tooltips: 2560 -> "2,560" (or "2 560" depending on the system language).
     */
    public static String exact(long value) {
        return NumberFormat.getIntegerInstance().format(value);
    }
}
