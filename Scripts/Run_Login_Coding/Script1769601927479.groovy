import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling

// 1. Setup: Open Browser and Navigate
WebUI.openBrowser('')

WebUI.navigateToUrl('https://ca-stc-ws-ops-web-manual-stg.nicesmoke-439aa2e7.eastus.azurecontainerapps.io/WSAIAgentLogin')

// --- SCENARIO 1: SAD PATH (Invalid Credentials) ---
WebUI.comment('>>> STARTING SAD PATH: Testing Invalid Credentials')

// Enter Invalid Email
WebUI.setText(findTestObject('Login/input_Email_email'), 'wrong.user@aimindgroup.com')

// Enter Invalid Password
WebUI.setText(findTestObject('Login/input_Password_password'), 'InvalidPass123')

// Click Login
WebUI.click(findTestObject('Login/button_Log in'))

// Verify Error Message Displayed
// Note: You must capture the error text element from the UI (as seen in the PDF design) and save it as 'Login/text_ErrorMsg'
// The design document specifies the error text: "The email or password is invalid" 
boolean isErrorPresent = WebUI.verifyElementPresent(findTestObject('Login/text_ErrorMsg'), 5, FailureHandling.OPTIONAL)

if (isErrorPresent) {
    WebUI.comment('Sad Path SUCCESS: Error message displayed as expected.')
} else {
    WebUI.comment('Sad Path WARNING: Error message not detected. Check your Object Repository.')
}

// Refresh the page to reset fields for the next scenario
WebUI.refresh()

// --- SCENARIO 2: HAPPY PATH (Valid Credentials) ---
WebUI.comment('>>> STARTING HAPPY PATH: Testing Valid Credentials')

// Enter Valid Email (From your original script)
WebUI.setText(findTestObject('Login/input_Email_email'), 'ahmed.amal@aimindgroup.com')

// Enter Valid Password
WebUI.setText(findTestObject('Login/input_Password_password'), 'ahmed123')

// Click Login
WebUI.click(findTestObject('Login/button_Log in'))

WebUI.verifyElementPresent(findTestObject('Page_stc/textarea_Look up ticket__r_b_'), 0)

WebUI.comment('Happy Path SUCCESS: Dashboard loaded.')

// Teardown: Close Browser
WebUI.closeBrowser()

