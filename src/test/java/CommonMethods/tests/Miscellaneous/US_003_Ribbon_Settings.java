package CommonMethods.tests.Miscellaneous;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US_003_Ribbon_Settings extends POManager {
    @Test()
    @Severity(SeverityLevel.CRITICAL)
    @Description("22923 = Test for ribbon settings")
    public void ribbonSettings() {

        getMiscellaneous().openBrowser(Config.getProperty("url"));
        getMiscellaneous().clickSettingsButton();
        Assert.assertTrue(getMiscellaneous().getBrowseSettingsPanel().isDisplayed());
        getMiscellaneous().clickNavigationButton();
        getMiscellaneous().clickHinzufügenButton();
        Assert.assertTrue(getMiscellaneous().getBrowseSettingsPanel().isDisplayed());
        getMiscellaneous().clickMenuButton();
        getMiscellaneous().clickBitteEingebenButton();
        getMiscellaneous().clickChevronDownButtonForIcon();
        getMiscellaneous().clickWebAppBuilderFragment();
        getMiscellaneous().clickSpeichernButton();
        getMiscellaneous().clickEditButton();
        getMiscellaneous().clickSpeichernButton();
        getMiscellaneous().clickDropdownSpeichernButton();
        getMiscellaneous().clickSpeichernDropdownButton();
        getMiscellaneous().clickCancelButton();
        getMiscellaneous().clickDropdownSpeichernButton();
        getMiscellaneous().clickSpeichernDropdownButton();


    }
}
