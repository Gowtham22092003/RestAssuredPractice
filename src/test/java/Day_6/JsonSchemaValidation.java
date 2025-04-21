package Day_6;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;

public class JsonSchemaValidation {

	@Test
	void jsonSchemaValidation()
	{
		given()
		
		.when()
			.get("http://localhost:3000/store")
		.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("storeJsonSchema.json"));
		
		
		
	}
	
	
	@Test
	void XMLSchemaValidaton()
	
	{
		
		given()
		
		.when()
			.get("https://restai.adequateshop.com/api/Traveller")
		.then()
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("tarveler.xsd"));
		
	}
	
}
