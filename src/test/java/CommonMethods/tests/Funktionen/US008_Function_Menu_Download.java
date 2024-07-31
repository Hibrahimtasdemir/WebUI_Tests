package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import CommonMethods.utils.OutUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static CommonMethods.utils.Driver.getDriver;

public class US008_Function_Menu_Download extends POManager {

    @Test(priority = 23)
    @Severity(SeverityLevel.CRITICAL)
    @Description("23290 Functions_Menu_Download")
    public void FunctionPage_Menu_Download(){

        getFunctionPage().openBrowser(Config.getProperty("url"));
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        Assert.assertTrue(getFunctionPage().getMainMenuBar().isDisplayed());
        getFunctionPage().functionCheckBoxClick();
        Assert.assertTrue(getFunctionPage().setBtnHerunterladen().isEnabled());
        getFunctionPage().setBtnHerunterladen();



    }
}
