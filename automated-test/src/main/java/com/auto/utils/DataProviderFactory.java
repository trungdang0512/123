package com.auto.utils;

import com.auto.model.UserModel;
import org.testng.annotations.DataProvider;

public class DataProviderFactory {
    @DataProvider(name= "valid_data_login")
    public Object[][] dataLogin(){
        return new Object[][]{
                {new UserModel("administrator", "")},
        };
    }

    @DataProvider(name= "invalid_data_login")
    public Object[][] invalidDataLogin(){
        return new Object[][]{
                {new UserModel("abc", "abc")},
        };
    }
}
