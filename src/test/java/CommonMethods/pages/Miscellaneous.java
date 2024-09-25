package CommonMethods.pages;

import CommonMethods.pagefactory.Base;
import CommonMethods.utils.BrowserUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static CommonMethods.pagefactory.Annotations.driver;

public class Miscellaneous extends Base {
    public void openBrowser(String url) {
        driver.get(url);
        BrowserUtils.waitFor(2);
    }

    @FindBy(xpath = "//i[@data-icon-name='Ascending']")
    private WebElement ascendingButton;
    public void getAscendingButton() {
        BrowserUtils.waitFor(2);
        ascendingButton.click();
    }
    @FindBy(xpath = "//i[@data-icon-name='GroupedList']")
    private WebElement navigationButton;
    public void getNavigationButton() {
        BrowserUtils.waitFor(2);
        navigationButton.click();
    }
    @FindBy(css = ".ms-ContextualMenu-list")
    private WebElement browseNavigationPanel;
    public WebElement getBrowseNavigationPanel() {
        BrowserUtils.waitFor(2);
        System.out.println("Navigation panel appears");
        return browseNavigationPanel;
    }

    @FindBy(xpath = "//span[contains(text(),'Bereiche')]")
    private WebElement clickBereiche;

    public void clickBereicheModul(){
        BrowserUtils.waitFor(2);
        clickBereiche.click();
    }

    @FindBy(xpath = "//span[contains(text(),'Alphabetisch')]")
    private WebElement clickAlphabetisch;
    public void clickAlphabetischModul(){
        BrowserUtils.waitFor(2);
        clickAlphabetisch.click();
    }

    @FindBy(xpath = "//li[@role='listitem']")
    private List<WebElement> listOfBereiche;

    public void OrderOfBereiche(){
        // Pause for 2 seconds to ensure elements are loaded
        BrowserUtils.waitFor(2);

        // Initialize an empty list to hold the actual order of elements
        List<String> actualOrder = new ArrayList<>();

        // Iterate through each WebElement in the list and extract its text content
        for (WebElement element : listOfBereiche) {
            actualOrder.add(element.getText());
        }

        // Print the actual order of the elements
        System.out.println("Actual order: " + actualOrder);
    }

    @FindBy (css = ".toggleSizeButton")
    private WebElement toggleSizeButton;

    @FindBy(xpath = "//button[@title='Ausblenden']")
    private WebElement hiddenTextElement;
    @FindBy (xpath = "//i[@data-icon-name='GlobalNavButton']")
    private WebElement globalNavButton;
    @FindBy(xpath = "//button[@title='Anzeigen']")
    private WebElement anzeigenButton;

    public void hoverOverChevronButton(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.moveToElement(toggleSizeButton).perform();

    }
    public void hoverOverChevronButtonClick(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.click(toggleSizeButton).perform();
    }

    public String getToolTipText(){
        return hiddenTextElement.getAttribute("title");
    }
    public void hoverOverHamburgerButton(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.moveToElement(globalNavButton).perform();
    }
    public void hoverOverHamburgerButtonClick(){
        BrowserUtils.waitFor(2);
        Actions actions = new Actions(driver);
        actions.click(globalNavButton).perform();
    }
    public String getAnzeigeText(){
        return anzeigenButton.getAttribute("title");
    }

    @FindBy (xpath = "//i[@data-icon-name='Settings']")
    private WebElement settingsButton;

    public void clickSettingsButton(){
        BrowserUtils.waitFor(2);
        settingsButton.click();
    }

    public WebElement getBrowseSettingsPanel() {
        BrowserUtils.waitFor(2);
        return browseSettingsPanel;
    }

    @FindBy (css = ".ms-Callout-main")
    private WebElement browseSettingsPanel;

    @FindBy(xpath = "//span[text()='Hinzufügen']")
    private WebElement hinzufügenButton;

    public void clickHinzufügenButton(){
        BrowserUtils.waitFor(2);
        hinzufügenButton.click();
    }

    @FindBy(xpath = "//span[text()='Navigationskonfiguration']")
    private WebElement navButton;

    public void clickNavigationButton(){
        BrowserUtils.waitFor(2);
        navButton.click();
    }
    @FindBy(xpath = "//span[text()='Menügruppe hinzufügen']")
    private WebElement menuButton;

    public void clickMenuButton(){
        BrowserUtils.waitFor(2);
        menuButton.click();
    }

    @FindBy(xpath = "(//input[@placeholder='Bitte eingeben'])[1]")
    private WebElement bitteEingebenButton;
    public void clickBitteEingebenButton(){
        BrowserUtils.waitFor(2);
        bitteEingebenButton.sendKeys("TestBereich");
    }

    @FindBy(xpath = "(//i[@data-icon-name='ChevronDown'])[7]")
    private WebElement chevronDownButton;

    public void clickChevronDownButtonForIcon(){
        BrowserUtils.waitFor(2);
        BrowserUtils.clickWithJS(chevronDownButton);
    }

    @FindBy(xpath = "//i[@data-icon-name='WebAppBuilderFragment']")
    private WebElement webAppBuilderFragment;

    public void clickWebAppBuilderFragment(){
        BrowserUtils.waitFor(2);
        webAppBuilderFragment.click();
    }
    @FindBy (xpath = "(//span[text()='Speichern'])[2]")
    private WebElement speichernButton;
    public void clickSpeichernButton(){
        BrowserUtils.waitFor(2);
        speichernButton.click();
    }
    @FindBy(xpath = "(//i[@data-icon-name='Edit'])[4]")
    private WebElement editButton;
    public void clickEditButton(){
        BrowserUtils.waitFor(3);
        editButton.click();
    }

    @FindBy(xpath = "(//i[@data-icon-name='ChevronDown'])[4]")
    private WebElement dropdownSpeichernButton;
    public void clickDropdownSpeichernButton(){
        BrowserUtils.waitFor(3);
        dropdownSpeichernButton.click();
    }
    @FindBy (xpath = "(//span[text()='Speichern'])[2]")
    private WebElement speichernDropdownButton;
    public void clickSpeichernDropdownButton(){
        BrowserUtils.waitFor(3);
        speichernDropdownButton.click();
    }
    @FindBy(xpath = "(//span[text()='Löschen'])[2]")
    private WebElement clickLöschenButton;

    @FindBy(xpath = "(//i[@data-icon-name='Cancel'])[4]")
    private WebElement cancelButton;
    public void clickCancelButton(){
        BrowserUtils.waitFor(4);
        cancelButton.click();
        BrowserUtils.waitFor(4);
        clickLöschenButton.click();

    }
   



    }





