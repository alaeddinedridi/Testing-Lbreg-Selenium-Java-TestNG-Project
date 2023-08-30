package dataproviders;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class FirewallDataProvider {
	ExcelReader obj = new ExcelReader();


		
	@DataProvider(name = "firewall")
	public Object[][] firewallData() {

		// Totals rows count
		int rows = obj.getRowCount("Firewall");
		// Total Columns
		int column = obj.getColumnCount("Firewall");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("Firewall", j, 1),
						obj.getCellData("Firewall", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	
}