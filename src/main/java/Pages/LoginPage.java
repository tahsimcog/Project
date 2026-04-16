package Pages;
import Data.getDataFromExcel;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;


public class LoginPage {
    WebDriver driver;
    public static String path="C:\\Users\\2480164\\IdeaProjects\\Project\\Resource\\Drop_down.xlsx";
    public static String shet="Sheet1";
    public static int row=1;
   public  WebDriverWait wait;


    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));

    }

    @FindBy(css = "input[placeholder='Enter your full name']") WebElement fullNameInput;


    @FindBy(css = "input[placeholder='Enter Rediffmail ID']") WebElement rediffmailIdInput;

    @FindBy(xpath= "//input[@value='Check availability']")WebElement chkavlbtn;
    //@FindBy(xpath = "//input[@id='radio_login']") WebElement suggestedMailbtn;
    @FindBy(name = "radio_login") List<WebElement> suggestedMail;

    @FindBy(css="input[type='password']")WebElement typePass;

    @FindBy(xpath = "//input[@placeholder='Retype password']")WebElement reTypePass;

    @FindBy(xpath = "//input[@type='checkbox']")WebElement noAltEmail;
    @FindBy(xpath = "//input[@value='m']")WebElement selectGender;

    @FindBy(css ="select.day")WebElement selectDay;
    @FindBy(css ="select.month")WebElement selectMonth;
    @FindBy(css ="select.year")WebElement selectyear;


     @FindBy(id = "country")WebElement selectCountry;

    public void sendValue(String name, String email, String passwrd, String password){
        fullNameInput.clear();
        fullNameInput.sendKeys(name);
        rediffmailIdInput.sendKeys(email);
        //suggestedMailbtn.click();
        chkavlbtn.click();

         suggestedMail.get(0).click();

        typePass.clear();
        typePass.sendKeys(passwrd);
        reTypePass.clear();
        reTypePass.sendKeys(password);
       // rediffmailIdInput.clear();
    }
    public  void enableClick(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", chkavlbtn);


        selectGender.click();

        noAltEmail.click();


    }




    public void selectDayMonthyear(String date,String month,String year,String country) throws IOException {

        Select sel1=new Select(selectDay);
        List<WebElement> datelist=sel1.getOptions();
        for(WebElement e:datelist){
            if(e.getText().equals(date)){
                e.click();
                break;
            }
        }
        Select sel2=new Select(selectMonth);
        List<WebElement> mnthlist=sel2.getOptions();
        for(WebElement e:mnthlist){
            if(e.getText().equals(month)){
                e.click();
                break;
            }
        }

        Select sel3=new Select(selectyear);
        List<WebElement> yearlist=sel3.getOptions();
        for(WebElement e:yearlist){
            if(e.getText().equals(year)){
                e.click();
                break;
            }
        }
        Select sel4= new Select(selectCountry);


        String expected=getDataFromExcel.getCellData(path,shet,row,8);
        List<WebElement> cntry=sel4.getOptions();
        System.out.println("The Total Country count is "+cntry.size());
        for(WebElement e: cntry){
            String countryName=e.getText();
            if(countryName.equals(country)){
                e.click();
                System.out.println("The selected country is "+countryName);
                getDataFromExcel.setCellDatas(path, shet, row, 9,e.getText());

                if(expected.equals(countryName)){
                    getDataFromExcel.setCellDatas(path,shet,row,10,"Pass");
                    getDataFromExcel.fillGreenColor(path,shet,row,10);



                }
                else{
                    getDataFromExcel.setCellDatas(path,shet,row,10,"Fail");
                    getDataFromExcel.fillRedColor(path,shet,row,10);
                }
            }
        }



        for(WebElement e:cntry){

            System.out.println(e.getText());
        }
        row++;



    }




}







