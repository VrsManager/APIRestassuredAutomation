package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import api.endpoints.UserEndpoints;
import api.payload.Userpojo;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTestFromXLSheet 
  {
           @Test(priority=1 , dataProvider="Data", dataProviderClass=DataProviders.class)	
          public void testPostUsers(String id, String username , String firstName, String lastName, String email , String password, 
        		  String phone , String status) throws JsonProcessingException
           {
				 Userpojo payload= new Userpojo();
				 payload.setId(Integer.parseInt(id));
				 payload.setUsername(username);
				 payload.setFirstName(firstName);
				 payload.setLastName(lastName);
				 payload.setEmail(email);
				 payload.setPassword(password);
				 payload.setPhone(phone);
				 payload.setUserStatus(Integer.parseInt(status));
	 
	       Response res=UserEndpoints.creatUser(payload);  
	       //res.then().log().all();
	       Assert.assertEquals(res.getStatusCode(), 200);
	       
	     /*  ObjectMapper object=new ObjectMapper();
	      String data= object.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
	       System.out.println(data);*/
           }

            @Test(priority=2, dataProvider="UserName",dataProviderClass=DataProviders.class)
             public  void getUserFromXL(String userName) {
            	 Response res=UserEndpoints.getUser(userName);
            	 res.then().log().all();
            	 Assert.assertEquals(res.getStatusCode(), 200);
             }
             
               @Test(priority=3 , dataProvider="UpdatedData", dataProviderClass=DataProviders.class)	
             public void testUpdateUser(String id, String username ,  String lastName, String email , String password, 
           		  String phone , String updatedName, String updatedStatus) throws JsonProcessingException
             {
   	             Userpojo payload= new Userpojo();
   	             payload.setId(Integer.parseInt(id));
 				 payload.setUsername(username); 				 
 				 payload.setLastName(lastName);
 				 payload.setEmail(email);
 				 payload.setPassword(password);
 				 payload.setPhone(phone);
 				 
   				 payload.setFirstName(updatedName);     
   		        payload.setUserStatus(Integer.parseInt(updatedStatus));
   				    				 
   				Response res= UserEndpoints.updateUser(payload, username);
   				Assert.assertEquals(res.getStatusCode(), 200);
   				res.then().log().all();
   				
   				ObjectMapper object=new ObjectMapper();
   		      String data= object.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
   		       System.out.println(data);
   				 
             }
             
             @Test(priority=4, dataProvider="UserName", dataProviderClass=DataProviders.class)
             public void deleteUserFromXL(String userName) {
            	 Response res=UserEndpoints.deleteUser(userName);
            	 Assert.assertEquals(res.getStatusCode(), 200);
             }
}
