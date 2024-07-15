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

    @Test(description = "23051 Functions_Menu_Edit Function: Remove User(s)")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test for removing a user from the function")

    public void FunctionPage_Menu_Edit_Function_Remove_User(){

            getFunctionPage().openBrowser(Config.getProperty("url"));
            getFunctionPage().writeSearchText("Funktionen");
            getFunctionPage().clickFunctionBtn();
            getFunctionPage().setFunctionCheckBoxForRemove();
            getFunctionPage().getBtnEdit();
            getFunctionPage().getMemberAndUpdate();
            getFunctionPage().clickNeuZuweisung();
            getFunctionPage().selectBenutzer("ibrahim.Tasdemir");
            getFunctionPage().setGultigkeitArea();

            String[] expectedValues = {"Unbeschränkt gültig", "Benutzerdefiniert", "Aktuelle Woche",
                    "Aktueller Monat", "Nächste Woche", "Nächster Monat"};
            Assert.assertTrue(getFunctionPage().getListOfTimeAssignments(expectedValues), "One or more of the expected values are not available.");

            getFunctionPage().setAktuelleWoche();
            getFunctionPage().clickUbernehmenButton();
            getFunctionPage().clickSpeichernButton();
            Assert.assertTrue(getFunctionPage().getNotificationPanel().isDisplayed());
            getFunctionPage().getClickOn104();
            getFunctionPage().getMemberAndUpdate();
             try {
            getFunctionPage().löschenFunctionUser("Ibrahim.Tasdemir");
             } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
             }
             getFunctionPage().clickSpeichernButton();
            /*
            getFunctionPage().getBtnEdit();
            getFunctionPage().getMemberAndUpdate();
            getFunctionPage().btnsecondLoschen();
            getFunctionPage().clickSpeichernButton();
            */



    }
}
