package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FlightResultsPage extends BasePage {

    private final Locator tableRows;
    private final Locator chooseFlightButtons;

    // NEW: Keeps track of whichever flight was chosen during test execution
    private Flight selectedFlight;

    public FlightResultsPage(Page page) {
        super(page);
        // Locates all rows in the results table body
        this.tableRows = page.locator("table.table tbody tr");
        // Locates all "Choose This Flight" buttons in the flights table
        this.chooseFlightButtons = page.locator("input[value='Choose This Flight']");
    }

    // =========================================================================
    // INNER MODEL CLASS (Holds parsed row data)
    // =========================================================================
    public static class Flight {
        private final int rowIndex;
        private final String flightNumber;
        private final String airline;
        private final String departs;
        private final String arrives;
        private final double price;

        public Flight(int rowIndex, String flightNumber, String airline, String departs, String arrives, double price) {
            this.rowIndex = rowIndex;
            this.flightNumber = flightNumber;
            this.airline = airline;
            this.departs = departs;
            this.arrives = arrives;
            this.price = price;
        }

        public int getRowIndex() { return rowIndex; }
        public String getFlightNumber() { return flightNumber; }
        public String getAirline() { return airline; }
        public String getDeparts() { return departs; }
        public String getArrives() { return arrives; }
        public double getPrice() { return price; }
    }

    // =========================================================================
    // DATA SCRAPING METHOD
    // =========================================================================
    /**
     * Reads all flight rows in the table and maps them to Flight objects.
     */
    public List<Flight> getAllFlights() {
        List<Flight> flights = new ArrayList<>();
        int rowCount = tableRows.count();

        for (int i = 0; i < rowCount; i++) {
            Locator row = tableRows.nth(i);

            String flightNum = row.locator("td").nth(1).textContent().trim();
            String airline = row.locator("td").nth(2).textContent().trim();
            String departs = row.locator("td").nth(3).textContent().trim();
            String arrives = row.locator("td").nth(4).textContent().trim();

            // Clean price string (e.g., "$472.56" -> 472.56)
            String rawPrice = row.locator("td").nth(5).textContent().trim();
            double price = Double.parseDouble(rawPrice.replace("$", "").trim());

            flights.add(new Flight(i, flightNum, airline, departs, arrives, price));
        }

        return flights;
    }

    // =========================================================================
    // SELECTION LOGIC METHODS
    // =========================================================================
    /**
     * Dynamically parses all flights, finds the lowest price, stores it in selectedFlight, and clicks submit.
     */
    public PurchasePage selectCheapestFlight() {
        List<Flight> flights = getAllFlights();

        // Save the chosen flight to class instance variable
        this.selectedFlight = flights.stream()
                .min(Comparator.comparingDouble(Flight::getPrice))
                .orElseThrow(() -> new RuntimeException("No flights found in results table!"));

        System.out.printf("Selected Cheapest Flight: #%s (%s) at $%.2f%n",
                selectedFlight.getFlightNumber(),
                selectedFlight.getAirline(),
                selectedFlight.getPrice());

        tableRows.nth(selectedFlight.getRowIndex()).locator("input[type='submit']").click();
        return new PurchasePage(page);
    }

    /**
     * Selects a flight by 1-based index (e.g., 3 corresponds to Row 3) and stores the row data.
     */
    public PurchasePage selectFlight(int flightIndex) {
        List<Flight> flights = getAllFlights();

        // Save the chosen flight row to class instance variable before clicking
        if (flightIndex > 0 && flightIndex <= flights.size()) {
            this.selectedFlight = flights.get(flightIndex - 1);
        }

        chooseFlightButtons.nth(flightIndex - 1).click();
        return new PurchasePage(page);
    }

    /**
     * NEW: Getter method so tests can access the selected flight's airline & price
     */
    public Flight getSelectedFlight() {
        return selectedFlight;
    }
}