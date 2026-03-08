package comdavivienda.orangehrm.maps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import comdavivienda.orangehrm.tests.base.BaseTest;

public class MenuBarMap extends BaseTest {
    public final Locator LINK_PIM;
    public final Locator LINK_DIRECTORY;

    public MenuBarMap(Page page) {
        this.LINK_PIM = page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("PIM"));
        this.LINK_DIRECTORY = page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Directory"));
    }
}
