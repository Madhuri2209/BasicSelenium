package frameWork;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
		public void m1()
		{
			System.out.println("Step1");
			System.out.println("Step2");
			
			Assert.assertEquals("A","A", "Assert is Fail");
			System.out.println("Assert is passed");
			System.out.println("Step4");
			System.out.println("Step5");
		}
		@Test
		public void m2()
		{
			int ExpData=10;
			int ActData=10;
//			String expDAta = "Madhu";
//			String actData = "Madhu";
		//	Assert.assertEquals(actData, expDAta);
			Assert.assertEquals(ActData, ExpData, "Assert is Fail");
			System.out.println("Assert is Pass");
		}
}


