package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public boolean czyPelneZawieranie(final String linia) {
        final String[] pary = linia.split(",");

        final int[] zakresA = rozbijZakres(pary[0]);
        final int[] zakresB = rozbijZakres(pary[1]);

        return czyZawiera(zakresA, zakresB) || czyZawiera(zakresB, zakresA);
    }

    private boolean czyZawiera(final int[] a, final int[] b) {
        return a[0] <= b[0] && a[1] >= b[1];
    }

    private int[] rozbijZakres(final String zakres) {
        final String[] liczby = zakres.split("-");
        return new int[] {
                Integer.parseInt(liczby[0]),
                Integer.parseInt(liczby[1])
        };
    }

    public int policzPelneZawierania(final List<String> linie) {
        return (int) linie.stream()
                .filter(this::czyPelneZawieranie)
                .count();
    }

    public List<String> odczytywanie() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("2022_4_input.txt");
        if (is == null) {
            throw new IOException("blad");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            return reader.lines().collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        Main main = new Main();
        try {
            List<String> linie = main.odczytywanie();
            int wynik = main.policzPelneZawierania(linie);
            System.out.println("Liczba pełnych zawierań: " + wynik);
        } catch (IOException e) {
            System.err.println("Błąd odczytu pliku: " + e.getMessage());
        }
    }
}
