package frameWork;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider {
	
	//Dp nothing but executing same method multiple times with diff set of data is called Data Provider
	@Test(dataProvider = "getData")
	public void bookingTickets(String src, String dest)
	{
		System.out.println("book Tickets from  "+src+  "to--------->"+dest);
	}
	@DataProvider
	public Object[][] getData()
	{
		Object[][] objArr = new Object[3][2];
		

		objArr[0][0]="Bangalore";
		objArr[0][1]="Goa";
		
		objArr[1][0]="Bangalore";
		objArr[1][1]="pune";
		
		objArr[2][0]="Bangalore";
		objArr[2][1]="mysore";
		
		return objArr;
		
	}

}
