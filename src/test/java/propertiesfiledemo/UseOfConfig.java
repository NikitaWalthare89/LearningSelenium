package propertiesfiledemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UseOfConfig {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		ReadConfigFile readfile = new ReadConfigFile();
		
		 //driver.get("https://dev-l3-journey.gpssapp.com/");
		
		driver.get(readfile.geturl());
		
		 driver.manage().window().maximize();
		 
		 //driver.findElement(By.id("inputEmail")).sendKeys("test_manager1@test.com");
		 driver.findElement(By.id("inputEmail")).sendKeys(readfile.getusername());
		 
	     //driver.findElement(By.id("inputPassword")).sendKeys("JIpS1Rpdjq");
		 driver.findElement(By.id("inputPassword")).sendKeys(readfile.getpassword());
		 
		 
	     driver.findElement(By.id("lock")).click();
		 
		 driver.quit();
		
	     

	}

}
