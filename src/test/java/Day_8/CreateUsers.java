package Day_8;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import com.github.javafaker.Faker;

public class CreateUsers {
	
	
	//CHAINING
	@Test
	void test_CreateUser(ITestContext context)
	{
		Faker faker=new Faker();
	
		JSONObject data=new JSONObject();
	
		data.put("name", faker.name().fullName());
		data.put("Gender", "Male");
		data.put("email", faker.internet().safeEmailAddress());
		data.put("Status","In active");
		
		String bearerToken="c35e10e748c6f113775527bcef204e9929b4c9f4b995a8ee253eec46aed57b06";
		
		int	id= given()
				.headers("Authentication","Bearer "+bearerToken)
				.contentType("application/json")
				.body(data.toString())
				
		.when()
			.post("https://gorest.co.in/public/v2/users")
			.jsonPath().getInt("id");
		System.out.println(id);
		
		context.setAttribute("user_id", id);
		
	
	}

}
