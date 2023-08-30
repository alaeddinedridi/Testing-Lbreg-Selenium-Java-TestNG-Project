package dataproviders;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class NetworkDataProvider {
	ExcelReader obj = new ExcelReader();


		
	@DataProvider(name = "wifi24G")
	public Object[][] wifi24GData() {

		// Totals rows count
		int rows = obj.getRowCount("Wifi24G");
		// Total Columns
		int column = obj.getColumnCount("Wifi24G");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("Wifi24G", j, 1),
						obj.getCellData("Wifi24G", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	@DataProvider(name = "wifi5G")
	public Object[][] wifi5GData() {

		// Totals rows count
		int rows = obj.getRowCount("Wifi5G");
		// Total Columns
		int column = obj.getColumnCount("Wifi5G");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("Wifi5G", j, 1),
						obj.getCellData("Wifi5G", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	@DataProvider(name = "wifiGuest")
	public Object[][] wifiGuestData() {

		// Totals rows count
		int rows = obj.getRowCount("WifiGuest");
		// Total Columns
		int column = obj.getColumnCount("WifiGuest");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("WifiGuest", j, 1),
						obj.getCellData("WifiGuest", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}

}