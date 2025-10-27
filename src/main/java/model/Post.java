package model;

public class Post {
    private int userId;
    private int id;
    private String title;
    private String body;

    // Getters
    public int getUserId() {
        return userId;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    // Mostrar bonito
    @Override
    public String toString() {
        return "Post ID: " + id +
                "\nTítulo: " + title +
                "\nContenido: " + body + "\n";
    }
}
