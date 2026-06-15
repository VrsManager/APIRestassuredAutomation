package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.Userpojo;
import io.restassured.response.Response;

public class UserTest
{
	Faker faker;
	Userpojo userpayload;
	public Logger logger;
	
	@BeforeClass
   public  void setup() 
   {
	   faker=new Faker();
	   userpayload= new Userpojo();
	   
	   userpayload.setId(faker.number().numberBetween(1000, 10000));
	   userpayload.setFirstName(faker.name().firstName());
	   userpayload.setLastName(faker.name().lastName());
	   userpayload.setEmail(faker.internet().safeEmailAddress());
	   userpayload.setPassword(faker.internet().password(8, 12));
	   userpayload.setUsername(faker.name().username());
	   userpayload.setPhone(faker.phoneNumber().cellPhone());
	   userpayload.setUserStatus(faker.number().numberBetween(0, 1));   
	   
	   // Logging
	   logger=LogManager.getLogger(this.getClass());
   }
	
	@Test(priority=1)
	void createUserTest() {
		logger.info("************User creation started************");
	     Response response = UserEndpoints.creatUser(userpayload);
	         response.then().log().all();
	     
	     Assert.assertEquals(response.getStatusCode(), 200);
	     logger.info("************User created successfully***********");
	}
	
	@Test(priority=2)
	void getUser() {		
		logger.info("************Reading User************");
			Response response=UserEndpoints.getUser(userpayload.getUsername());
			response.then().log().all();
			Assert.assertEquals(response.getStatusCode(),200);
			logger.info("************User displayed************");
		}
	
	@Test(priority=3)
	void updateUser() {
		logger.info("************User updation started************");
		userpayload.setFirstName(faker.name().firstName());
		Response res=UserEndpoints.updateUser(userpayload, userpayload.getUsername());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		
		System.out.println(userpayload.getFirstName());		
		logger.info("************User updated ************");
	}
	
	@Test(priority=4)
	void deleteUser() {
		logger.info("************User deletion started************");
		Response res=UserEndpoints.deleteUser(userpayload.getUsername());
		res.then().log().all();
		System.out.println("username : "+userpayload.getUsername());
		System.out.println("Firstname : "+userpayload.getFirstName());
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("************User deleted ************");
	}
}
