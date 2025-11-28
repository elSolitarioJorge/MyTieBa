package com.example.mytieba.utils;

import java.text.DecimalFormat;

public class CountFormatter {
    private static final int TEN_THOUSAND = 10_000;
    private static final int TEN_MILLION = 10_000_000;


    private static final DecimalFormat ONE_DECIMAL = new DecimalFormat("#.#");

    private CountFormatter() {}


    public static String formatCount(long value) {
        boolean negative = value < 0;
        long abs = Math.abs(value);

        String result;
        if (abs < TEN_THOUSAND) {
            result = String.valueOf(abs);
        } else if (abs < TEN_MILLION) {
            double v = (double) abs / TEN_THOUSAND; // 单位 W
            result = ONE_DECIMAL.format(v) + "W";
        } else {
            double v = (double) abs / TEN_MILLION; // 单位 KW
            result = ONE_DECIMAL.format(v) + "KW";
        }

        return negative ? "-" + result : result;
    }
}
