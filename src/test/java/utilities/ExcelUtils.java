package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    private static Workbook workbook;
    private static Sheet sheet;

    /**
     * Loads the Excel sheet by name from the given file path.
     */
    public static void loadSheet(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet    = workbook.getSheet(sheetName);
    }

    /**
     * Returns total number of data rows (excluding header row).
     */
    public static int getRowCount() {
        return sheet.getLastRowNum(); // row 0 = header
    }

    /**
     * Returns cell value as String for the given row and column index.
     * Row index starts from 1 (0 = header).
     */
    public static String getCellData(int rowIndex, int colIndex) {
        Row  row  = sheet.getRow(rowIndex);
        Cell cell = row.getCell(colIndex);
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell).trim();
    }

    /**
     * Returns a 2D Object array suitable for TestNG @DataProvider.
     * Each row becomes one test scenario.
     */
    public static Object[][] getTestData(String filePath, String sheetName) throws IOException {
        loadSheet(filePath, sheetName);
        int rowCount = getRowCount();
        int colCount = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rowCount][colCount];
        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = getCellData(i, j);
            }
        }
        return data;
    }

    public static void closeWorkbook() throws IOException {
        if (workbook != null) workbook.close();
    }
}
