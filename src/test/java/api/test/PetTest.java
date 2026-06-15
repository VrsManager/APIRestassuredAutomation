package api.test;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndpoints;
import api.payload.PetCategory;
import api.payload.PetTag;
import api.payload.Petpojo;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class PetTest {
    public Logger logger;
	Faker faker;
	Petpojo petpojo;
	
	@BeforeClass
	void dataSetup() {
		faker=new Faker();
		petpojo=new Petpojo();
		petpojo.setId(faker.number().numberBetween(1000, 10000));
		petpojo.setName(faker.name().fullName());
		petpojo.setStatus(faker.options().option("available","notavailable","active","Inactive"));
		
		PetCategory cat = new PetCategory();
		cat.setId(faker.number().numberBetween(100, 999));
		cat.setName(faker.name().fullName());
		petpojo.setPetcat(cat);
		
		PetTag tag= new PetTag();
		tag.setId(faker.number().numberBetween(100, 999));
		tag.setName(faker.name().fullName());
		List<PetTag> tags=new ArrayList<>();
		tags.add(tag);
		petpojo.setTags(tags);
		
		List<String> url= new ArrayList<>();
		url.add(faker.internet().url());
		url.add(faker.internet().url());
		petpojo.setPhotoUrl(url);
		logger=LogManager.getLogger(this.getClass());
		// OR
     	//	petpojo.setPhotoUrl(Arrays.asList(faker.internet().url(),faker.internet().url()));
	}
	
	@Test(priority=1)
	void createPetTest() {
		
		logger.info("*************** Create Pet Started***********");
		Response res=PetEndpoints.createPet(petpojo);
		Assert.assertEquals(res.getStatusCode(), 200);
		res.then().log().all();
		res.then().header("content-type", "application/json");
		Assert.assertEquals(res.getHeader("access-control-allow-headers"), "Content-Type, api_key, Authorization");
		Assert.assertEquals(res.getHeader("access-control-allow-methods"), "GET, POST, DELETE, PUT");
		logger.info("*************** Pet created successfully ***********");
		
	}
	
	@Test(priority=2)
	void getPet() {
		logger.info("*************** Getting Pet Started***********");
		Response res=PetEndpoints.getPet(petpojo.getId());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("***************Pet is Displayed*************");
	}
	
	@Test(priority=3)
	void updatePet() {
		logger.info("*************** Pet update Started***********");
		
		Response res=PetEndpoints.updatePet(petpojo, petpojo.getId());
		res.then().log().all();
		Headers headers= res.getHeaders();
		for (Header  header : headers) {
			
			System.out.println(header.getName()+" : "+header.getValue());
		}
		logger.info("*************** Pet updated successfully***********");
	}
	
	@Test(priority=4)
	void deletePet() {
		logger.info("*************** Pet delete Started***********");
		Response res=PetEndpoints.deletePet(petpojo.getId());
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("*************** Pet deleted ***********");
	}
	
}
