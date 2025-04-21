package Day_6;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerilizationDeserilization {

	
	//@Test
	void Serilization() throws JsonProcessingException
	{
		
	
		//Creating Java Object using POJO Class
		Students stupojo =new Students();
		
		stupojo.setName("Gowtham");
		stupojo.setLocation("chennai");
		stupojo.setPhone("123456789");
		String courseArr[]= {"java","selenium"};
		stupojo.setCourses(courseArr);
		
		//Converting POJO ---->JSON Object(SERILIZATION)
		
		ObjectMapper objmap=new ObjectMapper();
		
		String jsonObj =objmap.writerWithDefaultPrettyPrinter().writeValueAsString(stupojo);
		
		System.out.println(jsonObj);
		
	}
	
	@Test
	void DeSerilization() throws JsonMappingException, JsonProcessingException
	{
		
		String	jsondata= "{\r\n"
				+ "  \"name\" : \"Gowtham\",\r\n"
				+ "  \"location\" : \"chennai\",\r\n"
				+ "  \"phone\" : \"123456789\",\r\n"
				+ "  \"courses\" : [ \"java\", \"selenium\" ]\r\n"
				+ "}";
		
		//ObjectMapper is used to Converting JSON ----> POJO OBJECT
		
		ObjectMapper objmap=new ObjectMapper();
		
		//Convert JSON TO POJO OBJECT
		Students stupojo=	objmap.readValue(jsondata, Students.class);
	
		System.out.println(stupojo.getName());
		System.out.println(stupojo.getLocation());
		System.out.println(stupojo.getPhone());	
		System.out.println(stupojo.getCourses());
	}
	
	
}

