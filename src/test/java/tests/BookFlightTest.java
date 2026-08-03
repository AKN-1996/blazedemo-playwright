package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class BookFlightTest extends BaseTest {

    @Test
    public void testCompleteFlightBookingE2E() {

        // 0. Declare Test Variables to pass to TestSummary
        String departure = "San Diego";
        String destination = "Berlin";
        int flightRowIndex = 4;

        // 1. Home Page: Search for flights
        HomePage homePage = new HomePage(page);
        homePage.selectDepartureCity(departure);
        homePage.selectDestinationCity(destination);

        page.waitForTimeout(1000); // Visual pause for demo
        FlightResultsPage flightResultsPage = homePage.searchFlights();

        page.waitForTimeout(1000); // Visual pause for demo

        // 2. Flight Results Page: Select row 2
        PurchasePage purchasePage = flightResultsPage.selectFlight(flightRowIndex);

        page.waitForTimeout(1000); // Visual pause for demo

        // 3. Purchase Page: Fill form using values from DevTools recording
        purchasePage.fillPassengerAndPaymentInfo(
                "John Smith",
                "123 Main St",
                "Small Town",
                "Big State",
                "54321",
                "4444555566667777",
                "07",
                "2028",
                "John Smith"
        );
        ConfirmationPage confirmationPage = purchasePage.clickPurchaseFlight();

        page.waitForTimeout(2000); // Visual pause for demo

        // 4. Assertions
        Assert.assertTrue(confirmationPage.isBookingSuccessful(), "Booking failed!");

        // 5. Retrieve selected flight details dynamically
        FlightResultsPage.Flight flight = flightResultsPage.getSelectedFlight();

        // 6. Call summary helper with all 6 required parameters
        printTestSummary(
                departure,
                destination,
                "Row " + flightRowIndex,
                flight.getAirline(),
                flight.getPrice(),
                confirmationPage.getConfirmationId()
        );
    }

    @Test
    public void testCompleteFlightBookingE2E_2() {

        // 0. Declare Test Variables to pass to TestSummary
        String departure = "Paris";
        String destination = "Buenos Aires";

        // 1. Home Page: Search for flights
        HomePage homePage = new HomePage(page);
        homePage.selectDepartureCity(departure);
        homePage.selectDestinationCity(destination);

        page.waitForTimeout(1000); // Visual pause for demo
        FlightResultsPage flightResultsPage = homePage.searchFlights();

        page.waitForTimeout(1000); // Visual pause for demo

        // 2. Flight Results Page: Dynamically pick the cheapest flight
        PurchasePage purchasePage = flightResultsPage.selectCheapestFlight();

        page.waitForTimeout(1000); // Visual pause for demo

        // 3. Purchase Page: Fill form using values from DevTools recording
        purchasePage.fillPassengerAndPaymentInfo(
                "John Smith",
                "123 Main St",
                "Small Town",
                "Big State",
                "54321",
                "4444555566667777",
                "07",
                "2028",
                "John Smith"
        );
        ConfirmationPage confirmationPage = purchasePage.clickPurchaseFlight();

        page.waitForTimeout(2000); // Visual pause for demo

        // 4. Assertions
        Assert.assertTrue(confirmationPage.isBookingSuccessful(), "Booking failed!");

        // 5. Retrieve selected flight details dynamically
        FlightResultsPage.Flight flight = flightResultsPage.getSelectedFlight();

        // 6. Call summary helper with all 6 required parameters
        printTestSummary(
                departure,
                destination,
                "Cheapest Flight Selected",
                flight.getAirline(),
                flight.getPrice(),
                confirmationPage.getConfirmationId()
        );
    }
}