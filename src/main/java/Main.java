import model.Post;
import service.ApiService;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ApiService apiService = new ApiService();

        try {
            List<Post> posts = apiService.obtenerPosts();

            System.out.println("✅ Conexión exitosa con la API");
            System.out.println("Mostrando los primeros 5 posts:\n");

            for (int i = 0; i < 5; i++) {
                System.out.println(posts.get(i));
            }

        } catch (IOException | InterruptedException e) {
            System.out.println("❌ Error al obtener los datos: " + e.getMessage());
        }
    }
}
