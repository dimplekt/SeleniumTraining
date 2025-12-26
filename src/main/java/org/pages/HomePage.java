package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	private WebDriver driver;
	
	@FindBy(className="title")
	private WebElement productTitle;
	
	@FindBy(id="react-burger-menu-btn")
	private WebElement menuButton;
	
	@FindBy(xpath="//a[text()='Logout']")
	private WebElement logoutLink;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String getTitleText() {
		return productTitle.getText();
	}
	
	public void logOut() throws InterruptedException {
		menuButton.click();
		Thread.sleep(5000);		
		logoutLink.click();
	}
}
