package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    // Must be protected so child test classes can inherit and access 'page'
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        page.navigate("https://blazedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    /**
     * Shared helper method available to any test class extending BaseTest
     */
    public void printTestSummary(String departure, String destination, String flightChoice, String airline, double price, String bookingId) {
        System.out.println("\n==============================================");
        System.out.println("              EXECUTION SUMMARY               ");
        System.out.println("==============================================");
        System.out.printf("  Route         : %s -> %s%n", departure, destination);
        System.out.printf("  Flight Choice : %s%n", flightChoice);
        System.out.printf("  Airline       : %s%n", airline);
        System.out.printf("  Price         : $%.2f%n", price);
        System.out.printf("  Booking ID    : %s%n", bookingId);
        System.out.println("==============================================\n");
    }
}