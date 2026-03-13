package api.endpoints;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
//UserEndpoints.java
//Created to perform create,read,update and delete(CRUD) requests to the user API.

public class UserEndPoints {

    public static Response createUser(User payload) {

        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
        .when()
        .post(Routes.post_url);   // ✅
        System.out.println("URL: " + Routes.post_url);

        return response;
    }


	
	public static Response readUser(String username)
	{
	    Response response =
	        given()
	            .pathParam("username", username)
	        .when()
	            .get(Routes.get_url);

	    return response;
	}

	
	public static Response updateUser(String userName, User payload)
	{
		Response response= given()
		  .contentType(ContentType.JSON)
		  .accept(ContentType.JSON)
		  .pathParam("username",userName)
		  .body(payload)
		
		.when()
		  .put(Routes.update_url);
		return response;
	}
	
	public static Response deleteUser(String username) {
		Response response = given()
		        .pathParam("username", username)
		        .log().all()
		        .when()
		        .delete(Routes.delete_url);

		response.then().log().all();
		return response;

	}

}
