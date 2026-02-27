package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {
	
	@Test(priority = 1,dataProvider="Data",dataProviderClass=DataProviders.class)
	public void testPostUser(String UserId,String userName,String fname,String lname,String useremail,String password, String phone) throws Exception{
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(UserId));
		userPayload.setUsername(userName);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(useremail);
		userPayload.setPassword(password);
		userPayload.setPhone(phone);
		
		Response response = UserEndPoints.createUser(userPayload);
		Assert.assertEquals(response.getStatusCode(), 200);
			
		
	}
	
	@Test(priority = 2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void testDeleteUser(String userName) throws Exception{
		
		Response response = UserEndPoints.deleteUser(userName);
		Assert.assertEquals(response.getStatusCode(), 200);
			
		
	}

}
