package jsonPlaceholder.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import jsonPlaceholder.config.ApiConfig;
import jsonPlaceholder.models.Post;

import static io.restassured.RestAssured.given;

public class PostApiClient {

    static {
        RestAssured.baseURI = ApiConfig.BASE_URL;
    }

    /**
     * GET all posts
     */
    public Response getAllPosts() {
        return given()
                .when()
                .get(ApiConfig.POSTS_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    /**
     * GET a specific post by ID
     */
    public Response getPostById(int postId) {
        return given()
                .when()
                .get(ApiConfig.POSTS_ENDPOINT + "/" + postId)
                .then()
                .extract()
                .response();
    }

    /**
     * POST create a new post
     */
    public Response createPost(Post post) {
        return given()
                .contentType("application/json")
                .body(post)
                .when()
                .post(ApiConfig.POSTS_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    /**
     * PUT update an existing post
     */
    public Response updatePost(int postId, Post post) {
        return given()
                .contentType("application/json")
                .body(post)
                .when()
                .put(ApiConfig.POSTS_ENDPOINT + "/" + postId)
                .then()
                .extract()
                .response();
    }

    /**
     * DELETE a post
     */
    public Response deletePost(int postId) {
        return given()
                .when()
                .delete(ApiConfig.POSTS_ENDPOINT + "/" + postId)
                .then()
                .extract()
                .response();
    }

    /**
     * GET comments for a specific post
     */
    public Response getCommentsForPost(int postId) {
        return given()
                .when()
                .get(ApiConfig.POSTS_ENDPOINT + "/" + postId + "/comments")
                .then()
                .extract()
                .response();
    }
}
