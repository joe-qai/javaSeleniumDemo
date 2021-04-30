package com.java.selenium.utils;

import java.io.FileInputStream;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * 
 * TODO:读取excel表单内容
 *
 * @author Joe-Tester
 * @time 2021年4月30日
 * @file ExcelUtility.java
 */
public class ExcelUtility {

	private static XSSFWorkbook ExcelWBook;
	private static XSSFSheet ExcelWSheet;

	/**
	 * 设置读取excel文件路径、sheet名称
	 * 
	 * @param path
	 * @param sheetName
	 * @throws Exception
	 */
	public static void setExcelFile(String path, String sheetName)
			throws Exception {
		try {
			FileInputStream ExcelFile = new FileInputStream(path);

			ExcelWBook = new XSSFWorkbook(ExcelFile);
			ExcelWSheet = ExcelWBook.getSheet(sheetName);
		} catch (Exception e) {
			throw (e);
		}
	}

	/**
	 * 获取表单内容，传入读取区间，
	 * 
	 * @param tableName
	 * @return
	 */
	public static String[][] getTestData(String tableName) {
		String[][] testData = null;

		try {
			DataFormatter formatter = new DataFormatter();
			XSSFCell[] boundaryCells = findCells(tableName);
			XSSFCell startCell = boundaryCells[0];
			XSSFCell endCell = boundaryCells[1];

			int startRow = startCell.getRowIndex() + 1;
			int endRow = endCell.getRowIndex() - 1;
			int startCol = startCell.getColumnIndex() + 1;
			int endCol = endCell.getColumnIndex() - 1;

			testData = new String[endRow - startRow + 1][endCol - startCol + 1];

			for (int i = startRow; i < endRow + 1; i++) {
				for (int j = startCol; j < endCol + 1; j++) {
					// testData[i-startRow][j-startCol] =
					// ExcelWSheet.getRow(i).getCell(j).getStringCellValue();
					Cell cell = ExcelWSheet.getRow(i).getCell(j);
					testData[i - startRow][j - startCol] = formatter
							.formatCellValue(cell);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return testData;
	}

	/**
	 * 查找表单标识
	 * 
	 * @param tableName
	 * @return
	 */
	public static XSSFCell[] findCells(String tableName) {
		DataFormatter formatter = new DataFormatter();
		String pos = "begin";
		XSSFCell[] cells = new XSSFCell[2];

		for (Row row : ExcelWSheet) {
			for (Cell cell : row) {
				// if (tableName.equals(cell.getStringCellValue())) {
				if (tableName.equals(formatter.formatCellValue(cell))) {
					if (pos.equalsIgnoreCase("begin")) {
						cells[0] = (XSSFCell) cell;
						pos = "end";
					} else {
						cells[1] = (XSSFCell) cell;
					}
				}
			}
		}
		return cells;
	}

	
	public static void main(String[] args) {
		try {
			ExcelUtility.setExcelFile(System.getProperty("user.dir")
					+ "\\src\\test\\resources\\ExcelData.xlsx", "LoginTests");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Object[][] ts = ExcelUtility.getTestData("Invalid_Login");

		// 打印二维数组
		for (int i = 0; i < ts.length; i++) {
			System.out.println(Arrays.toString(ts[i]));
		}
	}
}