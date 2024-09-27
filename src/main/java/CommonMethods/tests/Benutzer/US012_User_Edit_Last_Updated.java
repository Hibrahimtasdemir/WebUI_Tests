package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US012_User_Edit_Last_Updated extends POManager {
    @Test
    @Description("23145 User Edit Last Updated")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzrePage_User_Edit_Last_Updated() {

        getBenutzerPage().openBrowser(Config.getProperty("url"));
        getBenutzerPage().writeSearchText("Benutzer");
        getBenutzerPage().clickBenutzerBtn();
        getBenutzerPage().clickFilter();

        String btnStichwortFilter = "Selim.Durmus";
        for (int i = 0; i < btnStichwortFilter.length(); i++) {
            char letter = btnStichwortFilter.charAt(i);
            getBenutzerPage().getClickFilterText(String.valueOf(letter));
        }
        getBenutzerPage().clickFirstCheckBox();
        //getBenutzerPage().clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        getBenutzerPage().getAktuelleInfo();
        getBenutzerPage().clickBtnGruppen();
        try {
            getBenutzerPage().löschenFunctionenZuweisung5("999 Lesen");
        } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
        }
        getBenutzerPage().clickSpeichernButton();
        getBenutzerPage().clickBtnBearbeiten();
        getBenutzerPage().clickBtnGruppen();

        getBenutzerPage().clickNeueZuweisung();
        getBenutzerPage().sendNeueGruppen();
        getBenutzerPage().clickBtnUbernehmen();
        getBenutzerPage().clickBtnSpeichern();
        getBenutzerPage().verifyDialogBoxName();
        getBenutzerPage().clickBtnCheckMark();
        getBenutzerPage().clickBtnBearbeiten();
        //Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        //Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed() && getBenutzerPage().getBenutzerEditPanel().isEnabled());
        getBenutzerPage().clickBtnGruppen();
        getBenutzerPage().getAktuelleInfo();
        getBenutzerPage().verifyDialogBoxName();
    }
}