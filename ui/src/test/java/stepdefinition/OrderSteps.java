package stepdefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.pages.*;
import org.springframework.beans.factory.annotation.Value;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


@Getter
@RequiredArgsConstructor
public class OrderSteps {

    @Value("${ui.base.url}")
    private String baseUrl;

    @Value("${ui.username}")
    private String username;

    @Value("${ui.password}")
    private String password;

    @Value("${ui.firstName}")
    private String firstName;

    @Value("${ui.lastName}")
    private String lastName;

    @Value("${ui.postCode}")
    private String postCode;

    private final PlaywrightPageProvider pageProvider;
    private final LoginPage loginPage;
    private final HomePage homepage;
    private final AccountInformation accountInformation;
    private final ShoppingCardPage shoppingCard;
    private final FinishPage finishPage;
    private final SuccessfulPage successfulPage;

    @Before
    public void setUp() {
        pageProvider.getPage().navigate(baseUrl);
    }

    @Given("The user is on Home Screen")
    public void theUserIsOnHomeScreen() {
        System.out.println("The user is logged in successfully and on Home Screen");
    }

    @When("The user add product in the shopping card")
    public void theUserAddProductInTheShoppingCard() {
        pageProvider.getPage().locator(homepage.addToCard).click();
        System.out.println("The product is added in the shopping card");
    }

    @And("Navigate to the Checkout page")
    public void navigateToTheCheckoutPage() {
        pageProvider.getPage().locator(homepage.shoppingCardButton).click();
        System.out.println("The user is on the checkout page screen");
    }

    @And("Fill all mandatory information")
    public void fillAllMandatoryInformation() {
        pageProvider.getPage().locator(shoppingCard.checkout).click();
        pageProvider.getPage().locator(accountInformation.firstName).fill(firstName);
        pageProvider.getPage().locator(accountInformation.lastName).fill(lastName);
        pageProvider.getPage().locator(accountInformation.postCode).fill(postCode);
        System.out.println("The information is filled");
    }

    @Then("Click on Pay now button")
    public void clickOnThePayNowButton() {
        pageProvider.getPage().locator(accountInformation.continueButton).click();
        pageProvider.getPage().locator(finishPage.finishButton).click();
        assertThat(pageProvider.getPage().locator(successfulPage.successfulText)).containsText("Thank you for your order!");
        System.out.println("The user click on the Pay now button");
    }
}