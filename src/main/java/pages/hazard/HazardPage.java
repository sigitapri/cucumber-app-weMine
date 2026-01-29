package pages.hazard;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import pages.base.BasePage;

public class HazardPage extends BasePage {

    @AndroidFindBy(id = "icon-homepage")
    private MobileElement homepageIcon;

    @AndroidFindBy(id = "menu-hazard")
    private MobileElement MenuHazard;

    @AndroidFindBy(id = "add-report")
    private MobileElement buttonAddReport;



    @AndroidFindBy(id = "report-name")
    private MobileElement fieldReportName;

    @AndroidFindBy(id = "select-location")
    private MobileElement fieldSelectLocation;

    @AndroidFindBy(id = "select-location-spotA")
    private MobileElement fieldSelectLocation_A;

    @AndroidFindBy(id = "select-sublocation")
    private MobileElement fieldSelectSublocation;

    @AndroidFindBy(id = "select-sublocation-A.1")
    private MobileElement fieldSelectSublocation_A1;

    @AndroidFindBy(id = "select-area")
    private MobileElement fieldSelectArea;

    @AndroidFindBy(id = "select-area-subA.1-A")
    private MobileElement fieldSelectAreaA1A;

    @AndroidFindBy(id = "evidence-cam")
    private MobileElement buttonAttachEvidence;

    @AndroidFindBy(id = "cam-capture")
    private MobileElement buttonCaptureCamera;

    @AndroidFindBy(id = "cam-capture")
    private MobileElement buttonConfirmPhoto;

    @AndroidFindBy(id = "pic-select")
    private MobileElement fieldSelectPIC;

    @AndroidFindBy(id = "pic-select-inspector")
    private MobileElement fieldSelectPIC_inspector;

    @AndroidFindBy(id = "submit-report")
    private MobileElement buttonSubmitReport;

    @AndroidFindBy(id = "report-name")
    private MobileElement lableReportName;

    @AndroidFindBy(id = "reporter-name")
    private MobileElement lableReporter;

    public HazardPage(AndroidDriver<AndroidElement> driver) {
        super(driver);
    }

    public void verifyUserInHomepage(){
        waitForVisibility(homepageIcon);
        waitForVisibility(MenuHazard);
    }

    public void clickMenuHazard(){
        waitForVisibility(MenuHazard);
        click(MenuHazard);
    }

    public void clickButtonCreateReport(){
        waitForVisibility(buttonAddReport);
        click(buttonAddReport);
    }

    public void inputReportName(String text){
        waitForVisibility(fieldReportName);
        fieldReportName.sendKeys(text);
    }

    public void selectLocation(){
        waitForVisibility(fieldSelectLocation);
        click(fieldSelectLocation);
        waitForVisibility(fieldSelectLocation_A);
        click(fieldSelectLocation_A);

    }

    public void selectSublocation(){
        waitForVisibility(fieldSelectSublocation);
        click(fieldSelectSublocation_A1);
        waitForVisibility(fieldSelectSublocation);
        click(fieldSelectSublocation_A1);
    }

    public void selectArea(){
        waitForVisibility(fieldSelectArea);
        click(fieldSelectArea);
        waitForVisibility(fieldSelectAreaA1A);
        click(fieldSelectAreaA1A);
    }

    public void attachEvidence(){
        waitForVisibility(buttonAttachEvidence);
        click(buttonAttachEvidence);
        waitForVisibility(buttonCaptureCamera);
        click(buttonCaptureCamera);
        waitForVisibility(buttonConfirmPhoto);
        click(buttonConfirmPhoto);
    }

    public void selectPIC(){
        waitForVisibility(fieldSelectPIC);
        click(fieldSelectPIC_inspector);
        waitForVisibility(fieldSelectPIC);
        click(fieldSelectPIC_inspector);
    }

    public void clickButtonSubmitReport(){
        waitForVisibility(buttonSubmitReport);
    }

    public String getReportName(){
        return lableReportName.getText();
    }

    public String getReporter(){
        return lableReporter.getText();
    }


}
