import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class task44 {

    WebDriver driver;

        @BeforeEach
        void setup() {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }

        @Test
        void testMultiplePageTitles() {
            driver.get("https://www.google.com");
            assertTrue(driver.getTitle().contains("Google"));

            driver.get("https://www.youtube.com");
            assertTrue(driver.getTitle().contains("YouTube"));

            driver.get("https://www.linkedin.com");
            assertTrue(driver.getTitle().contains("LinkedIn"));
        }

        @Test
        void testNavigationBackAndForwardURLs() {
            driver.get("https://www.google.com");
            driver.get("https://www.youtube.com");
            driver.get("https://www.linkedin.com");

            driver.navigate().back(); // YouTube
            driver.navigate().back(); // Google
            assertTrue(driver.getCurrentUrl().contains("google"));

            driver.navigate().forward(); // YouTube
            driver.navigate().forward(); // LinkedIn
            assertTrue(driver.getCurrentUrl().contains("linkedin"));
        }

        @AfterAll
        void tearDownAll() {
            if (driver != null) {
                driver.quit();
            }
        }
    }

