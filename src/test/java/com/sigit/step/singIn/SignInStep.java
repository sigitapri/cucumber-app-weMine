package com.sigit.step.singIn;

import com.sigit.hooks.Hooks;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.signIn.SignInPage;
import utils.PropertyManager;

import java.io.IOException;
import java.util.Properties;

public class SignInStep {

    private final AndroidDriver<AndroidElement> driver;

    public SignInStep() throws IOException {
        super();
        this.driver = Hooks.driver;
    }


    @Given("the user opens the WeMine app")
    public void theUserOpensTheWeMineApp() {


    }

    @And("user input a registered username {string}")
    public void userInputARegisteredUsername(String text) {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.inputUsername(text);
        signinPage.clickButtonNext();
    }

    @And("verify redirect to microsoft login")
    public void verifyRedirectToMicrosoftLogin() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.verifyLogoMicrosfot();
    }

    @And("user logs in with valid microsoft password {string}")
    public void userLogsInWithValidMicrosoftPassword(String text) {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.inputPassword(text);
        signinPage.clickButtonLogin();
    }

    @Then("verify login success")
    public void verifyLoginSuccess() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.verifyIconProfileDisplayed();
    }

    @And("user input unregistered username {string}")
    public void userInputUnregisteredUsername(String text) {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.inputUsername(text);
    }

    @Then("verify display an error message username")
    public void verifyDisplayAnErrorMessageUsername() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.verifyErrorMessageUsernameDisplayed();
    }

    @And("user logs in with invalid microsoft password {string}")
    public void userLogsInWithInvalidMicrosoftPassword(String text) {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.inputPassword(text);
    }

    @Then("verify display an error message password")
    public void verifyDisplayAnErrorMessagePassword() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.verifyWrongPasswordDisplayed();
    }

    @And("verify download master data success")
    public void verifyDownloadMasterDataSuccess() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.verifyMessageDownloadMasterData();
    }

    @Then("verify message promp user to restart after download master data displayed")
    public void verifyMessagePrompUserToRestartAfterDownloadMasterDataDisplayed() {
        SignInPage signinPage = new SignInPage(driver);
        signinPage.verifyMessageRestart();
    }
}
