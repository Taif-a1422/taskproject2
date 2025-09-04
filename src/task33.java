import org.junit.jupiter.api.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class task33 {

    WebDriver driver;

        @BeforeEach
        void setup() {
            driver = new ChromeDriver();
        }

        @Test
        void testSetWindowSize() {
            driver.get("https://www.bbc.com");
            Dimension size = new Dimension(800, 600);
            driver.manage().window().setSize(size);

            Dimension currentSize = driver.manage().window().getSize();
            assertEquals(800, currentSize.getWidth());
            assertEquals(600, currentSize.getHeight());
        }

        @Test
        void testSetWindowPosition() {
            Point position = new Point(100, 100);
            driver.manage().window().setPosition(position);

            Point currentPosition = driver.manage().window().getPosition();
            assertEquals(100, currentPosition.getX());
            assertEquals(100, currentPosition.getY());
        }

        @AfterEach
        void tearDown() {
            driver.quit();
        }
    }

