package test;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.*;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;



public class LoginTest {
  public  WebDriver driver;
  public  Map<String, Object> vars;
  JavascriptExecutor js;
  @Before
  public void setUp() {
      System.setProperty("webdriver.gecko.driver", "C:\\Users\\valen\\OneDrive\\Escritorio\\Valentín\\UNLa\\Prueba de Software\\driver\\geckodriver.exe");
      driver = new FirefoxDriver();
      js = (JavascriptExecutor) driver;
      vars = new HashMap<String, Object>();
  }
  //@After
  //public void tearDown() {
   // driver.quit();
 // }
  //@Test
  public void loginTest() {
	    System.setProperty("webdriver.gecko.driver", "C:\\Users\\valen\\OneDrive\\Escritorio\\Valentín\\UNLa\\Prueba de Software\\driver\\geckodriver.exe");
	    driver = new FirefoxDriver();
	    driver.manage().window().setSize(new Dimension(1474, 693));
	    driver.get("https://www.saucedemo.com/");

	    // Esperar a que el botón de login esté presente
	    new WebDriverWait(driver, Duration.ofSeconds(10))
	        .until(ExpectedConditions.presenceOfElementLocated(By.id("login-button")));

	    driver.findElement(By.id("user-name")).sendKeys("standard_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    driver.findElement(By.id("login-button")).click();

	    // Esperar a que se redirija a la página de inventario
	    new WebDriverWait(driver, Duration.ofSeconds(10))
	        .until(ExpectedConditions.urlContains("inventory.html"));
	}

}
