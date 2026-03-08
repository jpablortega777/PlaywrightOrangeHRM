package comdavivienda.orangehrm.maps.login;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import comdavivienda.orangehrm.tests.base.BaseTest;

public class LoginMap extends BaseTest {
    public final Locator FIELD_USER;
    public final Locator FIELD_PASSWORD;
    public final Locator BUTTON_LOGIN;

    public LoginMap(Page page) {
        this.FIELD_USER = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Username"));
        this.FIELD_PASSWORD = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Password"));
        this.BUTTON_LOGIN = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Login"));

    }
}
