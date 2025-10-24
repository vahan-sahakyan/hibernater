package vahan.codes.hibernater.service;

import org.springframework.web.client.RestTemplate;
import vahan.codes.hibernater.model.JsonPlaceholderUser;
import vahan.codes.hibernater.model.Post;

import java.util.Arrays;
import java.util.List;

public class JsonPlaceholderService {
    private final RestTemplate restTemplate;
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    public JsonPlaceholderService() {
        this.restTemplate = new RestTemplate();
    }

    public List<Post> getAllPosts() {
        String url = BASE_URL + "/posts";
        var posts = restTemplate.getForObject(url, Post[].class);
        System.out.println(posts);
        return posts != null ? Arrays.asList(posts) : List.of();
    }

    public Post getPostById(Long id) {
        String url = BASE_URL + "/posts/" + id;
        return restTemplate.getForObject(url, Post.class);
    }

    public List<JsonPlaceholderUser> getAllUsers() {
        String url = BASE_URL + "/users";
        JsonPlaceholderUser[] users = restTemplate.getForObject(url, JsonPlaceholderUser[].class);
        return users != null ? Arrays.asList(users) : List.of();
    }

    public JsonPlaceholderUser getUserById(Long id) {
        String url = BASE_URL + "/users/" + id;
        return restTemplate.getForObject(url, JsonPlaceholderUser.class);
    }

    public List<Post> getPostsByUserId(Long userId) {
        String url = BASE_URL + "/posts?userId=" + userId;
        Post[] posts = restTemplate.getForObject(url, Post[].class);
        return posts != null ? Arrays.asList(posts) : List.of();
    }
}
