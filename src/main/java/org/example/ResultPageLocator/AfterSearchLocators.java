package org.example.ResultPageLocator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AfterSearchLocators {

    WebDriver driver;
    WebDriverWait wait;

    public AfterSearchLocators(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[text()='Featured']")
    WebElement filterer;

    @FindBy(xpath="//h2/span[3]")
    WebElement searchText;

    @FindBy(xpath="//h2/span[1]")
    WebElement pagenumber;

    @FindBy(xpath = "//select[@id='s-result-sort-select']")
    static WebElement featureless;

    public boolean isDisplayedText(){
        wait.until(ExpectedConditions.visibilityOf(filterer));
        return filterer.isDisplayed();
    }

    public String findTextDisplayed(){
        wait.until(ExpectedConditions.visibilityOf(searchText));
        return searchText.getText().replace("\"","");
    }

    public void clickOnFeatures(){
        wait.until(ExpectedConditions.elementToBeClickable(filterer));
        filterer.click();
    }

    public String[] getPageNumberDetails(){
        wait.until(ExpectedConditions.visibilityOf(pagenumber));
        String str = pagenumber.getText();
        int index = str.indexOf(" ");
        return str.substring(0,index+1).replace("-"," ").split(" ");
    }

    public static String clickOnWantedOption(String option){
        Select s = new Select(featureless);
        List<WebElement> FilterList = s.getOptions();
        for(WebElement e: FilterList){
            if(option.equals(e.getText())){
                e.click();
                return "clicked";
            }
        }
        return "unable";
    }

    public static String checkStatusOfOption(String option){
        Select select = new Select(featureless);
        List<WebElement> listFeature = select.getOptions();
        for(WebElement e: listFeature ){
            if(option.equals(e.getText()) && e.isSelected()){
                return "Enable";
            }
        }
        return "Disable";
    }
}