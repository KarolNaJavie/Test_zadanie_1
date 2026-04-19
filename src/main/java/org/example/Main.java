package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {
    static void main() {

        List<String> lekarzeTekstowi = new ArrayList<>();
        List<Lekarz> lekarze = new ArrayList<>();
        List<String> pacjenciTekstowi = new ArrayList<>();
        List<Pacjent> pacjenci = new ArrayList<>();
        List<String> wizytyTekstowe = new ArrayList<>();
        List<Wizyta> wizyty = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("lekarze.txt"))) {
            String lekarz;
            while ((lekarz = reader.readLine()) != null) {
                lekarzeTekstowi.add(lekarz);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (String lekarzTekstowy : lekarzeTekstowi) {
            Pattern pattern = Pattern.compile("(\\d+)\\s+([a-zA-Z]+)\\s+([a-zA-Z]+)\\s+([a-zA-Z]+)\\s+(\\d+)-(\\d+)-(\\d+)\\s+(\\d+-\\d+-\\d+-\\d+)\\s+(\\d+)");
            Matcher matcher = pattern.matcher(lekarzTekstowy);
            if (matcher.find()) {
                Lekarz lekarz = new Lekarz(Long.parseLong(matcher.group(1).trim()), matcher.group(2).trim(), matcher.group(3).trim(), matcher.group(4).trim(), LocalDate.of(Integer.parseInt(matcher.group(5).trim()), Integer.parseInt(matcher.group(6).trim()), Integer.parseInt(matcher.group(7).trim())), matcher.group(8).trim(), Long.parseLong(matcher.group(9).trim()));
                lekarze.add(lekarz);
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("pacjenci.txt"))) {
            String pacjent;
            while ((pacjent = reader.readLine()) != null) {
                pacjenciTekstowi.add(pacjent);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (String pacjentTekstowy : pacjenciTekstowi) {
            Pattern pattern = Pattern.compile(              //100	Kowal	Waldemar	01211309876	2001-1-13
                    "(\\d+)\\s+([a-zA-Z]+)\\s+([a-zA-Z]+)\\s+(\\d+)\\s+(\\d+)-(\\d+)-(\\d+)");
            Matcher matcher = pattern.matcher(pacjentTekstowy);
            if (matcher.find()) {
                Pacjent pacjent = new Pacjent(Long.parseLong(matcher.group(1).trim()), matcher.group(2).trim(), matcher.group(3).trim(), Long.parseLong(matcher.group(4).trim()), LocalDate.of(Integer.parseInt(matcher.group(5).trim()), Integer.parseInt(matcher.group(6).trim()), Integer.parseInt(matcher.group(7).trim())));
                pacjenci.add(pacjent);
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("wizyty.txt"))) {
            String wizyta;
            while ((wizyta = reader.readLine()) != null) {
                wizytyTekstowe.add(wizyta);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (String wizytaTekstowa : wizytyTekstowe) {
            Pattern pattern = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)-(\\d+)-(\\d+)");
            Matcher matcher = pattern.matcher(wizytaTekstowa);
            if (matcher.find()) {
                Wizyta wizyta = new Wizyta(Long.parseLong(matcher.group(1).trim()), Long.parseLong(matcher.group(2).trim()), LocalDate.of(Integer.parseInt(matcher.group(3).trim()), Integer.parseInt(matcher.group(4).trim()), Integer.parseInt(matcher.group(5).trim())));
                wizyty.add(wizyta);
            }
        }
        //Wykorzystując informacje zawarte w plikach wykonaj następujące polecenia:
        //- znajdź lekarza ktory miał najwięcej wizyt
        //- znajdź pacjenta który miał najwięcej wizyt
        //- która specalizacja cieszy się największym powodzeniem?
        //- którego roku było najwięcej wizyt?
        //- wypisz top 5 najstarszych lekarzy
        //- zwroc pacientow ktorzy byli u minumum 5ciu roznych lekarzy
        //- zwroc lekarzy exclusive - czyli takich ktorzy przyjmowali tylko jednego pacjenta
        //rozwiązania zrób w formie metod i klas, oceniane będzie podejście do problemu, poprawność rozwiażania, wytestowanie swojej aplikacji itp.
        //powodzenia :)
        //

        znajdzLekarzaNajwiecejWizyt(wizyty, lekarze);
        znajdzPacjentaNajwiecejWizyt(wizyty, pacjenci);
        znajdzNajpopularniejszaSpecjalizacje(lekarze);
        znajdzNajpopularniejszyRok(wizyty);
        znajdzPieciuNajstarszychLekarzy(lekarze);
        znajdzPacjentowZConajmniejPieciomaLekarzami(wizyty, pacjenci);
        znajdzLekarzyExclusive(wizyty, lekarze);

    }

    public static void znajdzLekarzaNajwiecejWizyt(List<Wizyta> wizyty, List<Lekarz> lekarze) {
        long idLekarzaMaxWizyt = wizyty.stream().collect(Collectors.groupingBy(Wizyta::getIdLekarza, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow(() -> new RuntimeException("Lekarz nie znaleziony"));
        Lekarz lekarzNajwiecejWizyt = lekarze.stream().filter(n -> n.getId() == idLekarzaMaxWizyt).findFirst().orElse(null);
        System.out.println("Lekarz z najwieksza iloscia wizyt to: " + lekarzNajwiecejWizyt.getImie() + " " + lekarzNajwiecejWizyt.getNazwisko() + " (" + lekarzNajwiecejWizyt.getSpecjalizacja() + ")");
    }

    public static void znajdzPacjentaNajwiecejWizyt(List<Wizyta> wizyty, List<Pacjent> pacjenci) {
        long idPacjentaMaxWizyt = wizyty.stream().collect(Collectors.groupingBy(Wizyta::getIdPacjenta, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow(() -> new RuntimeException("Pacjent nie znaleziony"));
        Pacjent pacjentNajwiecejWizyt = pacjenci.stream().filter(n -> n.getId() == idPacjentaMaxWizyt).findFirst().orElse(null);
        System.out.println("Pacjent z najwieksza iloscia wizyt to: " + pacjentNajwiecejWizyt.getImie() + " " + pacjentNajwiecejWizyt.getNazwisko());
    }

    public static void znajdzNajpopularniejszaSpecjalizacje(List<Lekarz> lekarze) {
        String najpopularniejszaSpecjalizacja = lekarze.stream().collect(Collectors.groupingBy(Lekarz::getSpecjalizacja, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow(() -> new RuntimeException("Specjalizacja nie znaleziona"));
        System.out.println("Najpopularniejsza specjalizacja to: " + najpopularniejszaSpecjalizacja);
    }

    public static void znajdzNajpopularniejszyRok(List<Wizyta> wizyty) {
        Integer najpopularniejszyRok = wizyty.stream().map(n -> n.getData().getYear()).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow(() -> new RuntimeException("Rok nie odnaleziony"));
        System.out.println(najpopularniejszyRok);
    }

    public static void znajdzPieciuNajstarszychLekarzy(List<Lekarz> lekarze) {
        List<Lekarz> lekarzeWiekiem = lekarze.stream().sorted(Comparator.comparing(Lekarz::getDataUrodzenia)).limit(5).toList();
        System.out.println("Piatka najstarszych lekarzy: " + lekarzeWiekiem);
    }

    public static void znajdzPacjentowZConajmniejPieciomaLekarzami(List<Wizyta> wizyty, List<Pacjent> pacjenci) {
        List<Long> idPacjentowConajmniejPieciuLekarzy = wizyty.stream().collect(Collectors.groupingBy(Wizyta::getIdPacjenta, Collectors.mapping(Wizyta::getIdLekarza, Collectors.toSet()))).entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, n -> n.getValue().size())).entrySet().stream().filter(n -> n.getValue() >= 5).map(Map.Entry::getKey).toList();
        List<Pacjent> conamniejPieciuLekarzy = new ArrayList<>();
        for (Pacjent pacjent : pacjenci) {
            if (idPacjentowConajmniejPieciuLekarzy.contains(pacjent.getId())) {
                conamniejPieciuLekarzy.add(pacjent);
            }
        }
        System.out.println("asd" + idPacjentowConajmniejPieciuLekarzy);
        if (!conamniejPieciuLekarzy.isEmpty()) {
            System.out.println("Pacjenci z conajmniej piecioma lekarzami: " + conamniejPieciuLekarzy);
        } else {
            System.out.println("Nie znaleziono pacjentow z piecioma lub wiecej lekarzami");
        }
    }

    public static void znajdzLekarzyExclusive(List<Wizyta> wizyty, List<Lekarz> lekarze) {
        List<Long> idLekarzyExclusive = wizyty.stream().collect(Collectors.groupingBy(Wizyta::getIdLekarza, Collectors.mapping(Wizyta::getIdPacjenta, Collectors.toSet()))).entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, n -> n.getValue().size())).entrySet().stream().filter(n -> n.getValue() == 1).map(Map.Entry::getKey).toList();
        List<Lekarz> lekarzeExclusive = new ArrayList<>();
        for (Lekarz lekarz : lekarze) {
            if (idLekarzyExclusive.contains(lekarz.getId())) {
                lekarzeExclusive.add(lekarz);
            }
        }
        if (!lekarzeExclusive.isEmpty()) {
            System.out.println("Lekarze tylko z 1 pacjentem: " + lekarzeExclusive);
        } else {
            System.out.println("Nie znaleziono lekarzy tylko z 1 pacjentem");
        }
    }
}
