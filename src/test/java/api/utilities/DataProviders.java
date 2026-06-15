package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
    @DataProvider(name="Data")
    public String[][] getAllData() throws IOException{
    	String path= System.getProperty("user.dir")+"//TestData//TestData.xlsx";
    	
    	XLUtilityfile xl= new XLUtilityfile(path);
    	int rowNum=xl.getRowCount("VRS");
    	int colCount=xl.getCellCount("VRS", rowNum);
    	
    	String apidata[][]=new String[rowNum][colCount];
    	for (int i = 1; i <=rowNum; i++) {
    		for (int j = 0; j <colCount; j++) {
    			apidata[i-1][j]=xl.getCellData("VRS", i, j);				
			}			
		}	
    	return apidata;
    	
    	//System.out.println(Arrays.deepToString(apidata));
    }
    @DataProvider(name="UpdatedData")
    public String[][] getAllUpdatedData() throws IOException{
    	String path= System.getProperty("user.dir")+"//TestData//TestData.xlsx";
    	
    	XLUtilityfile xl= new XLUtilityfile(path);
    	int rowNum=xl.getRowCount("VRS2");
    	int colCount=xl.getCellCount("VRS2", rowNum);
    	
    	String apidata[][]=new String[rowNum][colCount];
    	for (int i = 1; i <=rowNum; i++) {
    		for (int j = 0; j <colCount; j++) {
    			apidata[i-1][j]=xl.getCellData("VRS2", i, j);				
			}			
		}	
    	return apidata;
    	
    	
    }
    
    @DataProvider(name="UserName")
    public String[] getUserName() throws IOException {
            String path= System.getProperty("user.dir")+"//TestData//TestData.xlsx";
    	
    	XLUtilityfile xl= new XLUtilityfile(path);
    	int rowNum=xl.getRowCount("VRS");
    	String apidata[]=new String[rowNum];
    	for (int i = 1; i <=rowNum; i++) {
    		apidata[i-1]=xl.getCellData("VRS", i, 1);			
		}
    	return apidata;
    	//System.out.println(Arrays.toString(apidata));
    }
	
}
