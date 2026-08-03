package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage extends BasePage {

    private final Locator departureDropdown;
    private final Locator destinationDropdown;
    private final Locator findFlightsButton;

    public HomePage(Page page) {
        super(page);
        this.departureDropdown = page.locator("select[name='fromPort']");
        this.destinationDropdown = page.locator("select[name='toPort']");
        this.findFlightsButton = page.locator("input[type='submit']");
    }

    public void selectDepartureCity(String city) {
        departureDropdown.selectOption(city);
    }

    public void selectDestinationCity(String city) {
        destinationDropdown.selectOption(city);
    }

    /**
     * Clicks submit and navigates to the Flight Results Page.
     */
    public FlightResultsPage searchFlights() {
        findFlightsButton.click();
        return new FlightResultsPage(page);
    }
}