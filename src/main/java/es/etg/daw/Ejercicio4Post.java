package es.etg.daw;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Ejercicio4Post {
    private static final String URL = "https://jsonplaceholder.typicode.com/posts";
    private static final int USER_ID = 1;
    private static final String TITULO = "Aprendiendo Jackson y Maven";
    private static final String BODY = "Este es el contenido de prueba para la petición POST.";
    private static final String CONTENT_TYPE = "Content-Type";
    private static final String APPLICATION_JSON = "application/json";
    private static final int ESTADO_CREADO = 201;
    private static final String FORMATO_SALIDA = "Post creado con éxito.%nNuevo ID asignado: %d%nTítulo: %s";
    private static final String ERROR_ESTADO = "La API respondió con el código HTTP %d";
    private static final String ERROR_IO = "Error de entrada/salida o de red: %s";
    private static final String ERROR_INTERRUPCION = "La petición fue interrumpida: %s";

    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        try {
            Post nuevoPost = new Post();
            nuevoPost.setUserId(USER_ID);
            nuevoPost.setTitle(TITULO);
            nuevoPost.setBody(BODY);

            String jsonPayload = mapper.writeValueAsString(nuevoPost);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header(CONTENT_TYPE, APPLICATION_JSON)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != ESTADO_CREADO) {
                System.err.println(String.format(ERROR_ESTADO, response.statusCode()));
                return;
            }

            Post postCreado = mapper.readValue(response.body(), Post.class);

            String resultado = String.format(FORMATO_SALIDA, postCreado.getId(), postCreado.getTitle());
            System.out.println(resultado);

        } catch (IOException e) {
            System.err.println(String.format(ERROR_IO, e.getMessage()));
        } catch (InterruptedException e) {
            System.err.println(String.format(ERROR_INTERRUPCION, e.getMessage()));
            Thread.currentThread().interrupt();
        }
    }
}