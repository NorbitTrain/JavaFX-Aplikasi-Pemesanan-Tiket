package com.pemesanantiket.Utils;

import java.text.NumberFormat;
import java.util.Locale;

public class FormatRupiah {
    private FormatRupiah() {
    }

    public static String format(double harga) {
        NumberFormat format = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + format.format(harga);
    }
}