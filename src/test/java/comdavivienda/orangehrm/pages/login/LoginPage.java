package comdavivienda.orangehrm.pages.login;

import com.microsoft.playwright.Page;
import comdavivienda.orangehrm.maps.login.LoginMap;

public class LoginPage extends LoginMap {

    public LoginPage(Page page) {
        super(page);
    }
    public void login(String user, String pass){
        FIELD_USER.fill(user);
        FIELD_PASSWORD.fill(pass);
        BUTTON_LOGIN.click();
    }
}
