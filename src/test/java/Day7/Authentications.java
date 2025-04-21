package Day7;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
public class Authentications {

	
	//BASIC AUTHENTICATUON
	//@Test(priority=1)
	void testbasicAuthentication()
	{
		given()
			.auth().basic("postman", "password")
			
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.body("authenticated",equalTo(true))
			.log().all();
		
	}
	
	//DIGEST AUTHETICATION
//	@Test(priority=2)
	void testDigestAuthentication()
	{
		
		given()
			.auth().digest("postman", "password")
		
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
			
	}
	
	//PREEMPTIVE AUTHETICATION
//	@Test(priority=3)
	void testPreemptiveAuthentication()
	
	{
		
		
		given()
			.auth().preemptive().basic("postman", "password")
		
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
	}
	
	
	//BEARER AUTHETICATION
//	@Test(priority=4)
	void testBearerAuthentication()
	{
		
		String bearerToken="ghp-24pH0ICzicasswwwwwwsjhhfqgqgh";
		
		given()
			.headers("Authorization", "Bearer"+bearerToken)
		.when()
			.get("https://api,github.com/user/repos")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
	//OAUTH_1 AUTHENTICATION
//	@Test(priority=5)
	void testOauth1Authentication()
	{
		
		given()
			.auth().oauth("Consumerkey", "Consumersecrat","acessToken","tokenSecrate")
		
		.when()
			.get("url")
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
	//OAUTH_2 AUTHETICATION
//	@Test(priority=6)
	void testOauth2Authetication() {
		
		given()
			.auth().oauth2("ghp-2ph02354uhhbg----")
		.when()
			.get("https://api.github.com/user/repos")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	
	
	@Test(priority=7)
	void testAPIKEYAuthetication()
	
	
	//METHOD 1
	{
	/*	 given()
		 	.queryParam("appid", "fe9c5cddb77----") //--------> appid is a APIKEY like keys and values pair
		 
		.when()
			.get("https://api.openweathermap.org/data/2.5/forecast/daily?q=Delhi&units=metrics&cnt=7")
		.then()
			.statusCode(200)
			.log().all();
		
		*/
		
		
	//METHOD 2
		
		given()
			.queryParam("appid", "fe9c5cdddb7u000o0---")
			
			.pathParam("mypath", "data/2.5/forecast/daily?")
			
			.queryParam("q","Delhi")
			
			.queryParam("units", "metric")
			
			.queryParam("cnt","7")
			
		.when()
			.get("https://api.openweathermap.org/{mypath}")
			
		.then()
			.log().all();
		
	}
	
	
	
	
}
