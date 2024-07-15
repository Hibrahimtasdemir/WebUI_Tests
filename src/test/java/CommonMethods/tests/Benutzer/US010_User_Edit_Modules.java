package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US010_User_Edit_Modules extends POManager {
    @Test
    @Description("23150 User Edit Modules")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Edit_Modules() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        getBenutzerPage()
                .clickFilter();
        String btnStichwortFilter = "Selim.Durmus";
        for (int i = 0; i < btnStichwortFilter.length(); i++) {
            char letter = btnStichwortFilter.charAt(i);
            getBenutzerPage().getClickFilterText(String.valueOf(letter));
        }
        getBenutzerPage().clickFirstCheckBox();
        getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        getBenutzerPage().clickBtnModule();
        getBenutzerPage().getBtnSwitchModuleinstellungen();
        getBenutzerPage().clickButtonAktiveModule();
        getBenutzerPage().setCheckBoxeVorgangsbearbeitung();
        getBenutzerPage().clickBtnModuleSpeichern();
        getBenutzerPage().getPopUpMessage();
        getBenutzerPage().clickBtnCheckMark();
      //  getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
    }
}
