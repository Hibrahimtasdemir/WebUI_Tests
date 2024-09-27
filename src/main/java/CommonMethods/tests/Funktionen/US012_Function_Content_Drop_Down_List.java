package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US012_Function_Content_Drop_Down_List extends POManager {

    @Test(description = "23323 Function_Content_Drop_Down_List" )
    @Severity(SeverityLevel.CRITICAL)
    public void FunctionPage_Content_Drop_Down_List(){

        getFunctionPage().openBrowser(Config.getProperty("url"));;
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        getFunctionPage().setFunctionCheckBoxForDropdown();
        getFunctionPage().setFunctionDropdown();
        Assert.assertTrue(getFunctionPage().getBearbeitenUndLoschenDisplay().isDisplayed());
        getFunctionPage().getBtnEdit();
        Assert.assertTrue(getFunctionPage().getFunctionEditPanel().isDisplayed());
        getFunctionPage().clickNeuZuweisung();
        getFunctionPage().selectBenutzer("Ibrahim.Tasdemir");
        getFunctionPage().setGultigkeitArea();
        getFunctionPage().setAktuelleWoche();
        Assert.assertTrue(getFunctionPage().getButtonUbernehmen().isEnabled());
        Assert.assertTrue(getFunctionPage().getDatePickerControl().isDisplayed());
        getFunctionPage().clickUbernehmenButton();
        try {
            getFunctionPage().löschenFunctionUser("Ibrahim.Tasdemir");
        } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
        }
       // getFunctionPage().btnsecondLoschen();
        getFunctionPage().clickSpeichernButton();

    }
}
