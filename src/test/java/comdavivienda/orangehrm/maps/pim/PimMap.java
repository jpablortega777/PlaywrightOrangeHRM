package comdavivienda.orangehrm.maps.pim;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import comdavivienda.orangehrm.tests.base.BaseTest;

public class PimMap extends BaseTest {
    public final Locator BUTTON_ADD;

    public PimMap(Page page) {
        this.BUTTON_ADD = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName(" Add"));
    }
}
