package SeleniumFramework2.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumFramework2.AbstractComponents.AbstractComponents;

public class CheckOutPage extends AbstractComponents {

    WebDriver driver;

    public CheckOutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".form-control")
    WebElement textBox;

    @FindBy(css = "a[href='/payment']")
    WebElement placeOrder;

    // Hide Google ads / overlapping iframes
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

    public void checkOutPageD(String note) {
        skipGoogleAds();

        // Scroll to note textbox and enter text
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", textBox);
        textBox.sendKeys(note);

        skipGoogleAds(); // ads might reload again before clicking

        // Wait for placeOrder button
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(placeOrder));

        // Try normal click, fallback to JS click
        try {
            placeOrder.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrder);
        }
    }
}
