package api.payload;

import java.util.List;

												/*{
													  "id": 1234,
													  "category":   {
																			    "id": 120,
																			    "name": "brownie"
													                        },
													  "name": "doggie",
													  "photoUrls": [
																			    "www.ganesha.com",
																			    "www.face.co.in"
													                       ],
													  "tags": [
																	    {
																			      "id": 25,
																			      "name": "govinda"
																	    }
													  ],
													  "status": "available"
													}*/
public class Petpojo {
	int id;
	String name;
	String status;
	PetCategory petcat; // it is a single object and not an array (like json object having all fields) 
	List<String> photoUrl;
	List<PetTag> tags;  // it is an array of objects // infact one object is there
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public PetCategory getPetcat() {
		return petcat;
	}
	public void setPetcat(PetCategory petcat) {
		this.petcat = petcat;
	}
	public List<String> getPhotoUrl() {
		return photoUrl;
	}
	public void setPhotoUrl(List<String> photoUrl) {
		this.photoUrl = photoUrl;
	}
	public List<PetTag> getTags() {
		return tags;
	}
	public void setTags(List<PetTag> tags) {
		this.tags = tags;
	}
	
	
	}

 

