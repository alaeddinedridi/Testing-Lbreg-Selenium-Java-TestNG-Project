package dataproviders;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class NetworkDataProvider {
	ExcelReader obj = new ExcelReader();


		
	@DataProvider(name = "DHCPProvider")
	public Object[][] DHCPData() {

		// Totals rows count
		int rows = obj.getRowCount("DHCP");
		// Total Columns
		int column = obj.getColumnCount("DHCP");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("DHCP", j, 1),
						obj.getCellData("DHCP", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	@DataProvider(name = "dynDNS")
	public Object[][] dynDNSData() {

		// Totals rows count
		int rows = obj.getRowCount("DynDNS");
		// Total Columns
		int column = obj.getColumnCount("DynDNS");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("DynDNS", j, 1),
						obj.getCellData("DynDNS", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	
	
	@DataProvider(name = "NPATProvider")
	public Object[][] NPATData() {

		// Totals rows count
		int rows = obj.getRowCount("NPAT");
		// Total Columns
		int column = obj.getColumnCount("NPAT");
		int actRows = rows - 1;
		//Created an object of array to store data
		Object[][] data = new Object[actRows][1];
		
		for (int i = 0; i < actRows; i++) {
			Map<String, String> hashMap = new HashMap<String, String>();
			for (int j = 0; j < column; j++) {
				hashMap.put(obj.getCellData("NPAT", j, 1),
						obj.getCellData("NPAT", j, i + 2));
			}
			data[i][0]=hashMap;
		}
		return data;
	}
	

	@DataProvider(name = "NTPProvider")
	public Object[][] NTPData() {
		// Totals rows count
		int rows = obj.getRowCount("NTP");
		// Total Columns
		int column = obj.getColumnCount("NTP");
		int actRows = rows - 1;

		Object[][] data = new Object[actRows][column];

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < column; j++) {
				data[i][j] = obj.getCellData("NTP", j, i + 2);
			}
		}
		return data;
	}
	
	
	@DataProvider(name = "DMZProvider")
	public Object[][] getCredentials() {
		// Totals rows count
		int rows = obj.getRowCount("DMZ");
		// Total Columns
		int column = obj.getColumnCount("DMZ");
		int actRows = rows - 1;

		Object[][] data = new Object[actRows][column];

		for (int i = 0; i < actRows; i++) {
			for (int j = 0; j < column; j++) {
				data[i][j] = obj.getCellData("DMZ", j, i + 2);
			}
		}
		return data;
	}
	
}