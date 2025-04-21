package Day_4;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PassingJSONResponseData {

	
	//@Test(priority=1)
	void testJSONResponse()
	
	{
		
		//APPROACH 1
		
	/*	given()
			.contentType("ContentType.JSON")
		.when()
			.get("http://localhost:3000/store")
		.then()
			.statusCode(200)
			.body("book[2].title",equalTo(" The Lord of Rings"))
			.log().headers();
			
		*/
		
		
		
		//APPROACH 2
		
		Response res=given()
			.contentType("ContentType.JSON")
		.when()
			.get("http://localhost:3000/store");
		
			Assert.assertEquals(res.getStatusCode(), 200);
			
			Assert.assertEquals(res.header("Content-Type"), "application/json");
			
			String	bookname=res.jsonPath().get("book[2].title").toString();
			Assert.assertEquals(bookname," The Lord of Rings");
			
			
		
			
	}
	
		@Test(priority=2)
		void testJSONResponseBody()
		{
			
			
			Response res=given()
					.contentType(ContentType.JSON)
			.when()
					.get("http://localhost:3000/store");
			
		
				//USING JSON Object class
			JSONObject jo=new JSONObject(res.toString());//Converting response to JSON Object
			
		/*	for(int i=0;i<jo.getJSONArray("book").length();i++) 
			{
				
			String	booktitle=jo.getJSONArray("book").getJSONObject(i).get("title").toString();
			
			System.out.println(booktitle);
			}
			
			*/
			
			//Seraching for book --------> Validation-1
			boolean status=false;
			
			for(int i=0;i<jo.getJSONArray("book").length();i++)
			{
			String	booktitle=jo.getJSONArray("book").getJSONObject(i).get("title").toString();
			
				if(booktitle.equals(" The Lord of Rings"))
					
				{
					status=true;
					break;
					
				}
			
			}
			Assert.assertEquals(status,true);
			
			
			//Validate totalprice of books
			
			double totalprice=0;
			
			for(int i=0;i<jo.getJSONArray("book").length();i++)
			{
				
			String	price=jo.getJSONArray("book").getJSONObject(i).get("price").toString();
			
			
			totalprice=totalprice+Double.parseDouble(price);
			
			}
			
			System.out.println(totalprice);
			
		}
	
	
}
