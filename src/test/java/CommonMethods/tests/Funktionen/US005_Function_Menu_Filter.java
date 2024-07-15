package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US005_Function_Menu_Filter extends POManager {
    @Test(description = "23292 Functions_Menu_Filter")
    @Severity(SeverityLevel.CRITICAL)
    public void FunctionPage_Menu_Filter(){
        getFunctionPage().openBrowser(Config.getProperty("url"));;
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        getFunctionPage().setFilterIcon();
        String searchString = "100";
        for (char c :searchString.toCharArray()){
            getFunctionPage().keywordFilter(c);
        }
        Assert.assertTrue(getFunctionPage().filteredList().isDisplayed());

    }
}
