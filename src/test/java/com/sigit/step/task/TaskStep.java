package com.sigit.step.task;

import com.sigit.hooks.Hooks;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.task.TaskPage;

import java.io.IOException;

public class TaskStep {

    private final AndroidDriver<AndroidElement> driver;

    public TaskStep() throws IOException {
        super();
        this.driver = Hooks.driver;
    }
    @When("user tap icon notification")
    public void userTapIconNotification() {
        TaskPage taskPage = new TaskPage(driver);
        taskPage.clickNotification();
    }

    @And("user tap new report notification assigned")
    public void userTapNewReportNotificationAssigned() {
        TaskPage taskPage = new TaskPage(driver);
        taskPage.clickNewNotification();
    }

    @And("verify redirect to follow up task form")
    public void verifyRedirectToFollowUpTaskForm() {
        TaskPage taskPage = new TaskPage(driver);
        Assert.assertEquals(taskPage.getReportName(), "Test Report Name");
    }


    @And("user select resolution date")
    public void userSelectResolutionDate() {
        TaskPage taskPage = new TaskPage(driver);
        taskPage.selectDateToday();
    }

    @And("user select co obrserve")
    public void userSelectCoObrserve() {
        TaskPage taskPage = new TaskPage(driver);
        taskPage.selectCoObserve();
    }

    @And("user tap button submit")
    public void userTapButtonSubmit() {
        TaskPage taskPage = new TaskPage(driver);
        taskPage.clickButtonSubmit();
    }

    @Then("verify new report success validated")
    public void verifyNewReportSuccessValidated() {
        TaskPage taskPage = new TaskPage(driver);
        Assert.assertEquals(taskPage.getTaskStatus(), "Up to date");
    }
}
