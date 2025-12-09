package SeleniumFramework2.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "#susbscribe_email")
	WebElement subTextBox;

	@FindBy(css = "#subscribe")
	WebElement serchButton;

	@FindBy(css = ".alert-success.alert")
	WebElement alertmsg;
	
	
	public void subCheckOnCart(String signupEmail) {

		Actions a = new Actions(driver);
		a.scrollToElement(subTextBox).build().perform();
		subTextBox.sendKeys(signupEmail);
		serchButton.click();
		String alertmsgText = alertmsg.getText();

		System.out.println(alertmsgText + "alertmsg");
	}

}
