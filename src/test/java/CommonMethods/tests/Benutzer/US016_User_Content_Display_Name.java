package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class US016_User_Content_Display_Name extends POManager {
    @Test
    @Description("23267 User Content Display Name")
    @Severity(SeverityLevel.NORMAL)

    public void BenutzerPage_User_Content_Display_Name() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        Assert.assertTrue(getBenutzerPage().getUserMainPage().isDisplayed());
        getBenutzerPage()
                .getClickAnzeigeName();
        getBenutzerPage().
                getElementAbsteigendSortieren();
        Assert.assertTrue(getBenutzerPage().getUserMainPage().isDisplayed());
        getBenutzerPage()
                .getElementAufsteigendSortieren();
        getBenutzerPage()
                .clickFilter();
        String btnStichwortFilter = "Selim.Durmus";
        for (int i = 0; i < btnStichwortFilter.length(); i++) {
            char letter = btnStichwortFilter.charAt(i);
            getBenutzerPage().getClickFilterText(String.valueOf(letter));
        }
        //getBenutzerPage().getClickNachStichWortSuchen();

        Assert.assertTrue(getBenutzerPage().isSideBarDisplayed());


    }

}