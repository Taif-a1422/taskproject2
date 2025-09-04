import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;


@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class task22
{
    WebDriver driver;

        @BeforeEach
        void setup() {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }

        @Test
        void testSeleniumPageSource() {
            driver.get("https://www.selenium.dev");
            assertTrue(driver.getPageSource().contains("WebDriver"));
        }

        @Test
        void testPythonPageSource() {
            driver.get("https://www.python.org");
            assertTrue(driver.getPageSource().contains("Python"));
        }

        @AfterEach
        void tearDown() {
            driver.quit();
        }
    }

