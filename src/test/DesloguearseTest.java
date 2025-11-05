package test;

import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class DesloguearseTest {
  private WebDriver driver;

  @Before
  public void setUp() {
    // sesion iniciada desde LoginTest
    LoginTest login = new LoginTest();
    login.loginTest();
    driver = login.driver;
  }

  @Test
  public void desloguearse() {
    // Esperar a que el botón del menú esté presente
    new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.presenceOfElementLocated(By.id("react-burger-menu-btn")));

    driver.manage().window().setSize(new Dimension(1474, 640));
    driver.findElement(By.id("react-burger-menu-btn")).click();

  
    new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("*[data-test=\"logout-sidebar-link\"]")));

    driver.findElement(By.cssSelector("*[data-test=\"logout-sidebar-link\"]")).click();
  }

  @After
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }
}