package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IdenoTest {

    protected WebDriver driver ;

    @Test
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://united.classsync.co.uk/.");

        String title = driver.getTitle();

        Assert.assertEquals(title, "classsync");
    }


}
