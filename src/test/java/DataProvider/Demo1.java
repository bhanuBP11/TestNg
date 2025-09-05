package DataProvider;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Demo1 
{
    WebDriver driver;
    @BeforeClass
    @Parameters({"Browser"})
    void setup(String br)
     {   
	
	switch(br)
	{
	case "chrome" : driver = new ChromeDriver(); break;
	case "Edge" : driver = new EdgeDriver();break;
	default: System.out.println("Invaild BRowser"); return;
	}
	
	
	
	
	
	
	driver.get("https://practicetestautomation.com/practice-test-login/");
	
    }
    
    @Test(dataProvider="dp")
    void login(String username, String Password)
    {
	
	WebElement userName =	driver.findElement(By.id("username"));
	WebElement passWord = driver.findElement(By.id("password"));
	WebElement submitButton = driver.findElement(By.id("submit"));

	userName.sendKeys(username);
	passWord.sendKeys(Password);
	submitButton.click();
	String pagetitle = "Logged In Successfully | Practice Test Automation";
	if(driver.getTitle().equals(pagetitle))
	{
	    WebElement logOut = driver.findElement(By.xpath("//a[text()='Log out']"));
		logOut.click();
		driver.quit();
	}
	else
	{
	    Assert.assertFalse(false);
	}
	
    }
    
    
    @DataProvider(name = "dp", indices = {2} )
    Object[][] credintials()
    {
	Object data[][] = {
		
		{"Bhanu", "Bhanu123"},
		{"Prasad", "123"},
		{"student","Password123"}
		
		
	};
	
	return data;
    }
}
