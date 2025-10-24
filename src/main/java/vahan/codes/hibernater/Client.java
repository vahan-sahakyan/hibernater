package vahan.codes.hibernater;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import vahan.codes.hibernater.model.JsonPlaceholderUser;
import vahan.codes.hibernater.model.Post;
import vahan.codes.hibernater.service.JsonPlaceholderService;

import java.util.List;

public class Client {
    private static final ObjectMapper objectMapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static void main(String[] args) {
        JsonPlaceholderService service = new JsonPlaceholderService();

        System.out.println("=== JSONPlaceholder Client Demo ===\n");

        try {
            // Fetch all posts
            System.out.println("1. Fetching all posts (first 3):");
            var allPosts = service.getAllPosts();
            System.out.println("Total posts: " + allPosts.size());
            if (!allPosts.isEmpty()) {
                List<Post> firstThreePosts = allPosts.stream().limit(3).toList();
                System.out.println("First 3 posts in JSON format:");
                System.out.println(objectMapper.writeValueAsString(firstThreePosts));
            }
            System.out.println();

            // Fetch a specific post
            System.out.println("2. Fetching post with ID 1:");
            var post = service.getPostById(1L);
            if (post != null) {
                System.out.println("Post in JSON format:");
                System.out.println(objectMapper.writeValueAsString(post));
            }
            System.out.println();

            // Fetch all users
            System.out.println("3. Fetching all users (first 2):");
            var allUsers = service.getAllUsers();
            System.out.println("Total users: " + allUsers.size());
            if (!allUsers.isEmpty()) {
                List<JsonPlaceholderUser> firstTwoUsers = allUsers.stream().limit(2).toList();
                System.out.println("First 2 users in JSON format:");
                System.out.println(objectMapper.writeValueAsString(firstTwoUsers));
            }
            System.out.println();

            // Fetch a specific user
            System.out.println("4. Fetching user with ID 1:");
            var user = service.getUserById(1L);
            if (user != null) {
                System.out.println("User in JSON format:");
                System.out.println(objectMapper.writeValueAsString(user));
                System.out.println(user.address().geo().lat());
            }
            System.out.println();

            // Fetch posts by a specific user
            System.out.println("5. Fetching posts by user ID 1:");
            var userPosts = service.getPostsByUserId(1L);
            System.out.println("Posts by user 1 (count: " + userPosts.size() + "):");
            System.out.println("Posts in JSON format:");
            System.out.println(objectMapper.writeValueAsString(userPosts));

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n=== Demo completed ===");
    }
}
