package org.test;

import org.base.BaseClass;
import org.pages.HomePage;
import org.pages.LoginPage;

public class LoginTest extends BaseClass{

	public void runTest() {
		try {
			setUp();   //launch Browser
			
			//create object all pages
		
			LoginPage login=new LoginPage(driver);
			HomePage home=new HomePage(driver);
			
			login.enterUsername("standard_user");
			login.enterPassword("secret_sauce");
			login.clickLoginButton();
			
			String title = home.getTitleText();
			if(title.equals("Products")) {
				System.out.println("Login Successfully: "+title);
			}else {
				System.out.println("Login Failed: "+title);
			}
			
			Thread.sleep(5000);
			
			home.logOut();
			System.out.println("Logout SucessFully");
		}catch(Exception e) {
			e.printStackTrace();
		}		
	}
	
	public static void main(String[] args) {
		LoginTest test =new LoginTest();
		test.runTest();
		test.tearDown();
	}
	
}
