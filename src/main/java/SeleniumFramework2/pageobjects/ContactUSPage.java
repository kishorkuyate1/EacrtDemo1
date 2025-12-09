package SeleniumFramework2.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class ContactUSPage extends AbstractComponents {

	WebDriver driver;
	public ContactUSPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="a[href='/contact_us']")
	WebElement countactUSbtn;
	
	@FindBy(css="input[name='name']")
	WebElement NameText;
	
	@FindBy(css="input[name='email']")
	WebElement EmailText;

	@FindBy(css="input[name='subject']")
	WebElement SubjectText;

	@FindBy(css="#message")
	WebElement YourText;

	@FindBy(css="input[name='upload_file']")
	WebElement choeseFIle;
	
	@FindBy(css="input[name='submit']")
	WebElement SubmitBtn;
	
	public void formFill(String Name, String EmailID, String subject, String msgText, String filePath) {
		waitForElementVisible(countactUSbtn);
		countactUSbtn.click();
		NameText.sendKeys(Name);
		EmailText.sendKeys(EmailID);
		SubjectText.sendKeys(subject);
		YourText.sendKeys(msgText);
		if(filePath!=null && !filePath.isEmpty())
		{
			choeseFIle.sendKeys(filePath);	
		}
		
		SubmitBtn.click();
		
	}
}
