package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;



public class Userstests2 {

    Faker faker;
    User userPayload;
    
    
    private static final Logger logger = LogManager.getLogger(Userstests2.class);
    
    @BeforeClass
    public void setup() {

        faker = new Faker();
        userPayload = new User();

        userPayload.setId(faker.number().randomNumber());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setPassword(faker.internet().password(5,10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());
        
       
        
    }

    @Test(priority=1)
    public void PostUser()
    {
    	logger.info("---creating user---");
    	
        Response response = UserEndPoints2.createUser(userPayload);

        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),(200));
        
        logger.info("---created user---");
    }
    @Test(priority=2)
    public void GetUserByName()
    
    {
    	logger.info("---reading user info  ---");
    	
    	Response response= UserEndPoints2.readUser(this.userPayload.getUsername());
    	response.then().log().all();
    	Assert.assertEquals(response.getStatusCode(), 200);
    	
    	logger.info("--User info is displayed  ---");
    }
    
    @Test(priority=3)
    public void UpdateUserByName()
    {
    	logger.info("---Updating user info  ---");
    	
    	//update data using payload
    	userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());
        
        Response response= UserEndPoints2.updateUser(this.userPayload.getUsername(),userPayload);
    	response.then().log().body().statusCode(200);
    	//Assert.assertEquals(response.getStatusCode(), 200);
    	
    	//checking data after update
    	Response responseAfterupdate = UserEndPoints2.readUser(this.userPayload.getUsername());
        Assert.assertEquals(responseAfterupdate.getStatusCode(), 200);
        
        logger.info("---updated user info  ---");
    }
    
    @Test(priority=4)
    public void deleteUser()
    {
    	logger.info("---deleting user info  ---");
    	
    	Response response = UserEndPoints2.deleteUser(this.userPayload.getUsername());
    	Assert.assertEquals(response.getStatusCode(), 200);
    	
    	logger.info("---deleted user info  ---");
    }
}
