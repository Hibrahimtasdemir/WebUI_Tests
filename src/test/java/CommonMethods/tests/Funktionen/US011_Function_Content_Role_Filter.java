package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US011_Function_Content_Role_Filter extends POManager {

    @Test(priority = 11)
    @Severity(SeverityLevel.NORMAL)
    @Description("23299 Function_Content_Role_Filter")
    public void FunctionPage_Content_Organizational_Filter(){

        getFunctionPage().openBrowser(Config.getProperty("url"));;
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        getFunctionPage().setFilterIcon();
        getFunctionPage().clickRolleFiltern();
        getFunctionPage().clickCheckBoxRolle();
        Assert.assertTrue(getFunctionPage().getContentWrapper().isDisplayed(),  "Content wrapper for roles should be displayed");
    }
}
