package com.sigit.step.hazard;

import com.sigit.hooks.Hooks;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.hu.Ha;
import org.testng.Assert;
import pages.hazard.HazardPage;

import java.io.IOException;

public class HazardStep {

    private final AndroidDriver<AndroidElement> driver;

    public HazardStep() throws IOException {
        super();
        this.driver = Hooks.driver;
    }
    @Given("user on homepage")
    public void userOnHomepage() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.verifyUserInHomepage();
    }

    @And("user open menu hazard")
    public void userOpenMenuHazard() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.clickMenuHazard();
    }

    @And("user button create report")
    public void userButtonCreateReport() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.clickButtonCreateReport();
    }

    @And("user input report name")
    public void userInputReportName() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.inputReportName("Test Report Name");
    }

    @And("user select location")
    public void userSelectLocation() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.selectLocation();
    }

    @And("user select sublocation")
    public void userSelectSublocation() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.selectSublocation();
    }

    @And("user select area")
    public void userSelectArea() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.selectArea();
    }

    @And("user attach evidence")
    public void userAttachEvidence() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.attachEvidence();
    }

    @And("user select PIC")
    public void userSelectPIC() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.selectPIC();
    }

    @And("user submit report")
    public void userSubmitReport() {
        HazardPage hazardPage = new HazardPage(driver);
        hazardPage.clickButtonSubmitReport();
    }

    @Then("verify success create new report")
    public void verifySuccessCreateNewReport() {
        HazardPage hazardPage = new HazardPage(driver);
        Assert.assertEquals(hazardPage.getReportName(), "Test Report Name");
        Assert.assertEquals(hazardPage.getReporter(), "Test Reporter");
    }
}
