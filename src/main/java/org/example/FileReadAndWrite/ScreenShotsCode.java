package org.example.FileReadAndWrite;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenShotsCode {
    static WebDriver driver;
    public ScreenShotsCode(WebDriver driver){
        ScreenShotsCode.driver =driver;
    }
    public static void takeScreenshots(String filename){
        try{
        TakesScreenshot ts=(TakesScreenshot)driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        File targetFile=new File("C:\\Users\\2478501\\IdeaProjects\\intrem\\TestedScreenShots\\"+filename);
        sourceFile.renameTo(targetFile);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
