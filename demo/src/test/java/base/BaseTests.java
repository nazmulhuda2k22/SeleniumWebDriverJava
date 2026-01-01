package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import src.main.java.pages.HomePage;

public class BaseTests {
    private WebDriver driver;
    protected HomePage homePage;
    private String url = "https://the-internet.herokuapp.com/";
    
    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver");
        driver = new ChromeDriver();
        driver.get(url);
        homePage = new HomePage(driver);
        driver.manage().window().maximize();
    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}