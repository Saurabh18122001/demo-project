package projectpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class css2page {
	@Test
	public  void Test2() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		driver.findElement(By.linkText("CSS")).click();
	
		String title = driver.getTitle();
		System.out.println(title);
		
		
		if(title.equals("CSS Tutorial")) {
		System.out.println("TC passed");	
		}else 
		{
			System.out.println("TC failed");
		}
		

		Thread.sleep(3000);
		driver.close();
	}


	
	
}
