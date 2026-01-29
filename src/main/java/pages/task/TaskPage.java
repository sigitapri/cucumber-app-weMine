package pages.task;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import pages.base.BasePage;

public class TaskPage extends BasePage {

    @AndroidFindBy(id = "icon-homepage")
    private MobileElement homepageIcon;

    @AndroidFindBy(id = "icon-notif")
    private MobileElement iconNotification;

    @AndroidFindBy(xpath = "//*[@content-desc='notif list'][1]")
    private MobileElement listNotif1;

    @AndroidFindBy(id = "report-name")
    private MobileElement reportName;

    @AndroidFindBy(id = "resolution-date")
    private MobileElement pickDate;

    @AndroidFindBy(id = "resolution-date-today")
    private MobileElement pickDate_today;

    @AndroidFindBy(id = "co-obrserve")
    private MobileElement coObserve;

    @AndroidFindBy(id = "add-coObserve")
    private MobileElement buttonAddCoObserve;

    @AndroidFindBy(id = "co-obrserve-1")
    private MobileElement coObserve_1;

    @AndroidFindBy(id = "co-obrserve-2")
    private MobileElement coObserve_2;


    @AndroidFindBy(id = "submit")
    private MobileElement buttonSubmit;

    @AndroidFindBy(xpath = "//*[@content-desc='task status'][1]")
    private MobileElement taskStatus;


    public TaskPage(AndroidDriver<AndroidElement> driver) {
        super(driver);
    }

    public void clickNotification(){
        waitForVisibility(iconNotification);
        click(iconNotification);
    }

    public void clickNewNotification(){
        waitForVisibility(iconNotification);
        click(iconNotification);
    }

    public String getReportName(){
        waitForVisibility(iconNotification);
        return reportName.getText();
    }

    public void selectDateToday(){
        waitForVisibility(pickDate);
        click(pickDate);
        waitForVisibility(pickDate_today);
        click(pickDate_today);
    }

    public void selectCoObserve(){
        waitForVisibility(coObserve);
        click(coObserve_1);
    }

    public void clickButtonSubmit(){
        waitForVisibility(buttonSubmit);
        click(buttonSubmit);
    }

    public String getTaskStatus(){
        waitForVisibility(taskStatus);
        return taskStatus.getText();
    }

}
