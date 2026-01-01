package generics;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileLib {
		public String getProperty(String key) throws IOException {
			FileInputStream fis = new FileInputStream("./data/commondata.properties");
			Properties p = new Properties();
			p.load(fis);
			String value = p.getProperty(key);
			return value;
		}
		
		public String getExcelData(String SheetName,int rowindex, int cellindex) throws EncryptedDocumentException, IOException {
			FileInputStream fis = new FileInputStream("./data/testscript.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			String data = wb.getSheet(SheetName).getRow(rowindex).getCell(cellindex).getStringCellValue();
			return data;
		}

		public void writeExcelData(String SheetName,int rowindex, int cellindex, String value) throws EncryptedDocumentException, IOException {
			FileInputStream fis = new FileInputStream("./data/testscript.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			wb.getSheet(SheetName).getRow(rowindex).createCell(cellindex).setCellValue(value);
			FileOutputStream fos = new FileOutputStream("./data/testscript.xlsx");
			wb.write(fos);
			wb.close();
		}

	}
