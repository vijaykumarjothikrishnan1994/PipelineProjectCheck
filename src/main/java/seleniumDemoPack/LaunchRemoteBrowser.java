package seleniumDemoPack;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
//import org.testng.annotations.Test ;

import java.net.MalformedURLException;
import java.net.URL;

public class LaunchRemoteBrowser {


@Test
    public void GridRemoteStart() throws InterruptedException {
        URL remoteUrl = null;
        try {
           // remoteUrl = new URL("http://10.52.86.121:4444");
            remoteUrl = new URL("http://localhost:4444/wd/hub");


           // http://10.52.86.121:4444/status
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        ChromeOptions options = new ChromeOptions();
        // set additional options if needed, e.g.:
        options.addArguments("--disable-popup-blocking");
        options.setAcceptInsecureCerts(true);
        options.addArguments("--headless=new");
        options.addArguments("--disable-gpu");

        WebDriver driver = new RemoteWebDriver(remoteUrl, options);
        driver.manage().window().maximize();

        System.out.println("Remote WebDriver session started and the browser is launching...");
        driver.get("https://www.google.com");
        Thread.sleep(2000);
        driver.get("https://demo.automationtesting.in/Register.html");
        Assert.assertEquals(driver.getTitle(), "Register","Title does not match!");


        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(driver.getTitle());



        driver.quit();

        System.out.println("Test Completed Successfully");
    }


    public static void main(String[] args) throws Exception {

       /* LaunchRemoteBrowser obj = new LaunchRemoteBrowser();
        obj.GridRemoteStart();*/

    }
}
