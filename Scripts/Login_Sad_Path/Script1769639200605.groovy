import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling

WebUI.openBrowser('')

WebUI.navigateToUrl('https://ca-stc-ws-ops-web-manual-stg.nicesmoke-439aa2e7.eastus.azurecontainerapps.io/WSAIAgentLogin')

// invalid credentials
WebUI.setText(findTestObject('Login/input_Email_email'), 'wrong.user@aimindgroup.com')

WebUI.setText(findTestObject('Login/input_Password_password'), 'WrongPass')

WebUI.click(findTestObject('Login/button_Log in'))

// IMPORTANT: Use FailureHandling.STOP_ON_FAILURE here so the test is marked FAILED if the error is missing
WebUI.verifyElementPresent(findTestObject('Login/text_ErrorMsg'), 5, FailureHandling.STOP_ON_FAILURE)

WebUI.closeBrowser()

