import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class task11 {

    WebDriver driver;

        @BeforeEach
        void setup() {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }

        @Test
        void testNavigationBackAndForward() {
            driver.get("https://www.wikipedia.org");
            String wikiTitle = driver.getTitle();

            driver.get("https://www.google.com");
            String googleTitle = driver.getTitle();

            driver.navigate().back();
            Assertions.assertEquals(wikiTitle, driver.getTitle());

            driver.navigate().forward();
            Assertions.assertEquals(googleTitle, driver.getTitle());


            driver.navigate().back();
            Assertions.assertEquals(wikiTitle, driver.getTitle());

            driver.navigate().forward();
            Assertions.assertEquals(googleTitle, driver.getTitle());
        }

        @Test
        void testRefreshGoogle() {
            driver.get("https://www.google.com");
            driver.navigate().refresh();
            assertTrue(driver.getTitle().contains("Google"));
        }

        @AfterEach
        void tearDown() {
            driver.quit();
        }
    }


