package comdavivienda.orangehrm.tests.base;

import com.microsoft.playwright.Page;
import comdavivienda.orangehrm.utils.ReadExcel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

public class RunnerTests extends BaseTest{

    static Stream<Arguments> dataEmployee() throws Exception {
        Object[][] arreglo = ReadExcel.getTableArray("src/test/java/comdavivienda/orangehrm/data/DataTest.xlsx", "dataemployee");
        return Arrays.stream(arreglo)
                .map(Arguments::of);
    }

    @ParameterizedTest
    @MethodSource("dataEmployee")
public void addEmployeeTest(String relativePath,String name, String lastName) {
        pagePim.clickMenuPIM();
        pagePim.clickButtonAddEmployee();
        pageAddEmployee.addEmployee(relativePath,name,lastName);
        pageDirectory.clickMenuDiretory();
        pageDirectory.searchEmployee(name);

}
}
