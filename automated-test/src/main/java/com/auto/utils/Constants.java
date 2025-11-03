package com.auto.utils;

import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

public class Constants {
    public static final String DASHBOARD = "http://localhost/TADashboard/login.jsp";
    public static WebDriver WEBDRIVER;


    public static final Map<String, String> ConfigFiles = new HashMap<>();
    public static final String ENV_ALLURE_FILE = "allure-results/environment.properties";
    public static final String ACCOUNT = "account";


    static {
        ConfigFiles.put(ACCOUNT, "src/test/resources/data/accounts.json");
    }
}
