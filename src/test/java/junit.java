import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class junit {
    WebDriver driver;
    @BeforeAll
    public void setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }
    @Test
    public void test(){
        driver.get("https://demoqa.com/");
        String actualtitle=driver.getTitle();
        String expectedtitle="demosite";
        Assertions.assertEquals(expectedtitle,actualtitle);
    }
    @Test
    public void form(){
        driver.get("https://demoqa.com/text-box");
        driver.findElement(By.id("userName")).sendKeys("test");
        driver.findElement(By.cssSelector("[type=email]")).sendKeys("test@gmail.com");
        List<WebElement> element= driver.findElements(By.className("form-control"));
        element.get(2).sendKeys("Uttara,Dhaka-1230");
        element.get(3).sendKeys("Chandpur");
        JavascriptExecutor javascriptExecutor=(JavascriptExecutor) driver;
        javascriptExecutor.executeScript("window.scroll(0,500)");
        driver.findElements(By.tagName("button")).get(1).click();
        List<WebElement>tag=driver.findElements(By.tagName("p"));
        String name=tag.get(0).getText();
        String email=tag.get(1).getText();
        String current=tag.get(2).getText();
        String permanent=tag.get(3).getText();
        Assertions.assertTrue(name.contains("test"));
        Assertions.assertTrue(email.contains("test@gmail.com"));

    }
    @Test
    public void button(){
       driver.get("https://demoqa.com/buttons");
       Actions action=new Actions(driver);
       List<WebElement> button=driver.findElements(By.cssSelector("[type=button]"));
       action.doubleClick(button.get(1)).perform();
       action.contextClick(button.get(2)).perform();
       action.click(button.get(3)).perform();
    }
    @Test
    public void handlealert() throws InterruptedException {
        driver.get("https://demoqa.com/alerts");
        List <WebElement>alertbutton=driver.findElements(By.cssSelector("[type=button]"));
        alertbutton.get(1).click();
        Thread.sleep(3000);
        driver.switchTo().alert().accept();
        alertbutton.get(2).click();
        Thread.sleep(6000);
        driver.switchTo().alert().accept();
        alertbutton.get(3).click();
        Thread.sleep(4000);
        driver.switchTo().alert().dismiss();

    }
    @Test
    public void datepicker(){
        driver.get("https://demoqa.com/date-picker");
        WebElement date=driver.findElement(By.id("datePickerMonthYearInput"));
        date.click();
        date.sendKeys(Keys.CONTROL+"a");
        date.sendKeys(Keys.BACK_SPACE);
        date.sendKeys("07/04/2026");
        date.sendKeys(Keys.ENTER);
    }
    @Test
    public void selectmenu(){
        driver.get("https://demoqa.com/select-menu");
        Select dropdown=new Select(driver.findElement(By.id("oldSelectMenu")));
        dropdown.selectByVisibleText("Blue");

        List<WebElement>option=driver.findElements(By.className("css-hlgwow"));
        option.get(1).click();
        Actions action=new Actions(driver);
        for(int i=0;i<3;i++){
            action.sendKeys(Keys.ARROW_DOWN).perform();
        }

        action.sendKeys(Keys.ENTER).perform();

    }
    @Test
    public void mousehover(){
        driver.get("https://www.aiub.edu/");
        Actions actions=new Actions(driver);
        actions.moveToElement(driver.findElement(By.xpath("//a[contains(text(),\"About\"]"))).perform();

    }
    @Test
    public void iframe(){
        driver.get("https://demoqa.com/frames");
        driver.switchTo().frame("frame1");
        String text=driver.findElement(By.id("sampleHeading")).getText();
        Assertions.assertTrue(text.contains("This is a sample page"));
        driver.switchTo().defaultContent();
    }
    @Test
    public void upload(){
        driver.get("https://demoqa.com/upload-download");
        driver.findElement(By.id("uploadFile")).sendKeys(System.getProperty("user.dir")+"/src/test/resources/mosque.jpeg");
    }
    @AfterAll
    public void teardown(){
        driver.quit();
    }
}
