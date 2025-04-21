package Day_8;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;
public class DeleteUsers {
	
	@Test
	void test_Deleteusers(ITestContext context)
	
	{
		String bearerToken="c35e10e748c6f113775527bcef204e9929b4c9f4b995a8ee253eec46aed57b06";
		
		int id= (int) context.getAttribute("user_id");//this should come from create user
		given()
			.headers("Authentication","Bearer "+bearerToken)
			.pathParam("id",id)
		
		.when()
			.delete("https://gorest.co.in/public/v2/users{id}")
		.then()
			.statusCode(200)
			.log().all();
		
		
	}

}
