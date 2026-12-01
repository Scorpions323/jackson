package es.etg.daw;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Ejercicio1User {
    private static final String URL = "https://jsonplaceholder.typicode.com/users/1";
    private static final String ACCEPT = "Accept";
    private static final String APPLICATION_JSON = "application/json";
    private static final int ESTADO_OK = 200;
    private static final String FORMATO_SALIDA = "Nombre: %s%nCorreo electrónico: %s";
    private static final String ERROR_ESTADO = "La API respondió con el código HTTP %d";
    private static final String ERROR_IO = "Error de entrada/salida o de red: %s";
    private static final String ERROR_INTERRUPCION = "La petición fue interrumpida: %s";

    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .header(ACCEPT, APPLICATION_JSON)
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != ESTADO_OK) {
                System.err.println(String.format(ERROR_ESTADO, response.statusCode()));
                return;
            }

            User user = mapper.readValue(response.body(), User.class);

            String resultado = String.format(FORMATO_SALIDA, user.getName(), user.getEmail());
            System.out.println(resultado);

        } catch (IOException e) {
            System.err.println(String.format(ERROR_IO, e.getMessage()));
        } catch (InterruptedException e) {
            System.err.println(String.format(ERROR_INTERRUPCION, e.getMessage()));
            Thread.currentThread().interrupt();
        }
    }
}