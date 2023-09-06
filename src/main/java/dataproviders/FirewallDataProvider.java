package dataproviders;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class FirewallDataProvider {
	ExcelReader obj = new ExcelReader();


	
		
	@DataProvider(name = "firewallRules")
	public Object[][] firewallData() {

		// Totals rows count
		int rows = obj.getRowCount("FirewallRules");
		// Total Columns
		int column = obj.getColumnCount("FirewallRules");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("FirewallRules", j, 1),
						obj.getCellData("FirewallRules", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	
	@DataProvider(name = "firewallLevel")
	public Object[][] getCredentials() {
		// Totals rows count
		int rows = obj.getRowCount("FirewallLevel");
		// Total Columns
		int column = obj.getColumnCount("FirewallLevel");
		int actRows = rows - 1;

		Object[][] data = new Object[actRows][column];

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < column; j++) {
				data[i][j] = obj.getCellData("FirewallLevel", j, i + 2);
			}
		}
		return data;
	}
	
	
}