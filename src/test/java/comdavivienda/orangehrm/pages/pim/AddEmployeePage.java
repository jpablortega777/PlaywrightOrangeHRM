package comdavivienda.orangehrm.pages.pim;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Page;
import comdavivienda.orangehrm.maps.pim.AddEmployeeMap;

import java.nio.file.Paths;

public class AddEmployeePage extends AddEmployeeMap {
    private final Page page;

    public AddEmployeePage(Page page) {
        super(page);
        this.page = page;
    }

    public void uploadFoto(String relativePath) {
        FileChooser fileChooser = page.waitForFileChooser(() -> {
            INPUT_FILE_IMAGE.click();
        });
        fileChooser.setFiles(Paths.get(relativePath));
    }
    public void addEmployee(String relativePath,String name, String lastName){
        FIELD_FIRSTNAME.fill(name);
        FIELD_LASTNAME.fill(lastName);
        uploadFoto(relativePath);
        BUTTON_SAVE.click();
        SUCCESSFULLY_SAVE.waitFor();

    }
}
