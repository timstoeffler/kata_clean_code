package RomanNumberConverter;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class RomanNumberConverter {
    private static final int MAX_ROMAN_NUMBER = 3999;

    SortedMap<Integer, RomanNumber> numberConversionMap = new TreeMap<>(Comparator.reverseOrder()) {
        {
            put(1000, RomanNumber.M);
            put(900, RomanNumber.CM);
            put(500, RomanNumber.D);
            put(400, RomanNumber.CD);
            put(100, RomanNumber.C);
            put(90, RomanNumber.XC);
            put(50, RomanNumber.L);
            put(40, RomanNumber.XL);
            put(10, RomanNumber.X);
            put(9, RomanNumber.IX);
            put(5, RomanNumber.V);
            put(4, RomanNumber.IV);
            put(1, RomanNumber.I);
        }
    };

    public String convert(int number) {
        if (!isValid(number))
            throw new IllegalArgumentException("Number has to be smaller than 4000");

        StringBuilder result = new StringBuilder();
        int difference = number;

        for (Map.Entry<Integer, RomanNumber> entry : numberConversionMap.entrySet()) {
            int arabicNumber = entry.getKey();

            int repetitions = difference / arabicNumber;

            result.append(String.valueOf(entry.getValue()).repeat(repetitions));

            if (repetitions > 0)
                difference -= arabicNumber * repetitions;
        }
        return result.toString();
    }

    private boolean isValid(int number) {
        return number < MAX_ROMAN_NUMBER;
    }
}