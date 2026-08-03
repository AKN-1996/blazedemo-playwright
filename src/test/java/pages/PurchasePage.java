package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class PurchasePage extends BasePage {

    private final Locator inputName;
    private final Locator inputAddress;
    private final Locator inputCity;
    private final Locator inputState;
    private final Locator inputZipCode;
    private final Locator inputCreditCardNumber;
    private final Locator inputCreditCardMonth;
    private final Locator inputCreditCardYear;
    private final Locator inputNameOnCard;
    private final Locator purchaseFlightButton;

    public PurchasePage(Page page) {
        super(page);
        this.inputName = page.locator("#inputName");
        this.inputAddress = page.locator("#address");
        this.inputCity = page.locator("#city");
        this.inputState = page.locator("#state");
        this.inputZipCode = page.locator("#zipCode");
        this.inputCreditCardNumber = page.locator("#creditCardNumber");
        this.inputCreditCardMonth = page.locator("#creditCardMonth");
        this.inputCreditCardYear = page.locator("#creditCardYear");
        this.inputNameOnCard = page.locator("#nameOnCard");
        this.purchaseFlightButton = page.locator("input[value='Purchase Flight']");
    }

    public void fillPassengerAndPaymentInfo(
            String name, String address, String city, String state, String zipCode,
            String cardNumber, String month, String year, String nameOnCard
    ) {
        // Playwright's fill() automatically clears the field and types the new value
        inputName.fill(name);
        inputAddress.fill(address);
        inputCity.fill(city);
        inputState.fill(state);
        inputZipCode.fill(zipCode);
        inputCreditCardNumber.fill(cardNumber);
        inputCreditCardMonth.fill(month);
        inputCreditCardYear.fill(year);
        inputNameOnCard.fill(nameOnCard);
    }

    public ConfirmationPage clickPurchaseFlight() {
        purchaseFlightButton.click();
        return new ConfirmationPage(page);
    }
}