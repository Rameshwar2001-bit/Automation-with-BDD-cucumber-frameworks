package Stepdefination;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DatatableSteps {

WebDriver driver;	
	
	@Given("Users on loginpage")
	public void users_on_loginpage() {
	   System.setProperty("webdriver.chrome.driver","C:\\Users\\grame\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	   driver = new ChromeDriver();
	   driver.get("https://thinking-tester-contact-list.herokuapp.com/");
	   
	
	}

	@When("user enter username and passward")
	public void user_enter_username_and_passward(DataTable dataTable) throws InterruptedException {
	  
		List<List<String>> data = dataTable.cells();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(data.get(0).get(0));
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(data.get(0).get(1));
		Thread.sleep(3000);
	}

	@Then("User click on submit button")
	public void User_click_on_submit_button() throws InterruptedException {
		driver.findElement(By.id("submit")).click();
		Thread.sleep(3000);
		
	}
		@Then("User verifies the title")
		public void User_verifies_the_title() {
System.out.println("Title of the page");
		}
@Then("User click on the add new contact button")
public void user_click_on_the_add_new_contact_button() throws InterruptedException {
   driver.findElement(By.id("add-contact")).click();
   Thread.sleep(3000);
   
}

@Then("User enters personal information")
public void user_enters_personal_information(DataTable dataTable) throws InterruptedException {
	
  List<List<String>> data1 = dataTable.cells();
  
  driver.findElement(By.id("firstName")).sendKeys(data1.get(0).get(1));
  Thread.sleep(3000);
  driver.findElement(By.id("lastName")).sendKeys(data1.get(1).get(1));
  Thread.sleep(3000);
  driver.findElement(By.id("birthdate")).sendKeys(data1.get(2).get(1));
  Thread.sleep(3000);
  driver.findElement(By.id("email")).sendKeys(data1.get(3).get(1));
  Thread.sleep(3000);
  driver.findElement(By.id("phone")).sendKeys(data1.get(4).get(1));
  Thread.sleep(3000);
  
}
//driver.close();
}
