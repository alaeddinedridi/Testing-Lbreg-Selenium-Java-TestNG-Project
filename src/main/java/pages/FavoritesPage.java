package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class FavoritesPage extends BaseClass{

	private WebDriver driver;
	private By right_arrow = By.xpath("//div[contains(@class, 'navarrow right')]");
	private By favoritesTile = By.id("favorites");
	
	public FavoritesPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void nextSlide() {
		clickElement(right_arrow);
		driver.findElement(right_arrow).click();
	}
	
	public boolean isLoggedin() {
		try {
			 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
			 wait.until(ExpectedConditions.presenceOfElementLocated(favoritesTile));
			 return true;
		}catch(Exception e) {
			return false;
		}
			
	}
}
