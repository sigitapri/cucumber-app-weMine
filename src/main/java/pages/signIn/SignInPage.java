package pages.signIn;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.base.BasePage;

public class SignInPage extends BasePage {

    @AndroidFindBy(id = "username")
    private MobileElement fieldUsername;

    @AndroidFindBy(id = "password")
    private MobileElement fieldPassword;

    @AndroidFindBy(id = "next")
    private MobileElement buttonNext;

    @AndroidFindBy(id = "loginButton")
    private MobileElement buttonLogin;

    @AndroidFindBy(id = "ms-logo")
    private MobileElement microsoftLogo;

    @AndroidFindBy(id = "profile-icon")
    private MobileElement iconProfile;

    @AndroidFindBy(id = "error-usernameNotFound")
    private MobileElement errorMessageUsernameNotfound;

    @AndroidFindBy(id = "error-wrongPassword")
    private MobileElement errorMessageWrongPassword;

    @AndroidFindBy(id = "success-download-masterdata")
    private MobileElement messageSuccessDownloadMasterdata;

    @AndroidFindBy(id = "promp-restart")
    private MobileElement messageToRestart;


    public SignInPage(AndroidDriver<AndroidElement> driver) {
        super(driver);
    }

    public void inputUsername(String text){
        waitForVisibility(fieldUsername);
        fieldUsername.sendKeys(text);
    }

    public void inputPassword(String text){
        waitForVisibility(fieldPassword);
        fieldPassword.sendKeys(text);
    }

    public void clickButtonNext(){
        waitForVisibility(buttonNext);
        click(buttonNext);
    }

    public void clickButtonLogin(){
        waitForVisibility(buttonLogin);
        click(buttonLogin);
    }


    public void verifyLogoMicrosfot(){
        waitForVisibility(microsoftLogo);
    }

    public void verifyIconProfileDisplayed(){
        waitForVisibility(iconProfile);
    }

    public void verifyErrorMessageUsernameDisplayed(){
        waitForVisibility(errorMessageUsernameNotfound);
    }

    public void verifyWrongPasswordDisplayed(){
        waitForVisibility(errorMessageWrongPassword);
    }

    public void verifyMessageDownloadMasterData(){
        waitForVisibility(messageSuccessDownloadMasterdata);
    }

    public void verifyMessageRestart(){
        waitForVisibility(messageToRestart);
    }

}
