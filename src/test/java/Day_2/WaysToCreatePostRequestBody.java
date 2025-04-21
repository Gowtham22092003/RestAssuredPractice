package Day_2;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

/*
	Diff Ways to Create POST request Body
	
	1) POST request body using HashMap
	2) POST request body creation using org.json
	3) POST request body creation using POJO Class
	4) POST request body external json file data
 */

public class WaysToCreatePostRequestBody {
	

	//1) POST request body using Hashmap
	
//	@Test(priority=1)
	void testPostUsingHashMap() 
	{
		
		HashMap data=new HashMap();
		
		data.put("name","Gowtham");
		data.put("location", "chennai");
		data.put("phone", "123456789");
		
		String CourseArr[]= {"java", "selenium"};
		data.put("courses", CourseArr);
		
		given()
		
			.contentType("application/json")
			.body(data)
			
		.when()
		
			.post("http://localhost:3000/students")
			
		.then()
			
			.statusCode(201)
			.body("name",equalTo("Gowtham"))
			.body("location",equalTo("chennai"))
			.body("phone", equalTo("123456789"))
			.body("courses[0]",equalTo("java"))
			.body("courses[1]",equalTo("selenium"))
			//.header("Content-Type","applications/json; charset=utf-8")
			.log().all();
			
		
	}
	
	
	//2 Deleting Students Record
	

//	@Test(priority=2)
	void testDelete() 
	
	{
		
		when()
			.delete("http://localhost:3000/students/cce6")
			
		.then()
			.statusCode(200);
				
		
		
	}
// 2 USING JSON LIBRARAY	
	
//	@Test(priority=1)
	void testPostUsingJSONLibrary()
	{
		
		JSONObject data=new JSONObject();
		
		data.put("name","Gowtham");
		data.put("location","chennai");
		data.put("phone","123456789");
		String courseArr[]= {"java","selenium"};
		
		data.put("courses",courseArr);
	
		given()
			.contentType("application/json")
			.body(data.toString())	
			
		.when()
			.post("http://localhost:3000/students")
			
		.then()
			.statusCode(201)
			.body("name",equalTo("Gowtham"))
			.body("location",equalTo("chennai"))
			.body("phone",equalTo("123456789"))
			.body("courses[0]", equalTo("java"))
			.body("courses[1]", equalTo("selenium"))
			.log().all();
		
	}
	
//	@Test(priority=2)
	void testJSONDelete()
	{
		when()
			.delete("http://localhost:3000/students/4d06")
			
		.then()
			.statusCode(404);
		
	}
	
	
//3 using POJO class (Plain old Java Object) Class
	
//	@Test(priority=1)
	void testPostUsing()
	{
		
		POJO_PostRequest data=new POJO_PostRequest();
		
		data.setName("Gowtham");
		data.setLocation("chennai");
		data.setPhone("123456789");
		String courseArr[]= {"java","selenium"};
		data.setCourses(courseArr);
		
		given()
			.contentType("application/json")
			.body(data)
			
		.when()
			.post("http://localhost:3000/students")
			
		.then()
			.statusCode(201)
			.body("name",equalTo("Gowtham"))
			.body("location",equalTo("chennai"))
			.body("phone",equalTo("123456789"))
			.body("courses[0]",equalTo("java"))
			.body("courses[1]",equalTo("selenium"))
			.log().all();
			
			
	}
	
	
	
// 4 USING EXTERNAL JSON FILE
	
	@Test
	void testUsingExternal_JSON_File() throws FileNotFoundException
	{
		
		File f=new File("\\body.json");
		FileReader fr=new FileReader(f);
		JSONTokener jt=new JSONTokener(fr);
		JSONObject data=new JSONObject(jt);
		
		
		given()
			.contentType("application/json")
			.body(data.toString())
		
		.when()
			.post("http://localhost:3000/students")
			
		.then()
		
		.statusCode(201)
		.body("name",equalTo("Gowtham"))
		.body("location",equalTo("chennai"))
		.body("phone",equalTo("123456789"))
		.body("courses[0]",equalTo("java"))
		.body("courses[1]",equalTo("selenium"))
		.log().all();
		
	}
	
	
	
	
	
}
