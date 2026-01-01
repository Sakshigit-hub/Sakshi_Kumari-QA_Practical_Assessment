package generics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
		public static WebDriver driver;
		@BeforeClass
		public void openBrowser() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incongnito");
		driver=new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://innosmarti.com/landing-page/");
			Reporter.log("openBrowser",true);
		}
		@BeforeMethod
		public void login() {
			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys("admin123@email.com");
			driver.findElement(By.id("Password")).sendKeys("12345678");
			driver.findElement(By.className("login-button")).click();
			Reporter.log("login",true);
		}
		@AfterMethod
		public void logout() {
			driver.findElement(By.className("ico-logout")).click();
			Reporter.log("logout",true);
		}
		@AfterClass
		public void closeBrowser() {
			Reporter.log("closeBrowser",true);
			driver.quit();
		}
	}

