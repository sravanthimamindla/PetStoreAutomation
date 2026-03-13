package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

// Created to perform CRUD requests to the User API

public class UserEndPoints2 {

    // Load routes.properties
    static ResourceBundle routes = ResourceBundle.getBundle("routes");

    static String base_url = routes.getString("base_url");
    static String post_url = routes.getString("post_url");
    static String get_url = routes.getString("get_url");
    static String update_url = routes.getString("update_url");
    static String delete_url = routes.getString("delete_url");

    // CREATE USER
    public static Response createUser(User payload) {

        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)

        .when()
                .post(base_url + post_url);

        return response;
    }

    // READ USER
    public static Response readUser(String username) {

        System.out.println(base_url + get_url);   // 👈 Debug line

        Response response = given()
                .pathParam("username", username)

        .when()
                .get(base_url + get_url);

        return response;
    }

    // UPDATE USER
    public static Response updateUser(String username, User payload) {

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .pathParam("username", username)
                    .body(payload)

                .when()
                    .put(base_url + update_url);

        return response;
    }

    // DELETE USER
    public static Response deleteUser(String username) {

        Response response =
                given()
                    .pathParam("username", username)
                    .log().all()

                .when()
                    .delete(base_url + delete_url);

        response.then().log().all();

        return response;
    }
}