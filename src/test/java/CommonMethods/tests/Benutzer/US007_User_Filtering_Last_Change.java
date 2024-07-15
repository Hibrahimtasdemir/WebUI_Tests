package CommonMethods.tests.Benutzer;

import CommonMethods.pagefactory.POManager;
import CommonMethods.utils.Config;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.testng.annotations.Test;

public class US007_User_Filtering_Last_Change extends POManager {
    @Test
    @Description("23038 User_Filtering 'Last Change'")
    @Severity(SeverityLevel.CRITICAL)

    public void BenutzerPage_User_Filtering_Last_Change() {

        getBenutzerPage()
                .openBrowser(Config.getProperty("url"));
        getBenutzerPage()
                .writeSearchText("Benutzer");
        getBenutzerPage()
                .clickBenutzerBtn();
        getBenutzerPage()
                .clickFilter();
        getBenutzerPage()
                .clickLetzteÄnderung();
        getBenutzerPage().
                verifyLetzteÄnderung();
        getBenutzerPage().
                getClickStartDatum();
        getBenutzerPage().verifyDatePicker();
        getBenutzerPage().
                getClickKalender();
        getBenutzerPage()
                .getClickEndDatumAuswählen();
        getBenutzerPage().
                verifyDatePicker();
        getBenutzerPage()
                .getClickEndDatum();
        getBenutzerPage().
                printSearchResult();


    }
}
