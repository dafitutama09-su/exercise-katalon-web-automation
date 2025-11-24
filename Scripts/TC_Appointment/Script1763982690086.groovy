import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// Buka browser
WebUI.openBrowser('')
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

// klik Make Appointment
WebUI.click(findTestObject('Page_CURA Healthcare Service/a_Make Appointment'))

// Input username
WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Username'), 'John Doe')

// Input password
WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Password'), 'ThisIsNotAPassword')

// Klik Login
WebUI.click(findTestObject('Page_CURA Healthcare Service/button_Login'))

// Verify Text Present Make Appointment
boolean loginSuccess = WebUI.verifyTextPresent('Make Appointment', false, FailureHandling.OPTIONAL)

if (loginSuccess) {
	WebUI.comment("SUCCESS: Login berhasil")
} else {
	WebUI.comment("FAILED: Login gagal")
	WebUI.closeBrowser()
	return
}

// Pilih facility
WebUI.selectOptionByLabel(findTestObject('Page_CURA Healthcare Service/select_Tokyo CURA Healthcare'),
		'Hongkong CURA Healthcare Center', false)

// Pilih program Medicare
WebUI.click(findTestObject('Page_CURA Healthcare Service/input_Medicare'))

// Input visit date
WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Visit'), '30/11/2025')

// Input comment
WebUI.setText(findTestObject('Page_CURA Healthcare Service/textarea_Comment'), 'Automation test with Katalon')

// Klik Book Appointment
WebUI.click(findTestObject('Page_CURA Healthcare Service/button_Book Appointment'))

// Verify Text Present Appointment Confirmation
boolean appointmentSuccess = WebUI.verifyTextPresent('Appointment Confirmation', false, FailureHandling.OPTIONAL)

if (appointmentSuccess) {
	WebUI.comment("SUCCESS: Appointment berhasil dibuat")
} else {
	WebUI.comment("FAILED: Appointment gagal dibuat")
}

// Tutup browser
WebUI.closeBrowser()