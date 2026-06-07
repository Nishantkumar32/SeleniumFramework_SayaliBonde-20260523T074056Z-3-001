package synechron.OrangeApp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import ConfigUtil.ConfigRead;
import Pageframework.BaseTest;
import Reports.LogListner;
import Utility.Excel;
import synechron.OrangeHRMApp.HRMPage;

@Listeners(Reports.MethodListners.class)
public class OrangeAppWorkflow extends BaseTest {
	
	HRMPage hRMPage;
	static HashMap<String,String> config;
	LogListner logListner= new LogListner(this.getClass().getSimpleName());
	
	
	@BeforeMethod
	public void setUp() {
		 hRMPage= new HRMPage();
		 config= ConfigRead.builddefaultConfiguration();
		
	}
	
	@DataProvider (name="Inputdata")
	public Object[][] getdata () throws IOException{
		
		List<LinkedHashMap<String,String>> RbyRData = Excel.readExceldata(".//TestData//TestData.xlsx", "Data");
		Object[][] dataRbyR= new Object[RbyRData.size()][1];
		for(int i=0;i<RbyRData.size();i++) {
			dataRbyR[i][0]= RbyRData.get(i);
		}
		
		return dataRbyR;
	}
	
	@Test(dataProvider="Inputdata",priority=0)
	public void loginTest(LinkedHashMap<String,String> data) {
		
		logListner.logger.info("Enter Username as "+data.get("Username"));
		hRMPage.enterUserID(data.get("Username"));
		logListner.logger.info("Enter Password");
		hRMPage.enterPassword(config.get("env.password"));
		logListner.logger.info("Click on Login button");
		hRMPage.login();
	}
	
	
}
