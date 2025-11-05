package test;

import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class OrdenarPorPrecioTest {
  private WebDriver driver;

  @Before
  public void setUp() {
    //  sesion iniciada desde LoginTest
    LoginTest login = new LoginTest();
    login.loginTest();
    driver = login.driver;
  }

  @Test
  public void ordenarPorPrecio() {
    // Esperar a que el selector esté presente
    new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("*[data-test=\"product-sort-container\"]")));

    driver.manage().window().setSize(new Dimension(1550, 830));
    driver.findElement(By.cssSelector("*[data-test=\"product-sort-container\"]")).click();
  }

  @After
  public void tearDown() {
    if (driver != null) {
      driver.quit();
    }
  }
}