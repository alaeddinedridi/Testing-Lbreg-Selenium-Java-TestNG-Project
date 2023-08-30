package dataproviders;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class VPNDataProvider {
	ExcelReader obj = new ExcelReader();


	
	@DataProvider(name = "nomadeVPN")
	public Object[][] getCredentials() {
		// Totals rows count
		int rows = obj.getRowCount("NomadeVPN");
		// Total Columns
		int column = obj.getColumnCount("NomadeVPN");
		int actRows = rows - 1;

		Object[][] data = new Object[actRows][column];

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < column; j++) {
				data[i][j] = obj.getCellData("NomadeVPN", j, i + 2);
			}
		}
		return data;
	}
		
	
	
	@DataProvider(name = "siteVPN")
	public Object[][] siteVPNData() {

		// Totals rows count
		int rows = obj.getRowCount("SiteVPN");
		// Total Columns
		int column = obj.getColumnCount("SiteVPN");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("SiteVPN", j, 1),
						obj.getCellData("SiteVPN", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	

}