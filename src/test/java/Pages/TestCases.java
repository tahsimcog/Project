package Pages;

import Data.getDataFromExcel;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class TestCases {
    WebDriver driver;
    public static String path="C:\\Users\\2480164\\IdeaProjects\\Project\\Resource\\Drop_down.xlsx";
    public static String shet="Sheet1";
    SignIn sgn;
    @BeforeClass
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        driver.manage().window().maximize();
        sgn=new SignIn(driver);
    }

    @DataProvider(name="fileData")
    public String[][] getDataBy() throws IOException {
        return getDataFromExcel.getsElements(path,shet);
    }

    @Test(priority = 1)
    public void clickOnLogin(){
        sgn.clickBtn();
    }



    @Test(priority = 2, dataProvider = "fileData")
    public void setFormValues(String name,String email,String pass,String day,String month,String year,String gender,String country) throws IOException {
        LoginPage lpg=new LoginPage(driver);
        lpg.sendValue(name,email,pass,pass);
        lpg.selectDayMonthyear(day,month,year,country);
        lpg.enableClick();
        driver.navigate().refresh();
    }


    @AfterClass
    public void tearOut(){
        driver.close();
    }
}
