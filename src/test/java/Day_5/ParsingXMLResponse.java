package Day_5;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class ParsingXMLResponse {

	
	@Test
	void testXMLResponse()
	{
		
		//APPROACH 1
		
		
		given()
	
		.when()
			.get("https://restapi.adequateshop.com/api/Traveler?page=1")
		.then();
	
	}
	
}
