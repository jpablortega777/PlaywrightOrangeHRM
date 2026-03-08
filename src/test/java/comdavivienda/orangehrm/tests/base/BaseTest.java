package comdavivienda.orangehrm.tests.base;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import comdavivienda.orangehrm.config.CustomOptions;
import comdavivienda.orangehrm.pages.directory.DirectoryPage;
import comdavivienda.orangehrm.pages.login.LoginPage;
import comdavivienda.orangehrm.pages.pim.AddEmployeePage;
import comdavivienda.orangehrm.pages.pim.PimPage;
import comdavivienda.orangehrm.utils.ReadExcel;
import org.junit.jupiter.api.BeforeEach;

@UsePlaywright(CustomOptions.class)
public class BaseTest {
    protected LoginPage pageLogin;
    protected PimPage pagePim;
    protected AddEmployeePage pageAddEmployee;
    protected DirectoryPage pageDirectory;
    @BeforeEach
    public void setUp1(Page page) throws Exception {
        pageLogin = new LoginPage(page);
        pagePim = new PimPage(page);
        pageAddEmployee = new AddEmployeePage(page);
        pageDirectory = new DirectoryPage(page);
        page.navigate("/web/index.php/auth/login");

        Object[][] datos = ReadExcel.getTableArray("src/test/java/comdavivienda/orangehrm/data/DataTest.xlsx", "autenticacion");
        String user = datos[0][0].toString();
        String pass = datos[0][1].toString();
        pageLogin.login(user, pass);
       // page.pause();
    }
}
