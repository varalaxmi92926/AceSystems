package Com_Ace_TestCases;



	import org.testng.annotations.Test;

import Com_Ace_PageObject.Ace_CreateAccount;
import Com_Ace_PageObject.Ace_Signin;


	public class Tc_002_SigninFuntionality extends Tc_001_CreateAccount{
		
		public Ace_Signin ss;
		@Test
		public void signinmethod() throws InterruptedException {
			ss = new Ace_Signin(driver);
			ss.sign();
			ss.setemail(rb.getString("Email"));
//			System.out.println("TheAddress is entered");
			log.info("The EmailAddress entered successfully");
			ss.setpassword(rb.getString("Password"));
//			System.out.println("The City is entered");
			log.info("password entered successfully");
		
			ss.linksignin();
			
		}

}
