package comdavivienda.orangehrm.pages.directory;

import com.microsoft.playwright.Page;
import comdavivienda.orangehrm.maps.MenuBarMap;
import comdavivienda.orangehrm.maps.directory.DirectoryMap;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class DirectoryPage extends DirectoryMap {
    private final MenuBarMap menuBar;
    public DirectoryPage(Page page) {
        super(page);
        this.menuBar = new MenuBarMap(page);
    }

    public void clickMenuDiretory() {
        menuBar.LINK_DIRECTORY.click();
    }
    public void searchEmployee(String Name){
        FIELD_NAME_SEARCH.fill(Name);
        AUTOBOX_SEARCH.click();
        BUTTON_SEARCH.click();
        assertThat(TEXT_INFORMATION_NAME).containsText(Name);
    }

}
