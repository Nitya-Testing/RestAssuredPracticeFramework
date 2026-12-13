package com.qa.api.utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class CsvUtils {
	
	private static final String CSV_FILE_PATH = "./src/test/resources/testdata/";
	private static List<String[]> rows;
	
	public static Object[][] csvData(String csvFileName){
		String csvFileFullPath = CSV_FILE_PATH + csvFileName + ".csv";
		
		CSVReader csvReader;
		
		try {
			csvReader = new CSVReader(new FileReader(csvFileFullPath));
			rows = csvReader.readAll();
			csvReader.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (CsvException e) {
			e.printStackTrace();
		}
		
		Object[][] data = new Object[rows.size()][];
		
		for(int i=0;i<rows.size();i++) {
			data[i] = rows.get(i);
		}
		return data;
	}
}
