package com.auto.page.dashboard;

import com.logigear.element.Element;

public class HomePage extends BasePage{
    private final Element usersMenu = new Element("//a[@href=\"#Welcome\"]");
    private final Element usersMenuLogout = new Element("//a[@href=\"logout.do\"]");


    public String getLoginedUsername(){
        return this.usersMenu.getText();
    }

    public void logout(){
        this.usersMenu.hover();
        this.usersMenuLogout.click();
    }
}
