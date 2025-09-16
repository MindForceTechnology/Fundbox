package login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginWebsite {

	public static void main(String[] args)throws InterruptedException{
		// TODO Auto-generated method stub
		System.out.println("Welcome to MFT Test");
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://app.myfundbox.com/login.jsf");

		Thread.sleep(3000);
		
		driver.findElement(By.id("usernameC")).sendKeys("demo@myfundbox.de");
		driver.findElement(By.id("passwordC")).sendKeys("mfb@2025");
		driver.findElement(By.id("loginBtnTemp")).click();
		
		Thread.sleep(3000);
		
		driver.navigate().to("https://app.myfundbox.com/ProductSetup.jsf?perfparam=true&status=all");
		
		driver.findElement(By.id("causeId")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.id("textbox")).sendKeys("MFT_Plan2_m1");
		
		driver.findElement(By.id("description")).sendKeys("MFT_Plan2_description");
		// 1. Click the Billing dropdown
		Thread.sleep(1000);
		
		 // Fill Price
//        driver.findElement(By.xpath("//input[@class=\"form-control pricelist\"]")).sendKeys("99");
        
		//select all and del and put no
		WebElement priceInput = driver.findElement(By.xpath("//input[@class='form-control pricelist']"));
		priceInput.sendKeys(Keys.CONTROL + "a"); // Select all text
		priceInput.sendKeys(Keys.BACK_SPACE);    // Delete
		priceInput.sendKeys("99");     
        
        
		
//		//normal clear 
//		WebElement priceInput1 = driver.findElement(By.xpath("//input[@class='form-control pricelist']"));
//		priceInput.clear();
//		priceInput.sendKeys("99");
		
        
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement billingDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//label[text()=\"Billing \"]/following::span[1]")
		));
		billingDropdown.click();

		
		WebDriverWait waitt = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement option = waitt.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//li[contains(text(),'One-Off')]")));

		// 3. Click on "One-Off"
		option.click();

//		driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
//		driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
		
		
		Actions actions = new Actions(driver);
//		actions.sendKeys(Keys.ARROW_DOWN).perform();   // one step down
		actions.sendKeys(Keys.PAGE_DOWN).perform();   // full page down
	
	driver.findElement(By.id("donationId")).click();
	
	   System.out.println("Plan added form filled successfully (up to Billing) Pls wait");
	}

}
