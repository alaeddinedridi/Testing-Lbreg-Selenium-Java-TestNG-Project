package login;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.FavoritesPage;



public class LoginTests extends BaseTests{
	
	@Test
	public void testSuccessfulLogin() {
		loginPage.setPassword("test1234");
		FavoritesPage favoritesPage = loginPage.clickLoginButton();
		assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
	}
}
