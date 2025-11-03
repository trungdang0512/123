package com.auto.test.dashboard;

import com.auto.model.UserModel;
import com.auto.page.dashboard.HomePage;
import com.auto.page.dashboard.LoginPage;
import com.auto.utils.DataProviderFactory;
import io.qameta.allure.Description;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DA_LOGINtests extends DashBoardTestBase{
    private static final Logger log = LogManager.getLogger(DA_LOGINtests.class);
    SoftAssert softAssert = new SoftAssert();
    private LoginPage loginPage = new LoginPage();
    private HomePage homePage = new HomePage();

    @Test(dataProvider = "valid_data_login", dataProviderClass = DataProviderFactory.class)
    @Description("Verify that user can login specific repository successfully via Dashboard login page with correct credentials")
    public void DA_LOGIN_TC001(UserModel user){
        log.info("Login with valid username and password");
        this.loginPage.fillLoginInfo(user);
        log.info("Verify that Dashboard Mainpage appears");
        String actualLoginedUsername = this.homePage.getLoginedUsername();
        softAssert.assertEquals(actualLoginedUsername, user.getUsername());
    }

    @Test(dataProvider = "invalid_data_login", dataProviderClass = DataProviderFactory.class)
    @Description("Verify that user fails to login specific repository successfully via Dashboard login page with incorrect credentials")
    public void DA_LOGIN_TC002(UserModel invalidUser){
        log.info("Login with invalid username and password");
        this.loginPage.fillLoginInfo(invalidUser);
        log.info("Verify that Dashboard Error message \"Username or password is invalid\" appears");
        String actualAlertMessageText = this.loginPage.getAlertMessageText();
        softAssert.assertEquals(actualAlertMessageText,"Username or password is invalid","FAILED");
        this.loginPage.closeAlertMessageBox();
    }

    @Test
    @Description("Verify that the page works correctly for the case when no input entered to Password and Username field")
    public void DA_LOGIN_TC003(){
        log.info("Click Login button without entering data into Username and Password field");
        this.loginPage.clickLoginButton();
        log.info("Verify that Dashboard Error message \"Please enter username\" appears");
        String actualAlertMessageText = this.loginPage.getAlertMessageText();
        softAssert.assertEquals(actualAlertMessageText, "Please enter username","FAILED");
        this.loginPage.closeAlertMessageBox();
    }
}



