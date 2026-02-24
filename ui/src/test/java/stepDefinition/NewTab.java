package stepDefinition;

import Drivers.PlaywrightPageProvider;
import com.microsoft.playwright.Page;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.HomePage;
import org.example.pages.NewTabPage;

@RequiredArgsConstructor
public class NewTab {

    private final PlaywrightPageProvider pageProvider;
    private final NewTabPage newTabPage;

    @When("the user click on the click here button")
    public void theUserClickOnTheClickHereButton() {
        Page newPage = pageProvider.getPage().waitForPopup(() -> {
            pageProvider.getPage().getByText(newTabPage.ClickHereButton).click();
        });

        System.out.println("Step 1: Click the Click Here button");
    }

    @Then("a new tab should be open")
    public void aNewTabShouldBeOpen() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
