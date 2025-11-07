package Utilitypkg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public static String getCellValue(String xl,String Sheet,int r,int c)
	{
		try
		{
			FileInputStream fi= new FileInputStream(xl);//path
			XSSFWorkbook wb= new XSSFWorkbook(fi);//to get workbook
			XSSFCell cell= wb.getSheet(Sheet).getRow(r).getCell(c);//to get cell details
			if(cell.getCellType()== CellType.STRING) {
				return cell.getStringCellValue();
			}
			else {
				//double v= cell.getNumericCellValue();
			//	int val=(int)v;
			//	return String.valueOf(Val);
				return cell.getRawValue();
			}
	}
		catch(Exception e)
		{
			return "";
		}
}
public static int getRowCount(String xl,String Sheet)
{
	try
	{
		FileInputStream fi= new FileInputStream(xl);//read file
		XSSFWorkbook wb= new XSSFWorkbook(fi);// workbook
		return wb.getSheet(Sheet).getLastRowNum();


	}
	catch (Exception e)
	{
		return 0;
	}
}}