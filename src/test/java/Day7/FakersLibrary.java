package Day7;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class FakersLibrary {

	@Test
	void testGenraterDummyData()
	{
		
		Faker faker=new Faker();
		
		String Fullname=faker.name().fullName();
		String FirstName=faker.name().firstName();
		
		System.out.println(Fullname);
		System.out.println(FirstName);
		
	}
}
