package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.tests.OrganizationEinheiten.US004_OE_View;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US007_Menu_Edit_Function_Remove extends POManager {
    private static final Logger logger = LogManager.getLogger(US007_Menu_Edit_Function_Remove.class);

    @Test(description = "23051 Functions_Menu_Edit Function: Remove User(s)")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test for removing a user from the function")

    public void TC01_Edit_Function_Remove_User(){
        logger.info("Starting test case TC_01_Edit_Function_Remove_User");

        try {
            logger.debug("Opening browser with URL: " + Config.getProperty("url"));
            getFunctionPage().openBrowser(Config.getProperty("url"));

            logger.debug("Write a text in the search box for Function");
            getFunctionPage().writeSearchText("Funktionen");

            logger.debug("Click on 'Funktionen' button");
            getFunctionPage().clickFunctionBtn();

            logger.debug("Click on the first check box in Functions fro removing");
            getFunctionPage().setFunctionCheckBoxForRemove();

            logger.debug("Click on 'Bearbeiten' button for editing");
            getFunctionPage().getBtnEdit();

            logger.debug("Write the member and updated info");
            getFunctionPage().getMemberAndUpdate();

            try {
                getFunctionPage().löschenFunctionUser("Ibrahim.Tasdemir");
            } catch (Exception e) {
                System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
                // Optionally log the exception or take other actions if needed
            }
            getFunctionPage().clickSpeichernButton();
            getFunctionPage().getClickOn104();

            logger.debug("Clicking on 'Neu Zuweisungen' to select a user");
            getFunctionPage().clickNeuZuweisung();

            logger.debug("Select a user from the list");
            getFunctionPage().selectBenutzer("ibrahim.Tasdemir");

            logger.debug("Click on the dropdown for choosing a time");
            getFunctionPage().setGultigkeitArea();

            logger.debug("Verify the time assignment in dropdown");
            String[] expectedValues = {"Unbeschränkt gültig", "Benutzerdefiniert", "Aktuelle Woche",
                    "Aktueller Monat", "Nächste Woche", "Nächster Monat"};
            Assert.assertTrue(getFunctionPage().getListOfTimeAssignments(expectedValues), "One or more of the expected values are not available.");

            logger.debug("Select the time assignment");
            getFunctionPage().setAktuelleWoche();

            logger.debug("Click ' Übernehmen ' button");
            getFunctionPage().clickUbernehmenButton();

            logger.debug("Click on ' Speichern ' button");
            getFunctionPage().clickSpeichernButton();

            logger.debug("Verify to check the notification panel");
            Assert.assertTrue(getFunctionPage().getNotificationPanel().isDisplayed());

            logger.debug("Click on ' Bearbeiten ' button again to check");
            getFunctionPage().getBtnEdit();

            logger.debug("Write the member and updated info");
            getFunctionPage().getMemberAndUpdate();

            logger.debug("Click on ' Löschen ' button");
            getFunctionPage().btnsecondLoschen();

            logger.debug("Click on ' Speichern ' button to save the whole step");
            getFunctionPage().clickSpeichernButton();
        } catch (Exception e) {
            logger.error("An error occurred during the test execution: ", e);
            throw e;
        }

        /*
        getFunctionPage().clickNeuZuweisung();
        getFunctionPage().selectBenutzer("123@123.de");
        getFunctionPage().setGultigkeitArea();
        getFunctionPage().setAktuellerMonat();
        getFunctionPage().clickUbernehmenButton();
        getFunctionPage().clickSpeichernButton();
        */


    }
}
