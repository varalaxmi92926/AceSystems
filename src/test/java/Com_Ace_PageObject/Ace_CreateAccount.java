package Com_Ace_PageObject;


	import java.util.Scanner;

import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

		public class Ace_CreateAccount {
		public static WebDriver driver;
		
		
		//1) constructor	
		public Ace_CreateAccount(WebDriver dr) {
			this.driver=dr;
			PageFactory.initElements(dr, this);
		}
		
		//elements
		@FindBy(xpath="(//a[@href='https://www.acesystems.com/customer/account/login/referer/aHR0cHM6Ly93d3cuYWNlc3lzdGVtcy5jb20v/'])[1]")
		WebElement linksignin;
		
		@FindBy(xpath="//a[@class='action create primary']")

		WebElement linkcreateAccount;
		
		@FindBy(id="firstname")
		WebElement txtfirstname;
		

		@FindBy(id="lastname")
		WebElement txtLastname;
		
		@FindBy(id="email_address")
		WebElement txtAddress;
		
		@FindBy(xpath="//input[@id='password']")
		WebElement txtpass;
		
		@FindBy(id="password-confirmation")
		WebElement txtcpass;
		
		@FindBy(xpath="//input[@id='captcha_user_create']")
		WebElement txtcapcha;
		
		
		@FindBy(xpath="//button[@class='action submit primary']")
		WebElement btncreate;
		
		
		
		//actions
		
		public void linksignin() {
        linksignin.click();
		}
		
		public void linkcreate() {

			linkcreateAccount.click();
		}
		public void setFirstname(String Fname) {
			txtfirstname.sendKeys(Fname);
		}
		
		public void setLastname(String Lname) {
			txtLastname.sendKeys(Lname);
		}
		
		public void setemail(String Address) {
			txtAddress.sendKeys(Address);
		}
		
		public void setpass(String pass) {
			txtpass.sendKeys(pass);
		}
		
		public void setconfirm(String cpass) {
			txtcpass.sendKeys(cpass);
		}
		
		public void setcapcha(String cap) {
			Scanner sc=new Scanner(System.in);
			System.out.println("please enter the captcha");
			String cap1=sc.next();
		}
		public void linkcaccount() {
			btncreate .click();
			}
		}
		
		
