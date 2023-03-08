package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseClass;

public class FavoritesPage extends BaseClass{

	private WebDriver driver;
	private By right_arrow = By.xpath("//div[contains(@class, 'navarrow right')]");
	
	public FavoritesPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void nextSlide() {
		clickElement(right_arrow);
		driver.findElement(right_arrow).click();
	}
}
