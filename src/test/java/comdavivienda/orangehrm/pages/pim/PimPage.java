package comdavivienda.orangehrm.pages.pim;

import com.microsoft.playwright.Page;
import comdavivienda.orangehrm.maps.MenuBarMap;
import comdavivienda.orangehrm.maps.pim.PimMap;

public class PimPage extends PimMap {

    private final MenuBarMap menuBar;

    public PimPage(Page page) {
        super(page);
        this.menuBar = new MenuBarMap(page);
    }

    public void clickMenuPIM() {
        menuBar.LINK_PIM.click();
    }

    public void clickButtonAddEmployee(){
        BUTTON_ADD.click();
    }


}
