package frameWork;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class Sample3 {
	
	@Ignore
	@Test
	public void createProduct()
	{
		System.out.println("Product Created");
	}
	
	@Test(enabled = false)
	public void modifiedProduct()
	{
		System.out.println("Product Modified");
	}
   
	@Test
	public void deleteProduct()
	{
		System.out.println("Product Deleted");
	}
}


