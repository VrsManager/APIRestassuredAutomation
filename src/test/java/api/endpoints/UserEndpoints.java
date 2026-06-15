package api.endpoints;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import api.payload.Userpojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

// created for CRUD operations
public class UserEndpoints 
{
    @Test
    public static Response creatUser(Userpojo payload) 
    {
    	Response response=given()
    	          .contentType(ContentType.JSON)
    	          .accept(ContentType.JSON).body(payload)
    	.when()
    	           .post(Routes.userpost_url);
    	return response;	
    }
    
    @Test
    public static Response getUser(String username) 
    {
    	Response response=given().pathParam("username", username)
    	          .contentType(ContentType.JSON)
    	          .accept(ContentType.JSON)
    	.when()
    	           .get(Routes.userget_url);
    	return response;	
    }
    
    @Test
    public static Response updateUser(Userpojo payload, String username) 
    {
    	Response response=given()
    	          .contentType(ContentType.JSON)
    	          .accept(ContentType.JSON).body(payload).pathParam("username", username)
    	.when()
    	           .put(Routes.userupdate_url);
    	return response;	
    }
    
    @Test
    public static Response deleteUser(String username) 
    {
    	Response response=given()
    	          .contentType(ContentType.JSON)
    	          .accept(ContentType.JSON).pathParam("username", username)
    	.when()
    	           .delete(Routes.userdelete_url);
    	return response;	
    }
}
