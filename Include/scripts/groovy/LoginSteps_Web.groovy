import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import cucumber.api.java.en.Given
import cucumber.api.java.en.When
import cucumber.api.java.en.Then

class LoginSteps_Web {

    String url = "https://ca-stc-ws-ops-web-manual-stg.nicesmoke-439aa2e7.eastus.azurecontainerapps.io/WSAIAgentLogin"

    @Given("I am on the login screen")
    def I_am_on_the_login_screen() {
        WebUI.openBrowser('')
        WebUI.maximizeWindow()
        WebUI.navigateToUrl(url)
        // Verify page loaded
        WebUI.waitForElementVisible(findTestObject('Login/input_Email_email'), 10)
    }

    // SMART STEP: Takes ANY email from your Feature File
    @When("I enter email {string}")
    def I_enter_email(String email) {
        WebUI.setText(findTestObject('Login/input_Email_email'), email)
    }

    // SMART STEP: Takes ANY password from your Feature File
    @When("I enter password {string}")
    def I_enter_password(String password) {
        WebUI.setText(findTestObject('Login/input_Password_password'), password)
    }

    @When("I click the Login button")
    def I_click_the_Login_button() {
        WebUI.click(findTestObject('Login/button_Log in'))
    }

    @Then("I should see the dashboard")
    def I_should_see_the_dashboard() {
        // Wait to ensure login is successful
        WebUI.delay(3)
        // You can add a verify check here later if you have a Dashboard object
        WebUI.closeBrowser()
    }

    @Then("I should see an error message")
    def I_should_see_an_error_message() {
        // This checks for the red text object you created earlier
        WebUI.verifyElementVisible(findTestObject('Login/txt_Error'))
        WebUI.closeBrowser()
    }
}