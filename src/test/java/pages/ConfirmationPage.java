package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ConfirmationPage extends BasePage {

    private final Locator confirmationHeader;
    private final Locator confirmationId;

    public ConfirmationPage(Page page) {
        super(page);
        this.confirmationHeader = page.locator("h1");
        this.confirmationId = page.locator("tr:has-text('Id') td:nth-child(2)");
    }

    public String getHeaderText() {
        return confirmationHeader.textContent();
    }

    public boolean isBookingSuccessful() {
        return getHeaderText().contains("Thank you for your purchase today!");
    }

    public String getConfirmationId() {
        return confirmationId.textContent();
    }
}