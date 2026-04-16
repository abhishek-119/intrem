package org.example;
import com.selenium.utils.ConfigReader;
import org.example.FileReadAndWrite.ExcelUtils;
import org.example.FileReadAndWrite.ScreenShotsCode;
import org.example.FileReadAndWrite.SetCellDataFunctions;
import org.example.ResultPageLocator.AfterSearchLocators;
import org.example.SearchPageLocators.SearchLocators;
import org.example.dataProvider.SearchProviderData;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class SearchTest {
    WebDriver driver;
    SearchLocators locatorObject;
    AfterSearchLocators afterSearchLocator;
    ScreenShotsCode sscode;
    public static String path;
    public int i=1,j=3;
    public String Lsheet="Search Functonality";
    public String Fsheet="Filter Funconality";
    public String Vsheet="Validate Range";
    public static String questionWantedString="mobile smartphones under 30000";


    @BeforeClass
    public void startOfExecution(){
        path = "C:\\Users\\2478501\\IdeaProjects\\intrem\\Resource\\AmazonTestCases.xlsx";
        //Setup Selenium WebDriver
        Properties prop = ConfigReader.loadConfig();
        String url = prop.getProperty("url");
        String browser = prop.getProperty("browser");
        ChromeOptions opt1=new ChromeOptions();
        opt1.addArguments("--headless=new");
        EdgeOptions opt2=new EdgeOptions();
        opt2.addArguments("--headless=new");
        if (browser.equals("Chrome")) {
            driver = new ChromeDriver(opt1);
        } else if (browser.equals("Edge")) {
            driver = new EdgeDriver(opt2);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
        driver.manage().window().maximize();
        locatorObject= new SearchLocators(driver);
        afterSearchLocator=new AfterSearchLocators(driver);
        sscode =new ScreenShotsCode(driver);
    }


    @DataProvider(name="FilterList")
    public String[] getFilterlst(){
        return SearchProviderData.getFilterList(path,Fsheet);

    }

    @DataProvider(name = "SearchData")
    public Object[][] getsearchdata() {
        return SearchProviderData.getSearchData(path, Lsheet);
    }

    @Test(priority = 1, dataProvider = "SearchData")
    public void setVariables(String id, String input, String testScenerio,String expected) throws IOException {
            SoftAssert softassert=new SoftAssert();
            locatorObject.passInputValue(input);
            locatorObject.clickOnClickButton();
            AfterSearchLocators afterObject=new AfterSearchLocators(driver);
            String result=afterObject.findTextDisplayed();
            if(result.equals(expected)){
                SetCellDataFunctions.setPassResult(path,Lsheet,i,4,result);
                i++;
            }else{
                ScreenShotsCode.takeScreenshots("failresult"+i+".png");
                SetCellDataFunctions.setFailResult(path,Lsheet,i,4,result);
                i++;
            }
            softassert.assertEquals(result,expected);
            String[] pageString=afterObject.getPageNumberDetails();

        boolean numres;
        if(pageString.length==2){
                numres=SetCellDataFunctions.setResultNum(path,Vsheet,i-1,0, pageString[0],pageString[1]);
            }else{
                numres=SetCellDataFunctions.setResultNum(path,Vsheet,i-1,0, pageString[0],"");
            }

            if(numres){
                SetCellDataFunctions.setNumPagePass(path,Vsheet,i-1,2,"Pass");
            }else{
                SetCellDataFunctions.setNumPagePass(path,Vsheet,i-1,2,"Fail");
            }
        softassert.assertTrue(numres);
        softassert.assertAll();



    }

    @Test(priority = 2)
    public void checkForFeatureDisplay() throws IOException {
        locatorObject.passInputValue(questionWantedString);
        locatorObject.clickOnClickButton();
        boolean isdisplay=afterSearchLocator.isDisplayedText();
        if(isdisplay){
            SetCellDataFunctions.setPassResult(path,Fsheet,1,4,"Displayed");

        }else{
            SetCellDataFunctions.setFailResult(path,Fsheet,i,4,"Not Displayed");
        }
        Assert.assertTrue(isdisplay);
    }



    @Test(priority = 3)
    public void checkTheStatusOfClicked() throws IOException {
        afterSearchLocator.clickOnFeatures();
        String wantedFilter =ExcelUtils.getCellData(path,Fsheet,2,1);
        String actual=AfterSearchLocators.clickOnWantedOption(wantedFilter);
        System.out.println(actual);
        String expected=ExcelUtils.getCellData(path,Fsheet,2,3);
        if(actual.equals(expected)){
            ScreenShotsCode.takeScreenshots("filterclick.png");
            SetCellDataFunctions.setPassResult(path,Fsheet,2,4,actual);
        }else{
            ScreenShotsCode.takeScreenshots("failtoClick.png");
            SetCellDataFunctions.setFailResult(path,Fsheet,2,4,actual);
        }
        Assert.assertEquals(expected,actual);
    }

    @Test(priority = 4, dependsOnMethods = "checkTheStatusOfClicked",dataProvider = "FilterList")
    public void checkSelectedOption(String option) throws IOException {
        String result= AfterSearchLocators.checkStatusOfOption(option);
        String expected=ExcelUtils.getCellData(path,Fsheet,j,3);
        if(result.equals(expected)){
            ScreenShotsCode.takeScreenshots("filterClicked"+j+".png");
            SetCellDataFunctions.setPassResult(path,Fsheet,j,4,result);
        }else{
            ScreenShotsCode.takeScreenshots("filterNotClicked"+j+".png");
            SetCellDataFunctions.setFailResult(path,Fsheet,j,4,result);
        }
        j++;
        Assert.assertEquals(result,expected);
    }


    @AfterClass
    public void endOfExecution(){
        driver.close();
    }
}
