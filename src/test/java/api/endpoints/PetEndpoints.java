package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import org.testng.annotations.Test;

import api.payload.Petpojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndpoints 
{
    static ResourceBundle getURLs()
      {
	            ResourceBundle url =ResourceBundle.getBundle("SwagerStoreAndPetURL");
	            return url;
       }
    
	@Test
	public static Response createPet(Petpojo payload) {
		String url=getURLs().getString("petpost_url");
		
		Response res=given()
				                         .contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
				              .when()
				                          .post(url); 
		return res;
	}
	
	@Test
	public static Response getPet(int id) {
		
		String url=getURLs().getString("petget_url");
		
		Response res=given()
                                          .contentType(ContentType.JSON).accept(ContentType.JSON).pathParam("petid", id)
                              .when()
                                          .get(url);
		return res;
		
	}
	
	@Test
	public static Response updatePet(Petpojo payload, int id) {
		
            String url=getURLs().getString("petupdate_url");
		
		Response res=given()
                                          .contentType(ContentType.JSON).accept(ContentType.JSON).pathParam("petid", id).body(payload)
                              .when()
                                          .put(url);
		return res;
	}
	
	@Test
	public static Response deletePet(int id) {
		
                     String url=getURLs().getString("petdelete_url");
		
		Response res=given()
                                          .contentType(ContentType.JSON).accept(ContentType.JSON).pathParam("petid", id)
                              .when()
                                          .get(url);
		return res;
	}
}
