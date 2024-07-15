package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US006_User_Filtering_Display_Name extends POManager {

    @Test
    @Description("23037 User Filtering 'By Display Name'")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Filtering_By_Display_Name() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        getBenutzerPage()
                .clickFilter();
        Assert.assertTrue(getBenutzerPage().isSideBarDisplayed());
        getBenutzerPage()
                .getClickAnzeigenameFilter();
        Assert.assertTrue(getBenutzerPage().isSideBarDisplayed());
        getBenutzerPage().sendSuchenAnzeigename("Selim.Durmus");
        getBenutzerPage().getFilterErgebnis();
        Assert.assertTrue(getBenutzerPage().isSideBarDisplayed()); // update


        }
}
