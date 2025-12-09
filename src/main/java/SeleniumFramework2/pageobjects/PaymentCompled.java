package SeleniumFramework2.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class PaymentCompled extends AbstractComponents {

	WebDriver driver;

	public PaymentCompled(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(tagName = "p")
	WebElement confirmMsg;
	@FindBy(css = ".check_out")
	WebElement downInvo;
	@FindBy(css = ".btn-primary")
	WebElement contBtn;

	public String orderPlaced() {
		String msgd = confirmMsg.getText();
		downInvo.click();
		contBtn.click();
		return msgd;
	}

}
