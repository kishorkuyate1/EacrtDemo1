package SeleniumFramework2.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class PaymentPage extends AbstractComponents {
	WebDriver driver;

	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "name_on_card")
	WebElement cName;
	@FindBy(name = "card_number")
	WebElement cNo;
	@FindBy(name = "cvc")
	WebElement cCVC;
	@FindBy(name = "expiry_month")
	WebElement cEM;
	@FindBy(css = "input[name='expiry_year']")
	WebElement cEY;
	@FindBy(css = ".submit-button")
	WebElement sybmitBtn;

	public void skipGoogleAds() {
		List<WebElement> ads = driver.findElements(By.cssSelector("iframe[id^='aswift']"));
		for (WebElement ad : ads) {
			((JavascriptExecutor) driver).executeScript("arguments[0].style.display='none';", ad);
		}

		List<WebElement> adDivs = driver.findElements(By.cssSelector("div[id^='aswift']"));
		for (WebElement adDiv : adDivs) {
			((JavascriptExecutor) driver).executeScript("arguments[0].style.display='none';", adDiv);
		}
	}

	public void submitTest(String NameOnCard, String CardNo, String CVC, String ExpMonth, String ExpYear) {
		cName.sendKeys(NameOnCard);
		cNo.sendKeys(CardNo);
		cCVC.sendKeys(CVC);
		cEM.sendKeys(ExpMonth);
		cEY.sendKeys(ExpYear);
//		Actions a = new Actions(driver);
//		a.moveToElement(sybmitBtn).build().perform();
//		sybmitBtn.click();

		skipGoogleAds();

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sybmitBtn);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", sybmitBtn);
	}
}
