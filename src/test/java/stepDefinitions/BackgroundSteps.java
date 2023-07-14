package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.FavoritesPage;
import pages.LoginPage;

public class BackgroundSteps {
	
	WebDriver driver=null;
	LoginPage loginPage=null;
	FavoritesPage favoritesPage=null;
	
	@Given("browser is open")
	public void browser_is_open() {
		System.out.println("inside step : browser is open");
	    WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		System.out.println("inside step : user is on the login page");
		driver.navigate().to("http://192.168.1.1/");
	}
	
	@When("user enters password")
	public void user_enters_password() {
		loginPage = new LoginPage(driver);
        loginPage.setPassword("test12345");
	}
	
	@When("clicks on login")
	public void clicks_on_login() {
		favoritesPage = loginPage.clickLoginButton();
	}
	
	@Then("user is navigated to the favorites page")
	public void user_is_navigated_to_the_favorites_page() {
	    System.out.println("in fav page");
	}
}
