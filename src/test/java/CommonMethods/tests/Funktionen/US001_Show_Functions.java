package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US001_Show_Functions extends POManager {


    @Test(description = "23047 : Test to verify showing functions")
    @Severity(SeverityLevel.CRITICAL)
    public void FunctionPage_Functions_Show_Functions() {

        getFunctionPage().openBrowser(Config.getProperty("url"));
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        Assert.assertTrue(getFunctionPage().getListTable().isDisplayed());
        getFunctionPage().selectCompactView();
        Assert.assertTrue(getFunctionPage().getCompactTable().isDisplayed());



    }

}
