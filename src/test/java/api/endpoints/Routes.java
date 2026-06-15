package api.endpoints;

public class Routes {
	
	//https://petstore.swagger.io/v2/pet
	
	public static String base_url="https://petstore.swagger.io/v2";
	
	//User module
	
	public static String userpost_url=base_url+"/user";
	public static String userget_url=base_url+"/user/{username}";
	public static String userupdate_url=base_url+"/user/{username}";
	public static String userdelete_url=base_url+"/user/{username}";
	

}
