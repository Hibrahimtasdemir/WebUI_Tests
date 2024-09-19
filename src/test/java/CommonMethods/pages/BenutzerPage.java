package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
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
    @FindBy(xpath = "(//div[contains(@class, 'ms-Callout')])[3]")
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
    @FindBy(css = "button[type='button'][role='menuitem'][aria-label='Filter']")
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

    //Btn Bearbeiten
    @FindBy(xpath = "//span[text()='Bearbeiten']")
    private WebElement btnBearbeiten;
    @FindBy(xpath = "//div[text()='220 Lesen']")
    private WebElement btn220Lesen;
    @FindBy(xpath = "//div[text()='220 Mitarbeit']")
    private WebElement btn220Mitarbeit;

    //Btn Funktionen
    @FindBy(xpath = "//button[@name='Funktionen']")
    private WebElement btnFunktionen;
    @FindBy(xpath = "(//button[@aria-label='Bearbeiten'])[3]")
    private WebElement btnEdit;
    @FindBy(xpath = "//div[@aria-haspopup='listbox']")
    private WebElement btnListBox;

    @FindBy(xpath = "//div[contains(@role,'listbox')]/button") //div[@role='listbox']/button
    List<WebElement> btnDropDownList;
    @FindBy(xpath = "(//span[text()='Abbrechen'])[2]")
    private WebElement btnAbbrechen;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[2]") //(//button[@aria-label='Löschen'])[3]
    private WebElement btnLöschen;
    @FindBy(xpath = "//button[@aria-label='Löschen']")
    private WebElement btnUserLöschen;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[4]")
    private WebElement btnGruppenLöschen;
    @FindBy(xpath = "(//span[text()='Abbrechen'])[1]")
    private WebElement btnAbbrechen1;
    @FindBy(xpath = "//span[text()='Verwerfen']")
    private WebElement btnVerwerfen;
    @FindBy(css = ".Toastify")
    private WebElement dialogName;
    @FindBy(xpath = "//span[text() ='Übernehmen']")
    private WebElement btnUbernehmen;
    @FindBy(css = ".ms-Panel-main")
    private WebElement benutzerEditPanel;
    @FindBy(css=".ms-ScrollablePane")
    private WebElement benutzerMainPage;
    @FindBy(xpath = "//button[@data-order='2']") //(//span[contains(@class,'ms-Pivot-text')])[2]")
    private WebElement btnGruppen;
    @FindBy(xpath = "(//button[@data-testid='membershipEditButton'])[1]")
    private WebElement btnEditGruppen;
    @FindBy(xpath = "(//button[@aria-label='Löschen'])[1]")
    private WebElement btnLöschenGruppen;
    @FindBy(xpath = "//button[@data-testid='defaultModulesToggle']")
    //@FindBy(xpath = "//label[text()='Vererbte Moduleinstellungen aktiviert']")
    private WebElement btnSwitchModuleinstellungen;
    @FindBy(xpath = "//button[@data-testid='maverickActivateToggle']")
    private WebElement btnSwitchMaverick;
    @FindBy(xpath = "//span[text()='Module']")
    private WebElement btnModule;
    @FindBy(xpath = "//span[text()='Speichern']")
    private WebElement btnModuleSpeichern;
    @FindBy(css=".ms-ActivityItem-activityText")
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
    ////span[contains(@class,'iDContentTextId')]  //span[text()='Interne ID']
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
    @FindBy(xpath = "(//div[@class='ms-List-cell'])[1]")
    private WebElement clickErsteUserName;
    @FindBy(xpath = "(//span[text()='Bearbeiten'])[2]")
    private WebElement verifyBtnBearbeiten;
    @FindBy(xpath = "//div[contains(@class,'ms-Panel-contentInner contentInner')]")
    private WebElement userInfo;
    @FindBy(xpath = "//div[@id='detailsContainer']")
    private WebElement userMainPage;
    @FindBy(xpath = "(//div[@data-automationid='ColumnsHeaderColumn'])[3]")
    private WebElement elementPageScroll; //div[contains(@class,'ms-DetailsHeader')])[16]
    @FindBy(xpath = "(//div[@data-automationid='ColumnsHeaderColumn'])[5]")
    private WebElement elementPageNewScroll;
    @FindBy(xpath = "//span[text()='Anzeigename']")
    private WebElement clickAnzeigeName;
    @FindBy(xpath = "//input[@aria-haspopup='listbox']")
    private WebElement addUserFunktionenInput;
    @FindBy(xpath = "//div[contains(text(),'999 Lesen')]")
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
    @FindBy(xpath = "//div[text()='105 Aktenplan']")
    private WebElement userNameAdd2Verify;
    @FindBy(xpath = "//div[text()='Bechtle Administration']")
    private WebElement clickOnUser1;
    @FindBy(xpath = "//div[text()='Bechtle Administration']")
    private WebElement userNameAdd1Verify;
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
    @FindBy(xpath = "//div[@data-testid='membershipList']") ////div[@data-testid='membershipList']
    private WebElement totalZuweisung;
    @FindBy(xpath = "//div[text()='999 Lesen']")
    private WebElement addNeueGruppen;
    @FindBy(xpath = "//input[@placeholder='Funktionen durchsuchen']")
    private WebElement btnFunktionenSuchen;
    @FindBy(xpath = "(//i[@data-icon-name='Clear'])[2]")
    private WebElement clearSuchennBox;
    @FindBy(xpath = "//span[contains(text(),'Selim.Durmus')]")////div[@data-automationid='ListCell'
    private WebElement firstCheckBox;
    @FindBy(xpath = "//label[contains(text(),'Vererbte Moduleinstellungen aktiviert')]") //button[@aria-checked='true']
    private WebElement btnModuleTrue;
    @FindBy(xpath = "//label[contains(text(),'Vererbte Moduleinstellungen deaktiviert')]") //button[@aria-checked='false']
    private WebElement btnModuleFalse;

    public void clickButtonAktiveModule() {
        try {
            // İlk olarak, butonun aktif olup olmadığını kontrol edin
            if (isElementDisplayed(btnModuleTrue)) {
                System.out.println("Button is already active. Continuing with other actions.");
            } else {
                // Eğer buton aktif değilse, tıklayın ve değişiklik olmasını bekleyin
                btnModuleFalse.click();
                BrowserUtils.waitFor(driver, btnModuleTrue, 2, "label", "Vererbte Moduleinstellungen deaktiviert");
                System.out.println("Button was not active, now activated. Continuing with other actions.");
            }
        } catch (Exception e) {
            System.out.println("An error occurred while trying to set the button to active. Error: " + e.getMessage());
            // Burada isteğe bağlı olarak hata yönetimi yapılabilir
        }
    }

    private boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /*public void clickButtonAktiveModule() {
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

         */

        /*public void clickButtonAktiveModule() {
            try {
                // Eğer butonun durumu 'false' ise tıklama yap
                if (btnModuleFalse.getAttribute("aria-checked").equals("false")) {
                    btnModuleFalse.click();
                    BrowserUtils.waitFor(driver, btnModuleTrue, 2, "aria-checked", "true");
                    System.out.println("Button is now true. Continuing with other actions.");
                } else {
                    System.out.println("Button is already true. No need to click.");
                }
            } catch (Exception e) {
                System.out.println("An error occurred. Trying again.");
                if (btnModuleFalse.getAttribute("aria-checked").equals("false")) {
                    btnModuleFalse.click();
                    BrowserUtils.waitFor(driver, btnModuleTrue, 2, "aria-checked", "true");
                    System.out.println("Button is now true. Continuing with other actions.");
                }
            }
        }

         */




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
        BrowserUtils.waitFor(5);
        Assert.assertEquals(dialogName.getText(), getTextDialogBox());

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
        BrowserUtils.waitFor(4);
        BrowserUtils.clickWithJS(btnFilter);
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

        BrowserUtils.waitFor(2);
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
        //BrowserUtils.waitFor(2);
        //areaBenutzerPage.click();
        BrowserUtils.waitFor(2);
        clickErsteUserName.click();
        //BrowserUtils.waitFor(3);
        //btnCheckMark.click();
    }

    public void clickBtnBearbeiten() {
        BrowserUtils.waitFor(6);
        btnBearbeiten.click();
    }

    public void clickBtnFunktionen() {
        BrowserUtils.waitFor(2);
        btnFunktionen.click();
    }

    public void clickBtn220Lesen() {
        BrowserUtils.waitFor(2);
        btn220Lesen.click();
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
    public WebElement getBenutzerMainPage(){
        return benutzerMainPage;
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
        BrowserUtils.waitFor(4);
    }

    public void getPopUpMessage() {
        BrowserUtils.waitFor(2);
        System.out.println("Der Benutzer Selim.Durmus " + popUpMessage.getText());
    }

    public WebElement getNotificationPanel() {
        BrowserUtils.waitFor(4);
        System.out.println(notificationPanel.getText());

        return null;
    }

    public boolean getBtnSwitchModuleinstellungen() {
        return btnSwitchModuleinstellungen.isSelected();
    }

    public boolean getbtnSwitchMaverick() {

        return btnSwitchMaverick.isSelected();
    }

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
        BrowserUtils.waitFor(2);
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
        BrowserUtils.waitFor(2);
        addNeueGruppen.click();
    }

    public void sendGruppenDelete() {
        BrowserUtils.waitFor(2);
        gruppenDelete.click();
    }

    public void getLöschenGruppen() {
        BrowserUtils.waitFor(2);
        clickGruppenRolle.click();
        BrowserUtils.waitFor(2);
        löschenGruppen.click();
    }

    public void clickBtnSpeichern() {
        BrowserUtils.waitFor(2);
        btnSpeichern.click();
        BrowserUtils.waitFor(5);

    }

    public void clickLetzteÄnderungMain() {
        BrowserUtils.waitFor(2);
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
        BrowserUtils.waitFor(2);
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
        BrowserUtils.waitFor(2);
        clickAktionen.click();
    }

    public WebElement getVerifyBtnBearbeiten() {
        return verifyBtnBearbeiten;
    }

    public void getUserInfo() {
        BrowserUtils.waitFor(2);
        userInfo.click();
        BrowserUtils.waitFor(2);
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
        BrowserUtils.waitFor(2);
        clickAnzeigeName.click();
    }


    public void getElementAbsteigendSortieren() {
        BrowserUtils.waitFor(2);
        absteigendSortieren.click();
    }

    public void getElementAufsteigendSortieren() {
        BrowserUtils.waitFor(2);
        clickAnzeigeName.click();
        BrowserUtils.waitFor(2);
        aufsteigendSortieren.click();
    }

    public void selectBenutzerFunktionen(String AddUser) {
        BrowserUtils.waitFor(2);
        addUserFunktionenInput.sendKeys(AddUser);
        BrowserUtils.waitForVisibility(functionUser3Verify, 8);
        clickOnUser.click();
        BrowserUtils.waitFor(2);
    }

    public void selectBenutzerGruppen(String AddUser) {
        addUserFunktionenInput.sendKeys(AddUser);
        BrowserUtils.waitForVisibility(userNameGruppenVerify, 8);
        clickOnUser.click();
    }

    public void selectOnFunktionen() {
        BrowserUtils.waitFor(2);
        clickOnFunktionen.click();
        BrowserUtils.waitFor(2);
        btnLöschen.click();
    }

    public void selectOnGruppen() {
        BrowserUtils.waitFor(2);
        clickOnGruppen.click();
        BrowserUtils.waitFor(2);
        btnGruppenLöschen.click();
    }


    public String getClipboardText() {
        return "";
    }

    public void selectMultiBenutzerAdd(String AddUser1, String AddUser2) {
        BrowserUtils.waitFor(2);
        addMultiUserFunktionenInput.sendKeys(AddUser1);
        BrowserUtils.waitForVisibility(userNameAdd1Verify, 6);
        clickOnUser.click();

        BrowserUtils.waitFor(2);
        addMultiUserFunktionenInput.sendKeys(AddUser2);
        BrowserUtils.waitForVisibility(userNameAdd2Verify, 6);
        clickOnUser1.click();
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
        BrowserUtils.waitFor(2);
        chooseEndDatum.sendKeys(endDatumAuswahlen);
        Assert.assertTrue(btnUbernehmen().isEnabled());
    }

    public void clickSpeichernButton() {
        BrowserUtils.waitFor(3);
        btnSpeichern.click();
        BrowserUtils.waitFor(7);
    }



    public void clickFunktionenDelete(String text) {
        BrowserUtils.waitFor(2);
        clickFunktionenSuchen.click();
        BrowserUtils.waitFor(2);
        clickFunktionenSuchen.sendKeys("220 Prüfer");
        BrowserUtils.waitFor(2);
        totalZuweisung.click();
        BrowserUtils.waitFor(2);
        btnUserLöschen.click();
    }
    public void clickBtnUbernehmen(){
        BrowserUtils.waitFor(2);
        btnUbernehmen.click();
    }
    @FindBy(xpath = "//button[@title='Löschen']")
    private WebElement btnLoschenAssignment;

    public void buttonLöschenAssignment(){
        BrowserUtils.waitFor(7);
        Actions action = new Actions(driver);
        action.click(funktionLöschen).build().perform();
    }

    @FindBy(xpath = "//div[text()='105 Aktenplan']")
    private WebElement functionUser1Verify;

    @FindBy(xpath = "//input[@placeholder='Funktionen durchsuchen']")
    private WebElement searchAssignment;

    @FindBy(xpath = "(//button[@aria-label='Clear text'])[2]")
    private WebElement clickCancel;

    public void clickCancel(){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(clickCancel);
    }



    public void löschenFunctionenZuweisung1(String searchUser){
        BrowserUtils.waitFor(4);

        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUser1Verify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + " not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + " not found");
        }

    }

    @FindBy(xpath = "//div[text()='Bechtle Administration']")
    private WebElement functionUser2Verify;

    public void löschenFunctionenZuweisung2(String searchUser){
        BrowserUtils.waitFor(4);

        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUser2Verify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + "not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + "not found");
        }

    }

    @FindBy(xpath = "//div[text()='999 Lesen']")
    private WebElement functionUser3Verify;
    @FindBy(xpath = "//button[@aria-label='Löschen']")
    private WebElement funktionLöschen;

    public void löschenFunctionenZuweisung3(String searchUser){
        BrowserUtils.waitFor(4);

        BrowserUtils.clickWithJS(searchAssignment);
        searchAssignment.sendKeys(searchUser);
        try{
            if(functionUser3Verify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + " not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + " not found");
        }

    }
    @FindBy(xpath = "//div[text()='999test']")
    private WebElement functionUser4Verify;

    @FindBy(xpath = "//input[@placeholder='Gruppen durchsuchen']")
    private WebElement searchGruppenAssignment;

    public void löschenFunctionenZuweisung4(String searchUser){
        BrowserUtils.waitFor(4);

        BrowserUtils.clickWithJS(searchGruppenAssignment);
        searchGruppenAssignment.sendKeys(searchUser);
        try{
            if(functionUser4Verify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + " not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + " not found");
        }

    }
    @FindBy(xpath = "//div[text()='999 Lesen']")
    private WebElement functionUser5Verify;

    public void löschenFunctionenZuweisung5(String searchUser){
        BrowserUtils.waitFor(4);

        BrowserUtils.clickWithJS(searchGruppenAssignment);
        searchGruppenAssignment.sendKeys(searchUser);
        try{
            if(functionUser5Verify.isDisplayed()){
                buttonLöschenAssignment();
            }else{
                System.out.println("Function User " + searchUser + " not found");
            }
        }catch(NoSuchElementException | TimeoutException e){
            System.out.println("Function User " + searchUser + " not found");
        }

    }
}





