package OrangeHRMLive;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddEmployee 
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
	    //click on PMI
	    @Test(priority=2)
	    public void pim()
	    {
	    	driver.findElement(By.xpath("//a[contains(@class,'oxd-main-menu-item')]/span[text()='PIM']")).click();
	    }
	    
	    //click on Add Employee
	    @Test(priority=3)
	    public void addEmp()
	    {
	    	driver.findElement(By.xpath("//a[text()='Add Employee']")).click();
	    }
	    //fill the Employee Details
	    @Test(priority=4)
	    public void empDetails()
	    {
	    	driver.findElement(By.name("firstName")).sendKeys("Ravi");
	    	driver.findElement(By.name("middleName")).sendKeys("Kumar");
	    	driver.findElement(By.name("lastName")).sendKeys("Keshri");
	    	driver.findElement(By.xpath("//button[@type='submit']")).click();
	    	
	    	
	    }
	    }

