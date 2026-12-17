package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SongsToPlaylist {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opts = new ChromeOptions();
		opts.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(opts);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://open.spotify.com/");
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		driver.findElement(By.id("username")).sendKeys("yazhan11@email.com");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//a[text()='Log in with a password']")).click();
		driver.findElement(By.id("password")).sendKeys("Yazhan11@123");
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		driver.findElement(By.xpath("//input[@placeholder='What do you want to play?']")).sendKeys("Pesamale",Keys.ENTER);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text()='Pesamale'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='More options for Pesamale']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Add to playlist']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='New playlist']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@aria-describedby,'onClickHintspotify:playlist')]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='More options for Pesamale']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Delete']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Delete']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Yazhan11']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Log out']"))).click();
		driver.quit();
	}
}