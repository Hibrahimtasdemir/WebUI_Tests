package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.util.List;
import java.util.NoSuchElementException;

import static CommonMethods.pagefactory.Annotations.driver;

public class BenutzerPage extends Base {
    @FindBy(css = "#SearchBox17")
    private WebElement txtSearchbox;

    @FindBy(css = ".highlighted.highlighted-211")
    private WebElement btnBenutzer;
    @FindBy(xpath = "//button[@aria-label='Vollbildschirm']")
    private WebElement btnFullScreen;
    @FindBy(css = "#commandBarContainer")
    private WebElement mainMenuBar;
    @FindBy(xpath = "//div[@data-focuszone-id='FocusZone2']")
    private WebElement blueRibbon;

    @FindBy(css = "#contentContainer")
    private WebElement sideBar;

    @FindBy(xpath = "//div[contains(@class,'headerInvisible')]")
    private WebElement blueRibbonControlElement;

    @FindBy(css = ".navbarContent")
    private List<WebElement> sideBarControlElement;
    @FindBy(xpath = "//div[@id='detailsContainer']")
    private List<WebElement> breadcrumbControlElement;

    @FindBy(xpath = "(//div[contains(@class, 'ms-Callout')])[2]")
    private WebElement listeOptionMenu;

    @FindBy(xpath = "(//button[@role='menuitem'])[2]")
    private WebElement userListBtn;
    @FindBy(xpath = "(//button[@role='menuitemcheckbox'])[2]")
    private WebElement clickKompakte;

    @FindBy(xpath = "//span[contains(text(),'Liste')]")
    private WebElement userButtonListe2;

    public List<WebElement> getList() {
        //  BrowserUtils.takeScreenshot("Kompakte");
        return list;
    }

    @FindBy(css = ".ms-List-cell")
    private List<WebElement> list;

    //DropDown
    @FindBy(xpath = "(//span[contains(text(),'Organisationsstruktur')])[1]")
    private WebElement btnOrganisationsstruktur;

    @FindBy(xpath = "(//span[contains(text(),'Rollen')])")
    private WebElement btnDropDownRollen;

    @FindBy(xpath = "(//span[contains(text(),'Benutzer')])")
    private WebElement btnDropDownBenutzer;

    // Filter
    @FindBy(xpath = "//i[contains(text(),'\uE71C')]") ////button[@aria-label='Filter']
    private WebElement btnFilter;

    //Status
    @FindBy(xpath = "//span[contains(text(),'Status')]")
    private WebElement btnStatusOptionMenu;

    //Status Sub_Menu
    @FindBy(xpath = "//span[contains(text(),'Zugewiesen')]")
    private WebElement btnSubMenuZugewiesen;
    @FindBy(xpath = "//*[@id='detailsContainer']/div[4]/div/div[1]/div/div/div/div/div[2]/div[3]/button/span/i")
    private WebElement btnSubMenuZugewiesen1;

    //Status Löschen
    @FindBy(xpath = "//span[contains(text(),'Löschen')]")
    private WebElement btnSubMenuLoschen;

    //Status Offen
    @FindBy(xpath = "//span[contains(text(),'Offen')]")
    private WebElement btnSubMenuOffen;

    //Filter Text
    @FindBy(xpath = "//input[@placeholder='Nach Stichwort filtern']")
    private WebElement btnStichwortFilter;
    @FindBy(xpath = "(//div[@class='ms-Viewport'])[2]")
    List<WebElement> anzeigenameSuchErgebniss;


    //Anzeigename
    @FindBy(xpath = "(//span[contains(text(),'Anzeigename')])[1]")
    private WebElement btnAnzeigenameFilter;
    @FindBy(xpath = "//input[@placeholder='Suchen']")
    private WebElement btnSuchenAnzeigename;

    //Letzte Änderung
    @FindBy(xpath = "(//span[text()='Letzte Änderung'])[1]")
    private WebElement btnLetzteÄnderung;

    @FindBy(xpath = "//input[@placeholder='Startdatum auswählen']")
    private WebElement btnStartDatum;
    //Datum
    @FindBy(xpath = "//button[@aria-label='2024']")
    private WebElement btnKalender;
    //Jahr
    @FindBy(xpath = "//button[normalize-space()='2024']")
    private WebElement btnJahr;
    @FindBy(xpath = "//button[@aria-label='Mai']")
    private WebElement btnMonat;
    @FindBy(xpath = "//button[@aria-label='1, Mai, 2024']")
    private WebElement btnTag;
    @FindBy(xpath = "//input[@placeholder='Enddatum auswählen']")
    private WebElement btnEndDatum;
    @FindBy(xpath = "//button[normalize-space()='2024']")
    private WebElement btnJahr1;
    @FindBy(xpath = "//button[@aria-label='Juli']")
    private WebElement btnMonat1;
    @FindBy(xpath = "//button[@aria-label='1, Juli, 2024']")
    private WebElement btnTag1;
    @FindBy(xpath = "//span[text()='Anwenden']")
    private WebElement btnAnwenden;
    @FindBy(xpath = "//div[@class='ms-List-page']")
    private List<WebElement> searchResultItems;

    //Wählen
    @FindBy(xpath = "//div[@class='ms-List-cell']") //span[contains(text(),'Anzeigename')
    private WebElement btnCheckMark;

    //Btn Bearbeiten
    @FindBy(xpath = "//span[text()='Bearbeiten']")
    private WebElement btnBearbeiten;
    @FindBy(xpath = "//div[text()='220 Lesen']")
    private WebElement btn220Lesen;
    @FindBy(xpath = "//div[text()='104 Aktenplan']")
    private WebElement btn104AktenPlan;
    @FindBy(xpath = "//div[text()='220 Mitarbeit']")
    private WebElement btn220Mitarbeit;

    //Btn Funktionen
    @FindBy(xpath = "//button[@name='Funktionen']")
    private WebElement btnFunktionen;
    @FindBy(xpath = "//button[@name='Gruppen']")
    private WebElement btnGruppenForEdit;
    @FindBy(xpath = "(//button[@aria-label='Bearbeiten'])[2]")
    private WebElement btnEdit;
    @FindBy(xpath = "//div[@aria-haspopup='listbox']")
    private WebElement btnListBox;

    @FindBy(xpath = "//div[contains(@role,'listbox')]/button") //div[@role='listbox']/button
    List<WebElement> btnDropDownList;
    @FindBy(xpath = "(//span[text()='Abbrechen'])[2]")
    private WebElement btnAbbrechen;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[1]") //(//button[@aria-label='Löschen'])[3]
    private WebElement btnLöschen;
    @FindBy(xpath = "//button[@aria-label='Löschen']")
    private WebElement btnUserLöschen;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[4]")
    private WebElement btnGruppenLöschen;
    @FindBy(xpath = "(//span[text()='Abbrechen'])[1]")
    private WebElement btnAbbrechen1;
    @FindBy(xpath = "//span[text()='Verwerfen']")
    private WebElement btnVerwerfen;
    @FindBy(xpath = "//div[@aria-level='1']")
    private WebElement dialogName;
    @FindBy(xpath = "//span[text() ='Übernehmen']")
    private WebElement btnUbernehmen;
    @FindBy(xpath = "(//button[@data-is-focusable='false'])[2]")
    WebElement btnFalse;

    @FindBy(css = ".listWrapper")
    private WebElement benutzerEditPanel;
    @FindBy(xpath = "//span[text()='Gruppen']")
    private WebElement btnGruppen;
    @FindBy(xpath = "(//button[@data-testid='membershipEditButton'])[1]")
    private WebElement btnEditGruppen;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[1]")
    private WebElement btnLöschenGruppen;
    @FindBy(xpath = "//button[@data-testid='defaultModulesToggle']")
    private WebElement btnSwitchModuleinstellungen;
    @FindBy(xpath = "//button[@data-testid='maverickActivateToggle']")
    private WebElement btnSwitchMaverick;
    @FindBy(xpath = "//span[text()='Module']")
    private WebElement btnModule;
    @FindBy(xpath = "//span[text()='Speichern']")
    private WebElement btnModuleSpeichern;
    @FindBy(css = ".Toastify")
    private WebElement popUpMessage;
    @FindBy(css = ".listWrapper")
    private WebElement notificationPanel;
    @FindBy(xpath = "//div[text()='Selim.Durmus']")
    private WebElement userA365TRegz;
    @FindBy(xpath = "//span[text()='eVorgangsbearbeitung']")
    private WebElement checkBoxeVorgangsbearbeitung;
    @FindBy(xpath = "//span[text()='Mein Bereich']")
    private WebElement checkBoxMeinBereich;
    @FindBy(xpath = "//i[@data-icon-name='info']")
    private WebElement btnInfo;
    @FindBy(xpath = "//span[contains(@class,'iDContentTextId')]")
    private WebElement internalIdElement;
    @FindBy(xpath = "(//i[@data-icon-name='copy'])[1]")
    private WebElement coppyButton;
    @FindBy(xpath = "(//span[contains(@class,'headerSubText')])[2]")
    private WebElement aktuelleInfo;
    @FindBy(xpath = "//span[text()='Neue Zuweisung']")
    private WebElement neueZuweisung;
    @FindBy(xpath = "(//div[contains(@class,'ms-SelectionZone')])[2]")
    private WebElement neueFunktionen;
    @FindBy(xpath = "//input[@aria-haspopup='listbox']")
    private WebElement neueGruppen;
    @FindBy(xpath = "(//button[@data-testid='membershipDeleteButton'])[3]")
    private WebElement gruppenDelete;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[3]")
    private WebElement löschenGruppen;
    @FindBy(xpath = "//div[text()='999 Lesen']")
    private WebElement clickGruppenRolle;
    @FindBy(xpath = "//span[text()='Speichern']")
    private WebElement btnSpeichern;
    @FindBy(xpath = "//span[text()='Letzte Änderung']")
    private WebElement clickLetzteÄnderung;
    @FindBy(xpath = "//span[text()='Aufsteigend sortieren']")
    private WebElement aufsteigendSortieren;
    @FindBy(xpath = "//div[@class='ms-DetailsList-contentWrapper']")
    List<WebElement> resultsAufsteigendSortieren;
    @FindBy(xpath = "//span[text()='Absteigend sortieren']")
    private WebElement absteigendSortieren;
    @FindBy(xpath = "//div[@class='ms-DetailsList-contentWrapper']")
    List<WebElement> resultsAbsteigendSortieren;
    @FindBy(xpath = "//ul[contains(@class,'ms-ContextualMenu-list')]")
    private WebElement verifyLetzteÄnderung;
    @FindBy(xpath = "//div[contains(@class,'ms-Callout ms-DatePicker-callout')]")
    private WebElement datePicker;
    @FindBy(xpath = "//div[@class='ms-DetailsList-contentWrapper']")
    private WebElement verifyAufsteigendSortieren;
    @FindBy(xpath = "//div[@class='ms-SelectionZone']")
    private WebElement verifyAbfsteigendSortieren;
    @FindBy(xpath = "(//i[@data-icon-name='MoreVertical'])[1]")
    private WebElement clickAktionen;
    @FindBy(xpath = "//span[contains(text(),'Selim.Durmus')]")
    private WebElement clickErsteUserName;
    @FindBy(xpath = "(//span[text()='Bearbeiten'])[2]")
    private WebElement verifyBtnBearbeiten;
    @FindBy(xpath = "//div[contains(@class,'ms-Panel-contentInner contentInner')]")
    private WebElement userInfo;
    @FindBy(xpath = "//div[@id='detailsContainer']")
    private WebElement userMainPage;
    @FindBy(xpath = "(//div[@data-automationid='ColumnsHeaderColumn'])[3]")
    private WebElement elementPageScroll;
    @FindBy(xpath = "(//div[@data-automationid='ColumnsHeaderColumn'])[5]")
    private WebElement elementPageNewScroll;
    @FindBy(xpath = "//span[text()='Anzeigename']")
    private WebElement clickAnzeigeName;
    @FindBy(xpath = "//input[@placeholder='Nach Stichwort filtern']")
    private WebElement clickNachStichWortSuchen;
    @FindBy(xpath = "//input[@aria-haspopup='listbox']")
    private WebElement addUserFunktionenInput;
    @FindBy(xpath = "//div[contains(text(),'220 Prüfer')]")
    private WebElement userNameFunktionenVerify;
    @FindBy(xpath = "//div[text()='999test']")
    private WebElement userNameGruppenVerify;
    @FindBy(css = ".ms-Suggestions-itemButton")
    private WebElement clickOnUser;
    @FindBy(xpath = "(//div[@data-testid='membershipListItem'])[3]") //(//div[text()='220 Mitarbeit'])[1]
    private WebElement clickOnFunktionen;
    @FindBy(xpath = "//div[text()='999test']")
    private WebElement clickOnGruppen;
    @FindBy(xpath = "//input[@placeholder='Funktionen durchsuchen']")
    private WebElement clickFunktionenSuchen;
    @FindBy(xpath = "//input[@placeholder='Gruppen durchsuchen']")
    private WebElement clickGruppenSuchen;
    @FindBy(xpath = "//div[contains(@class,'listWrapper')]")
    private WebElement anyResult;
    @FindBy(xpath = "//input[@aria-haspopup='listbox']")
    private WebElement addMultiUserFunktionenInput;

    @FindBy(css = ".ms-Dropdown")
    private WebElement gültigkeitArea;
    @FindBy(xpath = ".//button[@role='option']")
    private List<WebElement> listOfTimeAssignments;
    @FindBy(xpath = "//span[contains(text(),'Unbeschränkt gültig')]")
    private WebElement unbeschranktGultig;
    @FindBy(xpath = "//span[contains(text(),'Benutzerdefiniert')]")
    private WebElement benutzerDefiniert;
    @FindBy(xpath = "(//div[starts-with(@class,'ms-Stack root')])[4]")
    private WebElement datePickerControl;
    @FindBy(xpath = "//span[contains(text(),'Aktuelle Woche')]")
    private WebElement aktuelleWoche;
    @FindBy(xpath = "//span[contains(text(),'Aktueller Monat')]")
    private WebElement aktuellerMonat;
    @FindBy(xpath = "//span[contains(text(),'Nächste Woche')]")
    private WebElement nächsteWoche;
    @FindBy(xpath = "//span[contains(text(),'Nächster Monat')]")
    private WebElement nächsterMonat;
    @FindBy(xpath = "//input[@placeholder='Enddatum auswählen']")
    private WebElement chooseEndDatum;
    @FindBy(css = ".ms-Modal-scrollableContent")
    private WebElement functionUserAddPanel;
    @FindBy(css = ".ms-Persona-details")
    private WebElement newCreatedAssignment;
    @FindBy(xpath = "(//button[@title='Löschen'])[2]")
    private WebElement btnLoschen2;
    @FindBy(xpath = "//div[@data-testid='membershipList']") ////div[@data-testid='membershipList']
    private WebElement totalZuweisung;
    @FindBy(xpath = "//div[@class='ms-DetailsList-contentWrapper']")//????
    private WebElement areaBenutzerPage;
    @FindBy(xpath = "//div[text()='999 Lesen']")
    private WebElement addNeueGruppen;
    @FindBy(css = ".listWrapper")
    private List<WebElement> benutzerListItems;

    @FindBy(xpath = "//input[@placeholder='Funktionen durchsuchen']")
    private WebElement btnFunktionenSuchen;
    @FindBy(xpath = "(//i[@data-icon-name='Clear'])[2]")
    private WebElement clearSuchennBox;
    @FindBy(xpath = "//span[contains(text(),'Selim.Durmus')]")////div[@data-automationid='ListCell'
    private WebElement firstCheckBox;
    @FindBy(xpath = "//button[@aria-checked='true']")
    private WebElement btnModuleTrue;
    @FindBy(xpath = "//button[@aria-checked='false']")
    private WebElement btnModuleFalse;


    public void clickButtonAktiveModule() {
        try {
            btnModuleFalse.click();
            BrowserUtils.waitFor(driver, btnModuleTrue, 2, "aria-checked", "true");
            System.out.println("Button is now true. Continuing with other actions.");
        } catch (Exception e) {
            System.out.println("Button could not be set to true. Trying again.");
            btnModuleFalse.click();
            BrowserUtils.waitFor(driver, btnModuleTrue, 2, "aria-checked", "true");
            System.out.println("Button is now true. Continuing with other actions.");
        }
    }


    public void clickFirstCheckBox() {
        BrowserUtils.waitFor(2);
        firstCheckBox.click();
    }

    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(4);
    }

    public WebElement getBlueRibbonControlElement() {
//        BrowserUtils.waitForVisibility(blueRibbonControlElement,10);
        BrowserUtils.waitFor(5);
        return blueRibbonControlElement;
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

    public boolean isBreadcrumbDisplayed() {
//        BrowserUtils.waitForVisibility(sideBarControlElement,10);
        BrowserUtils.waitFor(2);
        if (breadcrumbControlElement.size() == 0) // bu element yoktur
        {
            return false;
        } else {
            return true;
        }
    }

    /*public void verifyBtnÜbernehmen() {
        BrowserUtils.waitForClickability(btnFalse, 5);
        btnFalse.click();
        boolean isDisabled = !btnFalse.click();
        if (isDisabled){
            System.out.println("button is Disabled");
        }else {
            System.out.println("button is Enabled");
        }

    }

     */


    public void verifyBtnUbernehmen() {
        boolean isDisabled = !btnUbernehmen.isEnabled();
        if (isDisabled) {
            System.out.println("button is Enabled");
        } else {
            System.out.println("button is Disabled");
        }

    }

    public String getTextDialogBox() {
        String dialogBoxName = dialogName.getText();
        System.out.println("dialogBoxName = " + dialogBoxName);
        return dialogBoxName;
    }

    public void verifyDialogBoxName() {
        BrowserUtils.waitFor(2);
        Assert.assertEquals(dialogName.getText(), getTextDialogBox());
        /*
        if (dialogName.getText().contains(getTextDialogBox())){
            System.out.println("Dialog Box is displayed");
        }else {
            System.out.println("Dialog Box is not displayed");
        }

         */

    }

    public void verifyDatePicker() {
        BrowserUtils.waitFor(2);
        Assert.assertTrue(datePicker.isEnabled());
    }


    public void writeSearchText(String searchText) {
        txtSearchbox.click();
        txtSearchbox.sendKeys(searchText);
    }

    public void clickBenutzerBtn() {
        BrowserUtils.waitFor(2);
        if (btnBenutzer.isEnabled()) {
            btnBenutzer.click();
            BrowserUtils.waitForVisibility(mainMenuBar, 10);
        }
    }

    public WebElement getBlueRibbon() {
        BrowserUtils.waitFor(3);
        return blueRibbon;
    }

    public WebElement getSideBar() {
        BrowserUtils.waitForVisibility(sideBar, 3);
        return sideBar;
    }


    public WebElement getListeOptionMenu() {
        BrowserUtils.waitFor(5);
        return listeOptionMenu;
    }

    public WebElement getClickKompakte() {
        BrowserUtils.waitForVisibility(clickKompakte, 4);
        clickKompakte.click();
        return clickKompakte;
    }

    public WebElement getUserListBtn() {
        BrowserUtils.waitFor(5);
        userListBtn.click();
        return userListBtn;
    }

    @Step("User clicks Full Screen Button")
    public void user_Fullscreen_Button() {
        BrowserUtils.waitFor(2);
        btnFullScreen.click();
    }

    public WebElement clickOrganisationsstruktur() {
        BrowserUtils.waitFor(4);
        btnOrganisationsstruktur.click();
        btnDropDownRollen.click();
        return btnOrganisationsstruktur;
    }

    public void setBtnDropDownBenutzer() {
        BrowserUtils.waitFor(4);
        btnDropDownBenutzer.click();
    }

    public void clickFilter() {
        BrowserUtils.waitFor(10);
        btnFilter.click();
    }

    public void clickStatusOptionMenu() {
        BrowserUtils.waitFor(4);
        btnStatusOptionMenu.click();
        BrowserUtils.waitFor(2);
        btnSubMenuZugewiesen.click();
        BrowserUtils.waitFor(4);
        btnSubMenuZugewiesen1.click();
        BrowserUtils.waitFor(2);
        btnSubMenuLoschen.click();
        BrowserUtils.waitFor(2);
        btnSubMenuOffen.click();

    }

    public void getClickFilterText(String searchText) {

        BrowserUtils.waitFor(1);
        btnStichwortFilter.sendKeys(searchText);

    }

    public String getFilterErgebnis() {

        return btnStichwortFilter.getText();
    }

    public void getClickAnzeigenameFilter() {
        btnAnzeigenameFilter.click();
        BrowserUtils.waitFor(2);
    }

    public void sendSuchenAnzeigename(String searchText) {
        btnSuchenAnzeigename.click();
        BrowserUtils.waitFor(2);
        btnSuchenAnzeigename.sendKeys("Selim.Durmus");
        BrowserUtils.waitFor(5);

    }


    private List<WebElement> getAnzeigenameSuchErgebniss() {

        return anzeigenameSuchErgebniss;
    }


    public void clickLetzteÄnderung() {
        btnLetzteÄnderung.click();
        BrowserUtils.waitFor(4);
    }

    public void getClickStartDatum() {
        btnStartDatum.click();
        BrowserUtils.waitFor(4);
    }

    public void getClickKalender() {
        btnKalender.click();
        BrowserUtils.waitFor(2);
        btnJahr.click();
        BrowserUtils.waitFor(2);
        btnMonat.click();
        BrowserUtils.waitFor(2);
        btnTag.click();
        BrowserUtils.waitFor(2);
    }

    public void getClickEndDatumAuswählen() {
        btnEndDatum.click();
        BrowserUtils.waitFor(4);
    }

    public void getClickEndDatum() {
        btnKalender.click();
        BrowserUtils.waitFor(2);
        btnJahr1.click();
        BrowserUtils.waitFor(2);
        btnMonat1.click();
        BrowserUtils.waitFor(2);
        btnTag1.click();
        BrowserUtils.waitFor(2);
        btnAnwenden.click();
        BrowserUtils.waitFor(2);
        searchResultItems.get(0);
    }

    public void printSearchResult() {
        System.out.println("Ergebnisse:");
        for (WebElement result : searchResultItems) {
            System.out.println(result.getText());
        }
    }

    public void clickBtnCheckMark() {
        BrowserUtils.waitFor(2);
        clickErsteUserName.click();

    }

    public void clickBtnBearbeiten() {
        BrowserUtils.waitFor(2);
        btnBearbeiten.click();

    }

    public void clickBtnFunktionen() {
        BrowserUtils.waitFor(2);
        btnFunktionen.click();

    }
    public void clickBtnGruppenForEdit(){
        BrowserUtils.waitFor(3);
        btnGruppenForEdit.click();
    }

    public void clickBtn220Lesen() {
        BrowserUtils.waitFor(2);
        btn220Lesen.click();

    }

    public void clickBtn104AktenPlan() {
        BrowserUtils.waitFor(2);
        btn104AktenPlan.click();

    }

    public void clickBtn220Mitarbeit() {
        BrowserUtils.waitFor(2);
        btn220Mitarbeit.click();

    }


    public void clickBtnEdit() {
        BrowserUtils.waitFor(2);
        btnEdit.click();
    }

    public void getBtnListBox() {
        BrowserUtils.waitFor(2);
        btnListBox.click();

    }

    public boolean getBtnDropDownList(String[] expectedValues) {
        BrowserUtils.waitFor(2);

        for (String expectedValue : expectedValues) {
            boolean found = false;
            for (WebElement option : btnDropDownList) {
                if (option.getText().equals(expectedValue)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public void clickBtnAbbrechen() {
        BrowserUtils.waitFor(2);
        btnAbbrechen.click();
    }

    public void clickBtnLöschen() {
        BrowserUtils.waitFor(2);
        btnLöschen.click();
    }

    public void getBtnUserLöschen() {
        BrowserUtils.waitFor(2);
        btnUserLöschen.click();
    }

    public void btnFunktionenSuchen() {
        BrowserUtils.waitFor(2);
        btnFunktionenSuchen.click();
    }

    public void clickBtnAbbrechen1() {
        BrowserUtils.waitFor(2);
        btnAbbrechen1.click();
    }

    public void clickBtnVerwerfen() {
        BrowserUtils.waitFor(2);
        btnVerwerfen.click();
    }

    @FindBy(css = ".ms-List-page")
    private WebElement filteredList;

    public WebElement filteredList() {
        BrowserUtils.waitFor(5);
        if (filteredList.isDisplayed()) {
            System.out.println(filteredList.getText());
        }
        return filteredList;
    }

    public WebElement getBenutzerEditPanel() {
        return benutzerEditPanel;
    }

    public void clickBtnGruppen() {
        BrowserUtils.waitFor(2);
        btnGruppen.click();
    }

    public void clickBtnEditGruppen() {
        BrowserUtils.waitFor(2);
        btnEditGruppen.click();
    }

    public void clickBtnLöschenGruppen() {
        BrowserUtils.waitFor(2);
        btnLöschenGruppen.click();
    }

    public void clickBtnModule() {
        BrowserUtils.waitFor(2);
        btnModule.click();
    }


    public void clickBtnModuleSpeichern() {
        btnModuleSpeichern.click();
        BrowserUtils.waitFor(2);
    }

    public void getPopUpMessage() {
        BrowserUtils.waitFor(8);
        System.out.println("Der Benutzer Selim.Durmus:" + popUpMessage.getText());
    }

    public void getUserA365TRegz() {
        userA365TRegz.click();
        BrowserUtils.waitFor(6);

    }

    public WebElement getNotificationPanel() {
        BrowserUtils.waitFor(4);
        System.out.println(notificationPanel.getText());

        return null;
    }

    /*public void getBtnSwitchModuleinstellungen(){
        boolean btnSwitchSelected = btnSwitchModuleinstellungen.isSelected();
        System.out.println("Toggle switch is selected" +btnSwitchModuleinstellungen);
        BrowserUtils.waitFor(2);
        btnSwitchModuleinstellungen.click();
        BrowserUtils.waitFor(2);
        if (btnSwitchModuleinstellungen.isSelected()) {
            btnSwitchModuleinstellungen.click(); // Switch aktifse deaktif yapmak için tıkla
        }
        BrowserUtils.waitFor(2);
        if (!btnSwitchModuleinstellungen.isSelected()) {
            btnSwitchModuleinstellungen.click(); // Switch pasifse aktif yapmak için tıkla
        }
    }

     */


    public boolean getBtnSwitchModuleinstellungen() {
        return btnSwitchModuleinstellungen.isSelected();
    }

    public boolean getbtnSwitchMaverick() {

        return btnSwitchMaverick.isSelected();
    }

    /*public void getDeactivateFirstToggleSwitchAndActivateSecondToggleSwitch() {
        // İlk toggle switch aktifse, deaktif yap
        if (getBtnSwitchModuleinstellungen()) {
            BrowserUtils.waitFor(2);
            btnSwitchModuleinstellungen.click();

        }
        // İkinci toggle switch aktif değilse, aktif yap
        if (!getbtnSwitchMaverick()) {
            BrowserUtils.waitFor(2);
            btnSwitchMaverick.click();
        }
    }

     */
    /*public void getDeactivateFirstToggleSwitchAndActivateSecondToggleSwitch() {
        if (getbtnSwitchMaverick()) {
            BrowserUtils.waitFor(2);
            btnSwitchModuleinstellungen.click(); // İlk toggle switch aktifse, deaktif yap
        } else if (!getbtnSwitchMaverick()) {
            BrowserUtils.waitFor(2);
            btnSwitchMaverick.click(); // İlk toggle switch deaktif ve ikinci toggle switch aktif değilse, ikinci toggle switch'i aktif yap
            BrowserUtils.waitFor(2);

        }
    }

     */
    public void getDeactivateFirstToggleSwitchAndActivateSecondToggleSwitch() {
        if (btnSwitchModuleinstellungen.isSelected()) {
            btnSwitchModuleinstellungen.click(); // İlk toggle switch'i deaktif yap
        }
        if (!btnSwitchMaverick.isSelected()) {
            btnSwitchMaverick.click(); // İkinci toggle switch'i aktif yap
        }
    }

    public void setCheckBoxeVorgangsbearbeitung() {
        BrowserUtils.waitFor(3);
        checkBoxeVorgangsbearbeitung.click();
        checkBoxMeinBereich.click();
        BrowserUtils.waitFor(2);
    }

    /*public void setCheckBoxMeinBereich(){
        BrowserUtils.waitFor(3);
        checkBoxMeinBereich.click();
        BrowserUtils.waitFor(2);
    }

     */
    public void getBtnInfo() {
        BrowserUtils.waitFor(2);
        btnInfo.click();
    }

    public String getInternalIdText() {

        return internalIdElement.getText();
    }

    public void clickCopyButton() {
        coppyButton.click();
        System.out.println("coppyButton" + coppyButton);
        System.out.println("ID" + internalIdElement);

    }

    public void getAktuelleInfo() {
        aktuelleInfo.click();
        BrowserUtils.waitFor(8);
        System.out.println("Info:" + aktuelleInfo.getText());
    }

    public void clickNeueZuweisung() {
        BrowserUtils.waitFor(2);
        neueZuweisung.click();
    }

    public void sendNeueFunktionen() {
        neueFunktionen.click();
        BrowserUtils.waitFor(2);
        neueFunktionen.sendKeys("220 Mitarbeit");
        BrowserUtils.waitFor(2);
    }

    public void sendNeueGruppen() {
        neueGruppen.click();
        BrowserUtils.waitFor(2);
        neueGruppen.sendKeys("999 Lesen");
        addNeueGruppen.click();
        btnUbernehmen.click();
        BrowserUtils.waitFor(2);
        btnSpeichern.click();
    }

    public void sendGruppenDelete() {
        gruppenDelete.click();
        BrowserUtils.waitFor(2);
    }

    public void getLöschenGruppen() {
        clickGruppenRolle.click();
        löschenGruppen.click();
        BrowserUtils.waitFor(2);
    }

    public void clickBtnSpeichern() {
        btnSpeichern.click();
        BrowserUtils.waitFor(4);
    }

    public void clickLetzteÄnderungMain() {

        clickLetzteÄnderung.click();
    }

    public void clickAufsteigendSortieren() {
        aufsteigendSortieren.click();
        BrowserUtils.waitFor(2);
        System.out.println("Erste 5 User:");
        int count = Math.min(resultsAufsteigendSortieren.size(), 5);
        for (int i = 0; i < count; i++) {
            System.out.println(resultsAufsteigendSortieren.get(i).getText());
        }
    }

    public void clickAbsteigendSortieren() {
        absteigendSortieren.click();
        BrowserUtils.waitFor(2);
        System.out.println("Erste 5 User:");
        int count = Math.min(resultsAbsteigendSortieren.size(), 5);
        for (int i = 0; i < count; i++) {
            System.out.println(resultsAbsteigendSortieren.get(i).getText());
        }
    }

    public WebElement verifyLetzteÄnderung() {

        return verifyLetzteÄnderung;
    }

    public WebElement getVerifyAufsteigendSortieren() {

        return verifyAufsteigendSortieren;
    }

    public WebElement getVerifyAbsteigendSortieren() {

        return verifyAbfsteigendSortieren;
    }

    public void getClickAktionen() {
        clickAktionen.click();
        BrowserUtils.waitFor(2);
    }

    public WebElement getVerifyBtnBearbeiten() {
        return verifyBtnBearbeiten;
    }

    public void getUserInfo() {
        userInfo.click();
        BrowserUtils.waitFor(4);
        System.out.println("Alle" + userInfo.getText());
    }

    public WebElement getUserMainPage() {

        return userMainPage;
    }

    public void testMenuWidth() {
        Actions action = new Actions(driver);
        BrowserUtils.waitFor(2);
        action.dragAndDropBy(elementPageScroll, 500, 0).perform();
        BrowserUtils.waitFor(2);
        action.dragAndDropBy(elementPageNewScroll, -400, 0).perform();
        BrowserUtils.waitFor(2);
    }

    public void getClickAnzeigeName() {
        clickAnzeigeName.click();
        BrowserUtils.waitFor(2);
    }


    public void getElementAbsteigendSortieren() {
        BrowserUtils.waitFor(2);

        absteigendSortieren.click();
        BrowserUtils.waitFor(2);
    }

    public void getElementAufsteigendSortieren() {
        clickAnzeigeName.click();
        BrowserUtils.waitFor(2);

        aufsteigendSortieren.click();
        BrowserUtils.waitFor(2);

    }

    public void getClickNachStichWortSuchen() {
        clickNachStichWortSuchen.click();
        BrowserUtils.waitFor(2);
        clickNachStichWortSuchen.sendKeys("123@123.de");
        clickNachStichWortSuchen.sendKeys(Keys.ENTER);
        BrowserUtils.waitFor(2);
    }

    public void selectBenutzerFunktionen(String AddUser) {
        addUserFunktionenInput.sendKeys(AddUser);
        BrowserUtils.waitForVisibility(userNameFunktionenVerify, 8);
        clickOnUser.click();
        BrowserUtils.waitFor(2);
        btnUbernehmen.click();
        BrowserUtils.waitFor(4);
    }

    public void selectBenutzerGruppen(String AddUser) {
        addUserFunktionenInput.sendKeys(AddUser);
        BrowserUtils.waitForVisibility(userNameGruppenVerify, 8);
        clickOnUser.click();
        BrowserUtils.waitFor(2);
        btnUbernehmen.click();
        BrowserUtils.waitFor(2);
    }

    public void selectOnFunktionen() {
        BrowserUtils.waitFor(2);
        clickOnFunktionen.click();
        btnLöschen.click();
        BrowserUtils.waitFor(2);
        btnSpeichern.click();
        BrowserUtils.waitFor(2);
    }

    public void selectOnGruppen() {
        BrowserUtils.waitFor(2);
        clickOnGruppen.click();
        btnGruppenLöschen.click();
        BrowserUtils.waitFor(2);
        btnSpeichern.click();
        BrowserUtils.waitFor(2);
    }


    public String getClipboardText() {
        return "";
    }

    public boolean isCopySuccessMessageDisplayed() {

        return false;
    }

    public void selectMultiBenutzerAdd(String AddUser1, String AddUser2) {
        BrowserUtils.waitFor(2);
        addMultiUserFunktionenInput.sendKeys(AddUser1);

        clickOnUser.click();
        BrowserUtils.waitFor(2);
        addMultiUserFunktionenInput.sendKeys(AddUser2);
        BrowserUtils.waitFor(2);
        clickOnUser.click();

    }
    @FindBy(xpath = "//button[@title='Löschen']")
    private WebElement btnLoschenAssignment;
    public void buttonLöschenAssignment(){
        BrowserUtils.waitFor(3);
        Actions action = new Actions(driver);
        action.click(btnLoschenAssignment).build().perform();
    }
    @FindBy(xpath = "(//input[contains(@class,'ms-SearchBox-field')])[2]")
    private WebElement searchAssignment;
    @FindBy(xpath = "//input[@value='Bechtle Administration']")
    private WebElement functionUserVerify;
    public void löschenFunctionUser(String searchUser){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUserVerify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + "not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + "not found");
        }

    }
    @FindBy(xpath = "//input[@value='999 Prüfer']")
    private WebElement functionUserVerify2;
    @FindBy(xpath = "//input[@value='999test']")
    private WebElement functionUserVerify3;
    public void löschenFunctionUser2(String searchUser){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUserVerify2.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + "not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + "not found");
        }

    }
    public void löschenFunctionUser3(String searchUser){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUserVerify3.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + "not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + "not found");
        }

    }
    @FindBy(xpath = "(//i[@data-icon-name='Clear'])[2]")
    private  WebElement clearSearchBox;
    public void clearSearchBox(){
        BrowserUtils.waitFor(3);
        Actions action = new Actions(driver);
        action.click(clearSearchBox).build().perform();
    }

    public void setGultigkeitArea() {
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(gültigkeitArea);
    }

    public boolean getListOfAll(String[] expectedValues) {
        BrowserUtils.waitFor(2);

        for (String expectedValue : expectedValues) {
            boolean found = false;
            for (WebElement option : listOfTimeAssignments) {
                if (option.getText().equals(expectedValue)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public WebElement getUnbeschranktGultig() {
        BrowserUtils.waitFor(2);
        unbeschranktGultig.click();

        return unbeschranktGultig;
    }

    public void setBenutzerDefiniert() {
        BrowserUtils.waitFor(2);

        benutzerDefiniert.click();
    }

    public WebElement getDatePickerControl() {
        return datePickerControl;
    }

    public void setAktuelleWoche() {
        BrowserUtils.waitFor(2);
        aktuelleWoche.click();
    }

    public WebElement btnUbernehmen() {

        return btnUbernehmen;
    }

    public void setAktuellerMonat() {
        BrowserUtils.waitFor(2);
        aktuellerMonat.click();
    }

    public void setNächsteWoche() {
        BrowserUtils.waitFor(2);
        nächsteWoche.click();
    }

    public void setNächsterMonat() {
        BrowserUtils.waitFor(2);
        nächsterMonat.click();
    }

    public WebElement getFunctionUserAddPanel() {

        return functionUserAddPanel;
    }

    public void getChooseEndDatum(String endDatumAuswahlen) {
        chooseEndDatum.sendKeys(endDatumAuswahlen);
        BrowserUtils.waitFor(2);
        Assert.assertTrue(btnUbernehmen().isEnabled());
    }

    public void clickSpeichernButton() {
        BrowserUtils.waitFor(4);
        btnSpeichern.click();
    }

    public WebElement getTotalZuweisung() {
        BrowserUtils.waitFor(4);
        System.out.println(totalZuweisung.getText());
        return totalZuweisung;
    }

    public void clickFunktionenSuchen(String text) {
        BrowserUtils.waitFor(2);
        //clickFunktionenSuchen.click();
        clickFunktionenSuchen.sendKeys("Bechtle Administration");
        BrowserUtils.waitFor(3);
        totalZuweisung.click();
        BrowserUtils.waitFor(2);
        btnUserLöschen.click();
        BrowserUtils.waitFor(2);
        clickFunktionenSuchen.click();
        clearSuchennBox.click();

        clickFunktionenSuchen.sendKeys("999 Prüfer");
        BrowserUtils.waitFor(3);
        totalZuweisung.click();
        BrowserUtils.waitFor(2);
        btnUserLöschen.click();

    }

    public void addNeueGruppen() {
        addNeueGruppen.click();
        BrowserUtils.waitFor(2);
    }

    public void clickGruppenRolle() {
        clickGruppenRolle.click();
        BrowserUtils.waitFor(2);
    }

    public void clickGruppenSuchen(String text) {
        BrowserUtils.waitFor(2);
        clickGruppenSuchen.click();
        clickGruppenSuchen.sendKeys("999test");
        BrowserUtils.waitFor(2);
        totalZuweisung.click();
        BrowserUtils.waitFor(2);
        btnUserLöschen.click();
        BrowserUtils.waitFor(2);
        btnSpeichern.click();
    }

    public void clickFunktionenDelete(String text) {
        BrowserUtils.waitFor(2);
        clickFunktionenSuchen.click();
        clickFunktionenSuchen.sendKeys("220 Prüfer");
        BrowserUtils.waitFor(2);
        totalZuweisung.click();
        BrowserUtils.waitFor(2);
        btnUserLöschen.click();
        BrowserUtils.waitFor(2);
        btnSpeichern.click();
    }
    public void clickBtnUbernehmen(){
        BrowserUtils.waitFor(2);
        btnUbernehmen.click();
    }
}





