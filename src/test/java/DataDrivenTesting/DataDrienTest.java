package DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrienTest {
	
 WebDriver driver; 
	
 
 	@BeforeMethod
	public void setUp() {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\admin\\eclipse-workspace\\RestAssured_Project\\src\\test\\resources\\Drivers\\chromedriver.exe");
		
		driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.manage().window().maximize();
		
	}
	
	@Test(dataProvider = "LoginData")
	public  void LoginTest(String user, String pwd, String exp) {
		
		driver.get("https://admin-demo.nopcommerce.com/login");
		
		WebElement txt_Email=driver.findElement(By.xpath("//input[@name='Email']"));
		txt_Email.clear();
		txt_Email.sendKeys(user);
		
		WebElement	pass_txt =driver.findElement(By.xpath("//input[@name='Password']"));
		pass_txt.clear();
		pass_txt.sendKeys(pwd);
		
		
		driver.findElement(By.xpath("//button[.='Log in']")).click();
		
		
		String	exp_title=driver.getTitle();
		
		String act_title="Dashboard";
		
		
		if (exp.equals("valid")) {
			if (exp_title.contains(act_title)) {
				
				Assert.assertTrue(true);
				driver.findElement(By.xpath("//a[.='Logout']")).click();
			}
			else {
				
				Assert.assertTrue(false);
			}
			
		}
		else if (exp.equals("Invalid")) {
			
			
			if (exp_title.equals(act_title)) {
				
				driver.findElement(By.xpath("//a[.='Logout']")).click();
				Assert.assertTrue(false);
			
			}
			else {
				
				Assert.assertTrue(true);
			}
			
		}
		
		
		
	}
	
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException{
		
		
		String path=".\\datafies\\loginData.xlsx";
		
		XLUtility xlutil=new XLUtility(path);
		int Total_rows =xlutil.getRowCount("sheet1");
		int Total_Cols=	xlutil.getCellCount("sheet1", 1);
		
		String	loginData[][]=new String [Total_rows][Total_Cols];
		
		for (int i = 1; i <= Total_rows; i++) {
			
			for (int j = 0; j < Total_Cols; j++) {
				
				loginData[i-1][j]=xlutil.getcellData("sheet1", i, j);
				
			}
			
		}
		return loginData;
		
		
		
		
		
		
	}
	
//	public Object [][] getData(){
		
		
	/*	String Logindata[][]= {
						
				{"admin@yourstore.com","admin", "valid"},
				{"admin@yourstore.com","adm", "Invalid"},
				{"admn@yourstore.com","adm", "Invalid"},
				{"adm@yourstore.com","adm", "Invalid"}
						
							
							 };
		
		return Logindata;
	
		
	} */

	
	@AfterMethod
	public void tearDown() {
		
		
			driver.quit();
			
	
		
		
	}


}
