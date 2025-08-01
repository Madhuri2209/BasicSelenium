package frameWork;

import org.testng.annotations.Test;

public class Sample2 {
	
	@Test(priority=1)
	public void createProduct()
	{
		System.out.println("Product Created");
	}
    @Test(priority=-1)
	public void modifiedProduct()
	{
		System.out.println("Product Modified");
	}
    @Test(priority=0)
	public void deleteProduct()
	{
		System.out.println("Product Deleted");
	}
}
