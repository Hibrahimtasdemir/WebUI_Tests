package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US009_User_Edit_Groups extends POManager {

    @Test
    @Description("23144 User Edit Groups")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Edit_Groups() {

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
        getBenutzerPage()
                .clickBtnBearbeiten();
        Assert.assertTrue(getBenutzerPage().getBenutzerEditPanel().isDisplayed());
        getBenutzerPage().
                clickBtnGruppen();
        getBenutzerPage()
                .clickBtn220Lesen();
        getBenutzerPage()
                .clickBtnEditGruppen();
        getBenutzerPage()
                .verifyDialogBoxName();
        getBenutzerPage()
                .verifyBtnUbernehmen();
        getBenutzerPage()
                .getBtnListBox();
        String[] expectedValues ={"Unbeschränkt gültig","Benutzerdefiniert","Aktuelle Woche","Aktueller Monat","Nächste Woche","Nächster Monat"};
        Assert.assertTrue(getBenutzerPage().getBtnDropDownList(expectedValues),"One or more of the expected values are not available.");
        getBenutzerPage().
                getBtnListBox();
        getBenutzerPage()
                .clickBtnAbbrechen();
        getBenutzerPage()
                .clickBtn220Lesen();
        getBenutzerPage()
                .clickBtnLöschenGruppen();
        getBenutzerPage()
                .clickBtnAbbrechen1();
        getBenutzerPage()
                .verifyDialogBoxName();
        getBenutzerPage()
                .clickBtnVerwerfen();

    }
}