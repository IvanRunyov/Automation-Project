package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.HomePage;

@RequiredArgsConstructor
public class PurchaseSteps {

    private final PlaywrightPageProvider pageProvider;
    private final HomePage homePage;

    @When("the user add Backpack to his cart")
    public void theUserAddBackpackToHisCart() {
        pageProvider.getPage().getByTestId(homePage.Backpack).click();
        System.out.println("Step 5: Click the Backpack button");
    }
}