package Com_Ace_TestCases;

	import org.testng.annotations.Test;

import Com_Ace_PageObject.Ace_CreateAccount;


	public class Tc_001_CreateAccount extends Ace_BaseClass{
		
		public Ace_CreateAccount ca;
		@Test
		public void account() throws InterruptedException {
			ca = new Ace_CreateAccount(driver);
			ca.linksignin();
			Thread.sleep(2000);
			
			ca.linkcreate();
			Thread.sleep(2000);
			ca.setFirstname(rb.getString("FirstName"));
		//	System.out.println("The FirstName is entered");
			log.info("The FirstName entered successfully");
			Thread.sleep(2000);
			ca.setLastname(rb.getString("LastName"));
//			System.out.println("The LastName is entered");
			log.info("The LastName entered successfully");
			Thread.sleep(2000);
			ca.setemail(rb.getString("Email"));
//			System.out.println("The emailAddress is entered");
			log.info("The EmailAddress entered successfully");
			ca.setpass(rb.getString("Password"));
//			System.out.println("The password is entered");
			log.info("password entered successfully");
			ca.setconfirm(rb.getString("ConfirmPassword"));
			log.info("The confirmpassword entered successfully");
			Thread.sleep(5000);
			
			ca.setcapcha("cap");
	        Thread.sleep(5000);
			
			ca.linkcaccount();
			Thread.sleep(3000);
			driver.navigate().back();
			

		}
	}

	
	
