package SeleniumFramework2.pageobjects;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class ViewProductPage extends AbstractComponents {

	WebDriver driver;

	public ViewProductPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "div[class='overlay-content'] a[class='btn btn-default add-to-cart']")
	WebElement addToCa;

	@FindBy(css = ".product-information h2")
	WebElement pName;

	@FindBy(xpath = "//div[@class='product-information']/p[1]")
	WebElement pCate;

	@FindBy(xpath = "//div[@class='product-information']/span/span")
	WebElement pPrice;

	@FindBy(xpath = "//div[@class='product-information']/p[2]")
	WebElement availability;

	@FindBy(xpath = "//div[@class='product-information']/p[3]")
	WebElement condition;

	@FindBy(xpath = "//div[@class='product-information']/p[3]")
	WebElement brand;

	@FindBy(css = "button[type='button']")
	WebElement aToCart;

	@FindBy(xpath = "//p/a")
	WebElement viewCart;

	@FindBy(css = ".cart_description")
	WebElement pdescription;

	@FindBy(xpath = "//td")
	List<WebElement> pdetails;

	@FindBy(css = ".check_out")
	WebElement clickCheckOut;

	@FindBy(css="#name")
	WebElement Rname;
	
	@FindBy(css="#email")
	WebElement Remail;
	
	@FindBy(css="#review")
	WebElement Rreview;
	
	@FindBy(css="#button-review")
	WebElement RsubmitBtn;
	
	@FindBy(css="div[class='alert-success alert'] span")
	WebElement alertMsg;
	
	public String addReview(String signupName, String signupEmail,String Review) {
		Rname.sendKeys(signupName);
		Remail.sendKeys(signupEmail);
		Rreview.sendKeys(Review);
		RsubmitBtn.click();
		String alertM2=alertMsg.getText();
		return alertM2;
	}

	public List<String> addProdToCart() {
		waitForElementVisible(aToCart);
		aToCart.click();
		viewCart.click();
		List<String> details = new ArrayList<>();
		for (WebElement ele : pdetails) {
			details.add(ele.getText().trim());
		}
		clickCheckOut.click();
		return details;
	}

	public Map<String, String> prodDetails() {
		Map<String, String> details = new HashMap<>();
		details.put("Product Name", pName.getText());
		details.put("Category", pCate.getText());
		details.put("Price", pPrice.getText());
		details.put("Availability", availability.getText().replace("Availability:", "").trim());
		details.put("Condition", condition.getText().replace("Condition:", "").trim());
		details.put("Brand", brand.getText().replace("Brand:", "").trim());
		return details;
	}

}
