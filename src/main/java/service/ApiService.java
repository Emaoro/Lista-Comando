package service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Post;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiService {

    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    public List<Post> obtenerPosts() throws IOException, InterruptedException {
        // Crear cliente HTTP
        HttpClient client = HttpClient.newHttpClient();

        // Crear petición
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .build();

        // Enviar petición y obtener respuesta
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Parsear JSON a lista de objetos Post usando Gson
        Gson gson = new Gson();
        Type listType = new TypeToken<List<Post>>() {}.getType();
        return gson.fromJson(response.body(), listType);
    }
}
