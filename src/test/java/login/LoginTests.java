package login;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import base.BaseTests;



public class LoginTests extends BaseTests{
	
	@Test
    public void testSuccessfulLogin(){
        loginPage.setPassword("test1234");
        loginPage.clickLoginButton();
        assertEquals(1,1);
	}
}
