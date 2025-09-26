package organization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class create_organization_test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		open browser
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

//		Login
		
		driver.get("http://localhost:8888/");
		WebElement username=driver.findElement(By.name("user_name"));
		username.sendKeys("admin");
		WebElement password=driver.findElement(By.name("user_password"));
		password.sendKeys("manager");
		
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(3000);
//        create Organization
		
		driver.findElement(By.linkText("Organizations")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("img[alt='Create Organization...']")).click();
		
//		Filling data to the form given below
		
		WebElement orgField=driver.findElement(By.name("accountname"));
//		String orgName="automationwithPiyush01";
		String orgName="a12superstar";
		orgField.sendKeys(orgName);
		Thread.sleep(3000);
		
		WebElement website=driver.findElement(By.name("website"));
		String ws="https://sourceforge.net/projects/vtigercrm/";
		website.sendKeys(ws);

		WebElement phone = driver.findElement(By.id("phone"));
		String phoneno = "1234567890";
		phone.sendKeys(phoneno);
		
        WebElement otherphone=driver.findElement(By.id("otherphone"));
		String otherphon="12345678";
		otherphone.sendKeys(otherphon);
		
		WebElement Employees=driver.findElement(By.id("employees"));
		String emp ="55";
		Employees.sendKeys(emp);
		
		WebElement email =driver.findElement(By.name("email1"));
		String em = "abc@gmail.com";
		email.sendKeys(em);
		
		WebElement email2 =driver.findElement(By.name("email2"));
		String em2="cdf@gmail.com";
		email2.sendKeys(em2);
		
		WebElement ownership=driver.findElement(By.id("ownership"));
		String OS="piyush";
		ownership.sendKeys(OS);
	
		WebElement industry=driver.findElement(By.name("industry"));
		Select industrys=new Select(industry);
		industrys.selectByValue("Engineering");
		
		WebElement rating=driver.findElement(By.name("rating"));
		Select ratings = new Select(rating);
		ratings.selectByValue("Active");
	
		WebElement type=driver.findElement(By.name("accounttype"));
		Select actype=new Select(type);
		actype.selectByValue("Integrator");
		 
		WebElement revenue=driver.findElement(By.name("annual_revenue"));
		String annualrevenue="50000000";
		revenue.sendKeys(annualrevenue);
		
		WebElement assign =driver.findElement(By.name("assigntype"));
		assign.click();
		
        Thread.sleep(2000);
        
        driver.findElement(By.cssSelector("input[ title=\'Save [Alt+S]\']"));
		Thread.sleep(2000);

//		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
//		
////		Verification
//		String actOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
//		
//		if (actOrgName.equals(orgName)) {
//			System.out.println("Created Organization successfully!!!!");
//		}else {
//			System.out.println("Failed....");
//		}
//		
//		WebElement profilePic = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
//		
//		Actions  act = new Actions(driver);
//		act.moveToElement(profilePic).build().perform();
//		
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Sign Out")).click();
//		
//		Thread.sleep(3000);
//		driver.quit();

		
//		driver.quit();		
        
        

	}

}
