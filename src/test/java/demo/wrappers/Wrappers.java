package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
        WebDriver driver;

    public Wrappers(WebDriver driver){
        this.driver = driver;

    }

    public void navigation(String url) {
        driver.get(url);
        
    }
    public void sidebar(By locator){
    driver.findElement(locator).click();

    }
    public void abtButton(By locator){
    driver.findElement(locator).click();
    }
    public void textforabout(By locator){
        driver.findElement(locator).getText();
        
    }
    public void clickmovies(By locator){
        driver.findElement(locator).click();
    }
    public void clickmusic(By locator){
        driver.findElement(locator).click();
    }
    public void clicknews(By locator){
        driver.findElement(locator).click();
    }
     public void searchVideo(String searchItem) {

        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search_query")));

        searchBox.clear();
        searchBox.sendKeys(searchItem);
        searchBox.sendKeys(Keys.ENTER);
    }
}
