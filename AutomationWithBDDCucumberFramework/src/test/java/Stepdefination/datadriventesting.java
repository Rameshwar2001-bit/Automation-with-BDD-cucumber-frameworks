package Stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class datadriventesting {
	WebDriver driver;
	
	@Given("user click on LoginPage")
	public void user_click_on_login_page() throws InterruptedException {
		 System.setProperty("webdriver.chrome.driver","C:\\Users\\grame\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		   driver = new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.get("https://thinking-tester-contact-list.herokuapp.com/"); 
		   Thread.sleep(3000);
	}

	@When("user enter providing {string} and {string}")
	public void user_enter_providing_and(String username, String passward) throws InterruptedException {
		  driver.findElement(By.xpath("//input[@id='email']")).sendKeys(username);
		  driver.findElement(By.xpath("//input[@id='password']")).sendKeys(passward);
		  Thread.sleep(3000);
	
	}

	@Then("User clickink on SubmitButton")
	public void user_clickink_on_submit_button() throws InterruptedException {
	 driver.findElement(By.id("submit")).click();
	 Thread.sleep(3000);
	}

	@Then("Verifying the title of the page")
	public void verifying_the_title_of_the_page() {
		String title = driver.getTitle();
		System.out.println("Title of the page = "+title);
		if(title.equals("My Contacts")) {
			System.out.println("test case pass");

	}
		else {
			System.out.println("Test case failed");
			
		}
		driver.close();
		
	}
}
