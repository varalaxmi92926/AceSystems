package Com_Ace_PageObject;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Ace_Signin {
	public static WebDriver driver;


	//1) constructor	
	public Ace_Signin(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
	}

	//elements

	@FindBy(xpath="(//a[@href='https://www.acesystems.com/customer/account/login/referer/aHR0cHM6Ly93d3cuYWNlc3lzdGVtcy5jb20v/'])[1]")

	WebElement signin;


	@FindBy(id="email")
	WebElement txtemail;

	@FindBy(xpath="(//input[@id='pass'])[1]")
	WebElement txtpass;

	@FindBy(id="send2")
	WebElement linksignin;


	public void sign(){
		signin.click();
	}

	public void setemail(String email) {
		txtemail.sendKeys(email);
	}

	public void setpassword(String password) {
		txtpass.sendKeys(password);
	}

	public void linksignin() {
		linksignin.click();
	}

}
