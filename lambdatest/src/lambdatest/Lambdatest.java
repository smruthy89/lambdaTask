package lambdatest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Lambdatest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.setProperty("webdriver.gecko.driver","C:\\Users\\nikhi\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
WebDriver driver= new FirefoxDriver();
driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=account/login");
driver.findElement(By.name("email")).sendKeys("gigi@90.gmail.com");
driver.findElement(By.name("password")).sendKeys("1234");
driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/div/form/input")).click();


	}

}
