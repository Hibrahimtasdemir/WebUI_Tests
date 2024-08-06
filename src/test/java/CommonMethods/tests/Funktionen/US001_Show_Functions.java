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

public class US001_Show_Functions extends POManager {

    @Test(priority = 6)
    @Severity(SeverityLevel.CRITICAL)
    @Description("23047 : Test to verify showing functions")
    public void FunctionPage_Functions_Show_Functions() {

        getFunctionPage().openBrowser(Config.getProperty("url"));
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        Assert.assertTrue(getFunctionPage().getListTable().isDisplayed());
        getFunctionPage().selectCompactView();
        Assert.assertTrue(getFunctionPage().getCompactTable().isDisplayed());



    }

}
