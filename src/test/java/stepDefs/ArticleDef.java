package stepDefs;

import org.openqa.selenium.WebDriver;

import Pages.CreateArticle;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class ArticleDef {
	WebDriver driver;
	CreateArticle createArticle;
	
public ArticleDef() {
		

}
	// Login to page
	@Given("User is on login page")
	public void user_is_on_login_page() {  
	}
	@When("User enters credentials")
	public void user_enters_credentials() {
	}
	@Then("User should be on Home page")
	public void user_should_be_on_home_page() {   
	}
	// Create Article
		@When("User enter Enter Article details and Publish")
		public void user_enter_enter_article_details_and_publish() {
		}
		@Then("Article should display on Home page")
		public void article_should_display_on_home_page() {
		}
	// Update Article
	@When("User update an article")
	public void user_update_an_article() {
	}
	@Then("Updated Article should display on Home page")
	public void updated_article_should_display_on_home_page() {
	}
	// Delete Article
	@When("User delete an article")
	public void user_delete_an_article() {
	}
	@Then("Article should not be display on Home page")
	public void article_should_not_be_display_on_home_page() {
	   
	}	
	
}
