package com.alura_challenge_2.modulo;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Lee la clave de la variable de entorno o, si no existe, del archivo .env. */
public final class ApiKey {

    private static final String NAME = "EXCHANGE_RATE_API_KEY";
    private static final Path FILE = Path.of(".env");

    private ApiKey() {
    }

    public static String load() throws IOException {
        String key = System.getenv(NAME);
        if ((key == null || key.isBlank()) && Files.exists(FILE)) {
            Properties file = new Properties();
            try (Reader reader = Files.newBufferedReader(FILE)) {
                file.load(reader);
            }
            key = file.getProperty(NAME);
        }
        if (key == null || !key.strip().matches("[0-9a-zA-Z]+")) {
            throw new IOException("Falta tu clave de ExchangeRate-API. Copia .env.example como .env y ponla en " + NAME + ".");
        }
        return key.strip();
    }
}
