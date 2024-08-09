package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US018_User_Content_Groups extends POManager {
    @Test
    @Description("23270 User Content Groups")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Content_Groups() {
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
        getBenutzerPage().clickBtnGruppen();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());

        try {
            getBenutzerPage().löschenFunctionenZuweisung4("999test");
        } catch (Exception e) {
            System.out.println("An error occurred during searchAssignmentField: " + e.getMessage());
            // Optionally log the exception or take other actions if needed
        }
        getBenutzerPage().clickSpeichernButton();
        getBenutzerPage().clickBtnBearbeiten();
        getBenutzerPage().clickBtnGruppen();
        getBenutzerPage().clickNeueZuweisung();

        getBenutzerPage().selectBenutzerGruppen("999test");
        getBenutzerPage().clickBtnUbernehmen();
        getBenutzerPage().clickBtnSpeichern();
        getBenutzerPage().getPopUpMessage();
        getBenutzerPage().clickBtnCheckMark();
        getBenutzerPage().clickBtnBearbeiten();
        getBenutzerPage().clickBtnGruppen();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());

    }
}