package SeleniumFramework2.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class NewACConfirmation extends AbstractComponents {

    WebDriver driver;

    public NewACConfirmation(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2/b")
    WebElement confirmationMsg;

    @FindBy(css = "p")
    WebElement statusMsg;

    @FindBy(css = ".btn.btn-primary")
    WebElement loginPageButton;
    

    public String confirmMsg() {
        waitForElementVisible(confirmationMsg);
        String confirmation = confirmationMsg.getText();
        String status = statusMsg.getText();
        System.out.println(confirmation);
        System.out.println(status);
        loginPageButton.click();
        return confirmation + " - " + status;
    }
  
    
}
