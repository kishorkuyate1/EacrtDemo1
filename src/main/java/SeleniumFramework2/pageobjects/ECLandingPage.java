package SeleniumFramework2.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class ECLandingPage extends AbstractComponents {

    WebDriver driver;

    public ECLandingPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "a[href='/login']")
    WebElement signupLink;

    @FindBy(css = "input[data-qa='signup-name']")
    WebElement signupName;

    @FindBy(css = "input[data-qa='signup-email']")
    WebElement signupEmail;

    @FindBy(css = "button[data-qa='signup-button']")
    WebElement signupButton;
    
    @FindBy(css="input[data-qa='login-email']")
    WebElement Uemail;
    
    @FindBy(css="input[data-qa='login-password']")
    WebElement Upwd;

    @FindBy(css="button[data-qa='login-button']")
    WebElement loginbtn;

    @FindBy(xpath="//li/a/b")
    WebElement loginUN;
    
    @FindBy(xpath="//p[text()='Your email or password is incorrect!']")
    WebElement msgInvalid;
    
    @FindBy(xpath="//p[text()='Email Address already exist!']")
   	static
       WebElement exMsg;
    
public String invalidmsgRegi() {
	waitForElementVisible(exMsg);
    	String exMsgtext= exMsg.getText();
    	return exMsgtext;
    }
    
    public void signUp(String name, String email) {
        signupLink.click();
        waitForElementVisible(signupName);
        signupName.sendKeys(name);
        signupEmail.sendKeys(email);
        signupButton.click();
    }

    public String signIn(String email, String Pwd) {
        signupLink.click();
        Uemail.sendKeys(email);
        Upwd.sendKeys(Pwd);
        loginbtn.click();
        String usermsg=loginUN.getText();
        return usermsg;
        
    }
    public String signInIn(String email, String Pwd) throws InterruptedException {
        signupLink.click();
        Uemail.sendKeys(email);
        Upwd.sendKeys(Pwd);
        loginbtn.click();
        waitForElementVisible(msgInvalid);
       String invalidmsg1= msgInvalid.getText();
		return invalidmsg1;
    }

    public void goTO() {
        driver.get("https://automationexercise.com/");
    }
    
}
