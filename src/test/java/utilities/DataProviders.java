package utilities;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginData")
    public String[][] getData() throws IOException {

        String path = System.getProperty("user.dir") + "\\src\\testData\\opencart_logindata.xlsx";

        ExcelUtility xlutil = new ExcelUtility(path);

        int totalrows = xlutil.getRowCount("Sheet1");
        int totalcols = 3;   // username, password, res

        List<String[]> rows = new ArrayList<>();

        for (int i = 1; i <= totalrows; i++) {          // row 0 is the header
            String[] row = new String[totalcols];
            boolean blank = true;

            for (int j = 0; j < totalcols; j++) {
                row[j] = xlutil.getCellData("Sheet1", i, j);
                if (row[j] != null && !row[j].trim().isEmpty()) {
                    blank = false;
                }
            }

            if (!blank) {                                // skip empty rows
                rows.add(row);
            }
        }
        return rows.toArray(new String[0][]);
    }
}
