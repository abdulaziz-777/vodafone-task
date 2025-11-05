package jsonPlaceholder.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import jsonPlaceholder.client.PostApiClient;
import jsonPlaceholder.models.Post;

import static org.testng.Assert.*;

@Epic("JSONPlaceholder API")
@Feature("Posts Endpoint Tests")
public class APITests {

    private PostApiClient postApiClient;
    private Post testPost;
    private final Integer KNOWN_POST_ID = 1;

    @BeforeClass
    public void setup() {
        postApiClient = new PostApiClient();
        testPost = new Post();
        testPost.setUserId(1);
        testPost.setTitle("Automation Test Title");
        testPost.setBody("This is a test post created during automation testing.");
    }

    @Test(priority = 1)
    @Story("Retrieve all posts")
    @Description("Verify that the endpoint for retrieving posts returns a successful response (HTTP 200).")
    public void verifyGetAllPosts() {
        Response response = postApiClient.getAllPosts();

        assertEquals(response.getStatusCode(), 200, "Expected status code 200.");
        assertFalse(response.jsonPath().getList("$").isEmpty(), "Post list should not be empty.");
    }

    @Test(priority = 2)
    @Story("Retrieve a single post by ID")
    @Description("Verify that retrieving a specific post by ID returns a successful response and correct post details.")
    public void verifyGetSinglePostById() {
        Response response = postApiClient.getPostById(KNOWN_POST_ID);

        assertEquals(response.getStatusCode(), 200, "Expected status code 200.");
        Post retrievedPost = response.as(Post.class);
        assertEquals(retrievedPost.getId(), KNOWN_POST_ID, "Post ID should match the requested ID.");
        assertNotNull(retrievedPost.getTitle(), "Post title should not be null.");
    }

    @Test(priority = 3)
    @Story("Create a new post")
    @Description("Verify that a new post can be created successfully with the correct data.")
    public void verifyCreatingNewPost() {
        Response response = postApiClient.createPost(testPost);

        assertEquals(response.getStatusCode(), 201, "Expected status code 201 for post creation.");
        Post createdPost = response.as(Post.class);
        assertNotNull(createdPost.getId(), "Post ID should not be null after creation.");
        assertEquals(createdPost.getTitle(), testPost.getTitle(), "Title should match the created post.");
        assertEquals(createdPost.getBody(), testPost.getBody(), "Body should match the created post.");
    }

    @Test(priority = 4)
    @Story("Update an existing post")
    @Description("Verify that an existing post can be updated successfully and the response reflects the change.")
    public void verifyUpdatingPost() {
        testPost.setTitle("Updated Title - Automation Test");
        testPost.setBody("Updated post body for automation test.");

        Response response = postApiClient.updatePost(KNOWN_POST_ID, testPost);

        assertEquals(response.getStatusCode(), 200, "Expected status code 200 for post update.");
        Post updatedPost = response.as(Post.class);
        assertEquals(updatedPost.getTitle(), testPost.getTitle(), "Updated title doesn't match expected value.");
        assertEquals(updatedPost.getBody(), testPost.getBody(), "Updated body doesn't match expected value.");
    }

    @Test(priority = 5)
    @Story("Delete an existing post")
    @Description("Verify that a post can be deleted successfully.")
    public void verifyDeletingPost() {
        Response response = postApiClient.deletePost(KNOWN_POST_ID);

        // JSONPlaceholder returns 200 for DELETE (though real APIs may use 204)
        assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204,
                "Expected status code 200 or 204 for post deletion.");
    }

    @Test(priority = 6)
    @Story("Retrieve comments for a post")
    @Description("Verify that retrieving comments for a specific post returns correct data.")
    public void verifyGetCommentsForPost() {
        Response response = postApiClient.getCommentsForPost(KNOWN_POST_ID);

        assertEquals(response.getStatusCode(), 200, "Expected status code 200 for comments retrieval.");
        assertFalse(response.jsonPath().getList("$").isEmpty(), "Comments list should not be empty.");
    }
}
