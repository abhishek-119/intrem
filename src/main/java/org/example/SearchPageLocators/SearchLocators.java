package org.example.SearchPageLocators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchLocators {

    WebDriver driver;
    WebDriverWait wait;

    public SearchLocators(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "twotabsearchtextbox")
    WebElement input;

    @FindBy(id="nav-search-submit-button")
    WebElement searchbutton;

    public void passInputValue(String value){
        wait.until(ExpectedConditions.visibilityOf(input));
        input.clear();
        input.sendKeys(value);
    }

    public void clickOnClickButton(){
        wait.until(ExpectedConditions.elementToBeClickable(searchbutton));
        searchbutton.click();
    }
}
