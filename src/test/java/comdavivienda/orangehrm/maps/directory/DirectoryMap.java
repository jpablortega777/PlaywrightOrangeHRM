package comdavivienda.orangehrm.maps.directory;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import comdavivienda.orangehrm.tests.base.BaseTest;

public class DirectoryMap extends BaseTest {

    public final Locator FIELD_NAME_SEARCH;
    public final Locator AUTOBOX_SEARCH;
    public final Locator TEXT_INFORMATION_NAME;
    public final Locator BUTTON_SEARCH;

    public DirectoryMap(Page page) {
        this.FIELD_NAME_SEARCH = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Type for hints..."));
        this.AUTOBOX_SEARCH = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Issac Newton")).first();
        this.TEXT_INFORMATION_NAME = page.getByRole(AriaRole.PARAGRAPH).nth(1);
        this.BUTTON_SEARCH = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
    }

    //Type for hints...
    //getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Issac Newton"))
    //page.getByRole(AriaRole.PARAGRAPH).nth(1)
}
