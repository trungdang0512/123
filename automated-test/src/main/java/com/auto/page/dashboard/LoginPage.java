package com.auto.page.dashboard;

import com.auto.model.UserModel;
import com.logigear.Modal;
import com.logigear.element.Element;
import com.logigear.statics.Selaium;

public class LoginPage extends BasePage{
    private final Element repositoryDropBox = new Element("//select[@id='repository']");
    private final Element usernameTextBox = new Element("//input[@id='username']");
    private final Element passwordTextBox = new Element("//input[@id='password']");
    private final Element loginButton = new Element("//div[@class='btn-login']");

    public void clickLoginButton(){
        this.loginButton.click();
    }

    public void fillLoginInfo(UserModel user){
        this.repositoryDropBox.click();
        this.repositoryDropBox.select(0);
        this.usernameTextBox.enter(user.getUsername());
        this.passwordTextBox.enter(user.getPassword());
        this.clickLoginButton();
    }

    public String getAlertMessageText(){
        Modal modal = new Modal(Selaium.driverContainer().driver());
        return modal.getAlertText();

    }

    public void closeAlertMessageBox(){
        Modal modal = new Modal(Selaium.driverContainer().driver());
        modal.confirm();
    }


}
