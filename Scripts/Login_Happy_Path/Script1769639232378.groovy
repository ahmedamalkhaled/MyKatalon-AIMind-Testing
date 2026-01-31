import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType

WebUI.openBrowser('')

WebUI.navigateToUrl('https://ca-stc-ws-ops-web-manual-stg.nicesmoke-439aa2e7.eastus.azurecontainerapps.io/WSAIAgentLogin')

// 1. Input Data from Variables (mapped from Excel later)
WebUI.setText(findTestObject('Login/input_Email_email'), var_email)

WebUI.setText(findTestObject('Login/input_Password_password'), var_password)

WebUI.click(findTestObject('Login/button_Log in'))

// 2. Logic: Decide what to verify based on the Excel "Scenario_Type"
if (var_type == 'Positive') {
    WebUI.verifyElementPresent(findTestObject('Page_stc/textarea_Look up ticket__r_b_'), 0) // SAD PATH: Wait for Error Message [cite: 225]
    // Ensure you have captured the "Wrong Credentials" text object in your repository
} else {
    WebUI.verifyElementPresent(findTestObject('Login/text_ErrorMsg'), 5)
}

WebUI.closeBrowser()

