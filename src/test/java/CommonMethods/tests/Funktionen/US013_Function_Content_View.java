package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US013_Function_Content_View extends POManager {

    @Test(priority = 12)
    @Severity(SeverityLevel.CRITICAL)
    @Description("23303 Function_Content_View")
    public void FunctionPage_Content_View(){

        getFunctionPage().openBrowser(Config.getProperty("url"));
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        Assert.assertTrue(getFunctionPage().getFunctionPageContainer().isDisplayed());
        getFunctionPage().allFunctionsVisible();
        Assert.assertTrue(getFunctionPage().getFunctionHeaderWrapper().isDisplayed());
        Assert.assertTrue(getFunctionPage().getListTable().isDisplayed());
        getFunctionPage().selectCompactView();
        Assert.assertTrue(getFunctionPage().getCompactTable().isDisplayed());



    }
}
