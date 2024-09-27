package CommonMethods.tests.Funktionen;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

public class US014_Function_Content_Add_On extends POManager {

    @Test(priority = 13)
    @Severity(SeverityLevel.CRITICAL)
    @Description("23301 Function_Content_Add_On")
    public void FunctionPage_Content_Add_On(){

        getFunctionPage().openBrowser(Config.getProperty("url"));;
        getFunctionPage().writeSearchText("Funktionen");
        getFunctionPage().clickFunctionBtn();
        getFunctionPage().clickHinzugefugtAmSortieren();
        getFunctionPage().clickAbsteigenSortieren();
        getFunctionPage().clickHinzugefugtAmSortieren();
        getFunctionPage().clickAufsteigenSortieren();
    }
}
