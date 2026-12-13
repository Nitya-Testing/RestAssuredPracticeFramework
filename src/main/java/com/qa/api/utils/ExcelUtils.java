package com.qa.api.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

	private static final String TESTDATA_FILE = "./src/test/resources/testdata/TestData.xlsx";

	public static Object[][] readData(String sheetName) {

		Object[][] data = null;

		try (FileInputStream fis = new FileInputStream(TESTDATA_FILE)) {
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sheet = wb.getSheet(sheetName);
			int rowCount = sheet.getLastRowNum();
			int cellCount = sheet.getRow(0).getLastCellNum();

			data = new Object[rowCount][cellCount];

			for (int row = 0; row < rowCount; row++) {
				for (int col = 0; col < cellCount; col++) {
					data[row][col] = sheet.getRow(row + 1).getCell(col).getStringCellValue();
				}
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (InvalidFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return data;
	}

}
