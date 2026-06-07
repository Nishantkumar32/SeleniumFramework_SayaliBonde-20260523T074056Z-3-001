package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {
	

	/**
	 *@name readExceldata
	 *
	 *@description read Excel data
	 *@return List<LinkedHashMap<String,String>> 
	 *@param sExcelpath || input data excel path
	 *@param sSheetname || sheet name
	 *@author SayaliBonde
	 * 
	 */
	@SuppressWarnings("resource")
	
	public static List<LinkedHashMap<String,String>> readExceldata(String sExcelpath,String sSheetname) throws IOException{
		String[] headerkey = new String[0];
		String[] value=new String[0];
		LinkedHashMap<String,String> rowdata;
		List<LinkedHashMap<String,String>> datalist = new ArrayList<>();
		
		FileInputStream input= new FileInputStream(sExcelpath);
		Workbook workbook=null;
		if(sExcelpath.contains(".xlsx"))
			workbook=new XSSFWorkbook(input);
		else
			workbook=new HSSFWorkbook(input);
		
		Sheet sheet =workbook.getSheet(sSheetname);
		Iterator<Row> rowiterator= sheet.iterator();
		DataFormatter formatter=new DataFormatter(Locale.US);
		while(rowiterator.hasNext()){
			Boolean header=false;
			value=new String[0];
			Row row=rowiterator.next();
			if(row.getRowNum() ==0)
				header=true;
			
			Iterator<Cell> celliterator= row.cellIterator();
			
			while(celliterator.hasNext())
			{
				Cell cell=celliterator.next();
				if(header && (cell.getCellType()!=cell.CELL_TYPE_BLANK))
				{
					headerkey=Arrays.copyOf(headerkey, headerkey.length+1);
					headerkey[cell.getColumnIndex()]= formatter.formatCellValue(cell);
				}else if((!header) &&(headerkey[cell.getColumnIndex()]!=null))
				{
					value=Arrays.copyOf(value, cell.getColumnIndex()+1);
					if(cell.getCellType()!=Cell.CELL_TYPE_BLANK)
					{
						value[cell.getColumnIndex()]=formatter.formatCellValue(cell);
					}else
					{
						value[cell.getColumnIndex()]=null;

					}
				}
	
			}
			
			if((headerkey.length!=0)&& (value.length!=0))
			{
				rowdata=new LinkedHashMap<String, String>();
				
				for(int i=0;i<headerkey.length;i++)
				{
					if(i<value.length)
					{
						rowdata.put(headerkey[i], value[i]);
					}
					else
					{
						rowdata.put(headerkey[i], null);
					}
				}
				
				datalist.add(rowdata);
			}
		}
		
		workbook.close();
		input.close();
		return datalist;
		
	}

}
