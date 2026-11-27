package com.sehatkasir.util;

import java.text.NumberFormat;
import java.util.Locale;

public final class RupiahFormatter {

    private static final NumberFormat FORMAT = NumberFormat.getNumberInstance(new Locale("id", "ID"));

    private RupiahFormatter() {
    }

    public static String format(double nilai) {
        return "Rp " + FORMAT.format(nilai);
    }
}
