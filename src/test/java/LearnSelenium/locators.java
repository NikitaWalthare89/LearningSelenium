package LearnSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {

	public static void main(String[] args) {
		
		 
	        WebDriver driver = new ChromeDriver();

	        // Open a URL
	        driver.get("https://dev-l3-journey.gpssapp.com/");
	        
	        driver.manage().window().maximize();
	        
	        driver.findElement(By.id("inputEmail")).sendKeys("test_manager1@test.com");
	        driver.findElement(By.id("inputPassword")).sendKeys("JIpS1Rpdjq");
	        driver.findElement(By.id("lock")).click();
	        

	        // Print title
	        System.out.println("Page Title: " + driver.getTitle());

	        // Close the browser
	        driver.quit();

	}

}
