package com.spotify.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import com.spotify.pages.HomePage;
import com.spotify.pages.LoginPage;
import com.spotify.pages.OTPPage;
import com.spotify.pages.PasswordPage;
import com.spotify.pages.WelcomePage;

@Listeners(com.spotify.generic.ListenerImplementation.class)
public class BaseClass {
	public static WebDriver driver;
	public static WelcomePage welcome;
	public static LoginPage loginPage;
	public static OTPPage otpPage;
	public static PasswordPage password;
	public static HomePage homePage;
	public static FileUtility futlis;
	public static UtilityClass utlis;
	
	public void initializePageClasses(WebDriver driver) {
		welcome = new WelcomePage(driver);
		loginPage = new LoginPage(driver);
		otpPage = new OTPPage(driver);
		password = new PasswordPage(driver);
		homePage = new HomePage(driver);
	
	}
	@BeforeTest
	public void openBrowser() throws InterruptedException, IOException {
		ChromeOptions opts = new ChromeOptions();
		opts.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(opts);
		initializePageClasses(driver);
		futlis = new FileUtility();
		utlis = new UtilityClass(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String url = futlis.getPropertyData("url");
		driver.get(url);
		welcome.setLoginLink();
		String email = futlis.getPropertyData("email");
		driver.get(email);
		loginPage.setEmail(email);
		String pwd = futlis.getPropertyData("pwd");
		driver.get(pwd);
		password.setLogin(pwd);
		
		
	}
	@AfterTest
	public void tearDown() {
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Yazhan11']"))).click();
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Log out']"))).click();
		driver.quit();
	}
}