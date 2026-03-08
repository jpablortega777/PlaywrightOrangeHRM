package comdavivienda.orangehrm.maps.pim;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import comdavivienda.orangehrm.tests.base.BaseTest;

import java.nio.file.Paths;

public class AddEmployeeMap extends BaseTest {

    public final Locator FIELD_FIRSTNAME;
    public final Locator FIELD_LASTNAME;
    public final Locator INPUT_FILE_IMAGE;
    public final Locator BUTTON_SAVE;
    public final Locator SUCCESSFULLY_SAVE;

    public AddEmployeeMap(Page page) {

        this.FIELD_FIRSTNAME = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("First Name"));
        this.FIELD_LASTNAME = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Last Name"));
        this.INPUT_FILE_IMAGE = page.getByRole(AriaRole.BUTTON).nth(4);
        this.BUTTON_SAVE = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Save"));
        this.SUCCESSFULLY_SAVE = page.getByText("Successfully Saved");
    }



}
