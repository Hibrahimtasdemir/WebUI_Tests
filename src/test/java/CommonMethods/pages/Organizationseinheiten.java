package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

import static CommonMethods.pagefactory.Annotations.driver;

public class Organizationseinheiten extends Base {

    @FindBy(css = "#SearchBox17")
    private WebElement txtSearchbox;
    @FindBy(css = ".highlighted.highlighted-211")
    private WebElement btnOrganisationsEinheiten;
    @FindBy(css = "#commandBarContainer")
    private WebElement mainMenuBar;
    @FindBy(xpath = "(//i[@data-icon-name='ChevronRight'])[2]")
    private WebElement BonneaOETree;
    @FindBy(css = ".mainContent")
    private WebElement listOfOE;
    @FindBy(css = "#rowe9ea090a-878f-47d0-b0e4-80a5f46e525b")
    private WebElement subdivisionAbteilung;
    @FindBy(xpath = "//i[@data-icon-name='ChevronRight']")
    private WebElement breadcrumbIcon;
    @FindBy(xpath = "//li[@role='presentation']")
    private List<WebElement> listOfOrganizationStruktur;
    @FindBy(xpath = "//button[contains(@class,'ms-ContextualMenu-link')]")
    private List<WebElement> breadcrumbElements;
    @FindBy(xpath = "//div[@data-focuszone-id='FocusZone2']")
    private WebElement blueRibbon;
    @FindBy(css = "#contentContainer")
    private WebElement sideBar;
    @FindBy(xpath = "//button[@aria-label='Vollbildschirm']")
    private WebElement btnFullScreen;
    @FindBy(css = ".navbarContent")
    private List<WebElement> sideBarControlElement;
    @FindBy(xpath = "//span[contains(text(),'Liste')]")
    private WebElement buttonListe;
    @FindBy(xpath = "//span[contains(text(),'Kompakt')]")
    private WebElement buttonKompakt;


    public void buttonKompaktView(){
        BrowserUtils.waitFor(2);
        buttonKompakt.click();
    }
    public void buttonListeView(){
        BrowserUtils.waitFor(2);
        buttonListe.click();
    }
    public boolean isSideBarDisplayed() {
//        BrowserUtils.waitForVisibility(sideBarControlElement,10);
        BrowserUtils.waitFor(2);
        if (sideBarControlElement.size() == 0) // bu element yoktur
        {
            return false;
        } else {
            return true;
        }
    }
    public void OE_Fullscreen_Button() {
        BrowserUtils.waitFor(4);
        btnFullScreen.click();
    }
    public WebElement getSideBar() {
        BrowserUtils.waitForVisibility(sideBar, 3);
        return sideBar;
    }
    public WebElement getBlueRibbon() {
        BrowserUtils.waitFor( 3);
        return blueRibbon;
    }
    public void breadcrumbElements(){
        BrowserUtils.waitFor(2);

        for (int i = 0; i < breadcrumbElements.size()-1; i++) {
            breadcrumbElements.get(i).click();
            BrowserUtils.waitFor(2); // Adjust the wait time as needed
            breadcrumbIcon.click();
            BrowserUtils.waitFor(2); // Adjust the wait time as needed
        }
    }
    public String getListOfOrganizationStruktur() {
        BrowserUtils.waitFor(5);
        StringBuilder actualStruktur = new StringBuilder();
        for (WebElement breadcrumb : listOfOrganizationStruktur) {
            actualStruktur.append(breadcrumb.getText()).append(", ");
            System.out.println(breadcrumb.getText());
        }
        return actualStruktur.toString().trim();
    }
    public void setBreadcrumbIcon() {
        BrowserUtils.waitFor(2);
        breadcrumbIcon.click();
    }
    public void clickSubdivisionAbteilung(){
        BrowserUtils.waitFor(2);
        subdivisionAbteilung.click();
    }
    public void clickBonneaOETree(){
        BrowserUtils.waitFor(3);
        BonneaOETree.click();
    }
    public WebElement getListOfOE() {
        BrowserUtils.waitFor(2);
        System.out.println(listOfOE.getText());
        return listOfOE;
    }
    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(4);
    }

    public void writeSearchText(String searchText) {
        txtSearchbox.click();
        txtSearchbox.sendKeys(searchText);
    }
    public void click_OE_Btn() {
        BrowserUtils.waitFor(2);
        if (btnOrganisationsEinheiten.isEnabled()) {
            btnOrganisationsEinheiten.click();
            BrowserUtils.waitForVisibility(mainMenuBar, 5);
        }
    }
}
