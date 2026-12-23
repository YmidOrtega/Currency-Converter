package com.alura_challenge_2.main;

import com.alura_challenge_2.modulo.API;
import com.alura_challenge_2.modulo.ApiKey;
import com.alura_challenge_2.modulo.Dates;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    private static final int COLUMNS = 5;
    private static final String MENU = """

            **************************************************************

            1. Conocer el valor de una divisa frente a todas las demás.

            2. Convertir un monto de una divisa a otra.

            3. Salir

            **************************************************************
            """;

    private final Scanner teclado = new Scanner(System.in);
    private final API api;

    private Main(API api) {
        this.api = api;
    }

    public static void main(String[] args) throws InterruptedException {
        try {
            new Main(new API(ApiKey.load())).run();
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (NoSuchElementException endOfInput) {
            System.out.println();
        }
    }

    private void run() throws InterruptedException {
        System.out.println("¡Bienvenido a tu convertidor de divisas de confianza! Más de 160 divisas, con tasas que se");
        System.out.println("actualizan cada día.");
        while (true) {
            System.out.println(MENU);
            try {
                switch (ask("Elige una opción:")) {
                    case "1" -> showRates();
                    case "2" -> convert();
                    case "3" -> {
                        System.out.println("Gracias por usar nuestra aplicación, espero que te haya sido de ayuda.");
                        return;
                    }
                    default -> System.out.println("Opción no válida. Escribe 1, 2 o 3.");
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void showRates() throws IOException, InterruptedException {
        String base = askCurrency("¿Cuál es la divisa? (por ejemplo, USD)");
        Dates dates = api.latest(base);
        System.out.println("1 " + base + " equivale a:");
        int column = 0;
        for (Map.Entry<String, BigDecimal> rate : dates.rates().entrySet()) {
            System.out.printf("%s %-15s", rate.getKey(), rate.getValue().toPlainString());
            if (++column % COLUMNS == 0) {
                System.out.println();
            }
        }
        System.out.println();
        System.out.println("Tasas del " + dates.lastUpdate());
    }

    private void convert() throws IOException, InterruptedException {
        String from = askCurrency("De (por ejemplo, USD):");
        String to = askCurrency("A (por ejemplo, COP):");
        Dates dates = api.pair(from, to);
        System.out.println("1 " + from + " = " + dates.rate().toPlainString() + " " + to);
        BigDecimal amount = askAmount();
        BigDecimal total = amount.multiply(dates.rate()).setScale(2, RoundingMode.HALF_UP);
        System.out.println(amount.toPlainString() + " " + from + " = " + total.toPlainString() + " " + to);
        System.out.println("Tasa del " + dates.lastUpdate());
    }

    private String ask(String question) {
        System.out.println(question);
        return teclado.nextLine().strip();
    }

    private String askCurrency(String question) {
        while (true) {
            String code = ask(question).toUpperCase(Locale.ROOT);
            if (code.matches("[A-Z]{3}")) {
                return code;
            }
            System.out.println("Una divisa se escribe con tres letras, como USD, EUR o COP.");
        }
    }

    /** Sin separador de miles: 1.500 son mil quinientos en Colombia y uno y medio en Estados Unidos. */
    private BigDecimal askAmount() {
        while (true) {
            String amount = ask("¿Cuánto deseas convertir?");
            if (amount.matches("\\d{1,15}([.,]\\d{1,2})?")) {
                return new BigDecimal(amount.replace(',', '.'));
            }
            System.out.println("Escribe el monto sin separador de miles y con dos decimales como máximo, como 1500 o 1500,50.");
        }
    }
}
