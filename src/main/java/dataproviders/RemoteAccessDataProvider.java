package dataproviders;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class RemoteAccessDataProvider {
	ExcelReader obj = new ExcelReader();


		
	@DataProvider(name = "remoteAccess")
	public Object[][] remoteAccessData() {

		// Totals rows count
		int rows = obj.getRowCount("RemoteAccess");
		// Total Columns
		int column = obj.getColumnCount("RemoteAccess");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("RemoteAccess", j, 1),
						obj.getCellData("RemoteAccess", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	

}