package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US003_Function_Delete extends POManager {

    @Test(description = "23052 Functions_Delete_Functions")
    @Severity(SeverityLevel.CRITICAL)
    public void FunctionPage_Function_Delete(){

        getFunctionPage().openBrowser(Config.getProperty("url"));
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        Assert.assertTrue(getFunctionPage().getBtnHinzufugen().isEnabled());
        getFunctionPage().getComboBoxOrganizationEinheit("Bechtle");
        getFunctionPage().getSelectOrganization("Mitarbeit");
        getFunctionPage().getBtnCreateFunction();
        getFunctionPage().setFilterIcon();

        String searchString = "Bechtle M";
        for (char c :searchString.toCharArray()){
            getFunctionPage().keywordFilter(c);
        }
        Assert.assertTrue(getFunctionPage().getBtnLoschen().getAttribute("aria-disabled").contains("true"));
        getFunctionPage().functionCheckBoxClick();
        Assert.assertTrue(getFunctionPage().getBtnLoschen().isEnabled());
        getFunctionPage().clickButtonLöschenMainBar();
        getFunctionPage().confirmLöschenButton();

    }
}
