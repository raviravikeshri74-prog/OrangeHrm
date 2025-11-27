package OrangeHRMLive;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginLogout
{
	WebDriver driver;
	@BeforeClass
	public void launchBrowser()
	{
		System.setProperty("Webdriver.chrome.driver", "./software.chromedriver.exe");
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	    @Test(priority = 1)
	    public void loginOrange() throws InterruptedException
	    {
	    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    	//login
	    	Thread.sleep(2000);
	    	driver.findElement(By.name("username")).sendKeys("Admin");
	    	driver.findElement(By.name("password")).sendKeys("admin123");
	    	driver.findElement(By.xpath("//button[@type='submit']")).click();
	 
	    	}
	    @Test(priority = 2)
	    public void verify()
	    {
	    	//Verify Dashboard is displaying
	    	boolean dashboard = driver.findElement(By.xpath("//h6[contains(@class,'oxd-text oxd-text--')]")).isDisplayed();
	    	System.out.println("==Dashboard==");
	    }
	    @Test(priority = 3)
	    public void logout() throws InterruptedException 
	    {
	    	//Logout
	    	Thread.sleep(2000);
	    	driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
	    	driver.findElement(By.linkText("Logout")).click();
	    }
	    
	    @AfterClass
	    public void closeBrowser()
	    {
	    	driver.quit();
	    }
}
