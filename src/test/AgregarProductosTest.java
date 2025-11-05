package test;

import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class AgregarProductosTest {
  private WebDriver driver;

  @Before
  public void setUp() {
    LoginTest login = new LoginTest();
    login.loginTest();
    driver = login.driver;
  }

  @Test
  public void agregarProductos() {
    // Esperar a que los botones estén presentes
    new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("*[data-test=\"add-to-cart-sauce-labs-backpack\"]")));

    driver.manage().window().setSize(new Dimension(1474, 822));
    driver.findElement(By.cssSelector("*[data-test=\"add-to-cart-sauce-labs-backpack\"]")).click();
    driver.findElement(By.cssSelector("*[data-test=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]")).click();
    driver.findElement(By.cssSelector("*[data-test=\"add-to-cart-sauce-labs-onesie\"]")).click();
  }

  @After
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }
}