package com.alura_challenge_2.modulo;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class API {

    private static final String URL_BASE = "https://v6.exchangerate-api.com/v6/";
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    private final HttpClient client = HttpClient.newBuilder().connectTimeout(TIMEOUT).build();
    private final Gson gson = new Gson();
    private final String key;

    public API(String key) {
        this.key = key;
    }

    public Dates latest(String base) throws IOException, InterruptedException {
        return get("latest/" + base);
    }

    public Dates pair(String from, String to) throws IOException, InterruptedException {
        return get("pair/" + from + "/" + to);
    }

    /** La clave viaja en una cabecera y no en la URL, para que no aparezca en registros ni en errores. */
    private Dates get(String path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(URL_BASE + path))
                .timeout(TIMEOUT)
                .header("Authorization", "Bearer " + key)
                .build();
        HttpResponse<String> response;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new IOException("No se pudo conectar con ExchangeRate-API. Revisa tu conexión a internet.", e);
        }

        Dates dates;
        try {
            dates = gson.fromJson(response.body(), Dates.class);
        } catch (JsonSyntaxException e) {
            dates = null;
        }
        if (dates == null || !"success".equals(dates.result())) {
            throw new IOException(explain(dates == null ? null : dates.errorType(), response.statusCode()));
        }
        return dates;
    }

    private static String explain(String errorType, int status) {
        if (errorType == null) {
            return "ExchangeRate-API respondió algo inesperado (HTTP " + status + ").";
        }
        return switch (errorType) {
            case "unsupported-code" -> "Esa divisa no existe o la API no la conoce.";
            case "invalid-key" -> "La clave no es válida. Revisa EXCHANGE_RATE_API_KEY.";
            case "inactive-account" -> "La cuenta de esa clave no está activa. Confirma el correo en ExchangeRate-API.";
            case "quota-reached" -> "Se acabaron las consultas de tu plan por ahora.";
            default -> "ExchangeRate-API rechazó la consulta: " + errorType + ".";
        };
    }
}
