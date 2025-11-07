package Testpkg;

import org.testng.annotations.Test;

import Basepkg.FbloginBase;
import Pagepkg.FbpagePkg;
import Utilitypkg.ExcelUtility;

public class FbTestPkg extends FbloginBase {
	@Test
	public void verifyLoginWithValidCred ()
	{
		FbpagePkg p1= new FbpagePkg (driver);
	//reading the the data from the excel file by the specified path 
	String xl="C:\\Users\\User\\Downloads";
	String Sheet="Sheet1";
	int rowCount=ExcelUtility.getRowCount(xl, Sheet);
	for(int i=1;i<=rowCount;i++)
	{
		String UserName=ExcelUtility.getCellValue(xl, Sheet,1,0);
		System.out.println("username____"+UserName);
		String pwd=ExcelUtility.getCellValue(xl, Sheet,i,1);
		System.out.println("password____"+pwd);//passing user name and pswd as parameters
		p1.setValues(UserName,pwd);//SUBMITTING THE DATA BY CLICKING ON LOGIN BUTTON
		p1.loginclick();
		
				String expectedurl="https://www.facebook.com/login/?privacy_mutation_token=eyJ0eXBlIjowLCJjcmVhdGlvbl90aW1lIjoxNjIwMzg4MTQ0LCJjYWxsc2l0ZV9pZCI6MzgxMjI5MDc5NTc1OTQ2fQ%3D%3D";
		  String actualurl= driver.getCurrentUrl();
		  
		     if(actualurl.equals(expectedurl))
		     {
		    	System.out.println("pass");
		     }else
		     {
		    	System.out.println("fail");
		     }
           

          
}
}


	}

