package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class CreateArticle {
WebDriver driver;
	
	public CreateArticle(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}

	public void clickNewArticle() {
		driver.findElement(By.partialLinkText("New Article")).click();	
}
public void ArticleDetails(String title, String desc, String body, String tags)
{
	driver.findElement(By.cssSelector("input[name='title']")).sendKeys(title);
	driver.findElement(By.cssSelector("input[name='description']")).sendKeys(desc);
	driver.findElement(By.cssSelector("textarea[placeholder='Write your article(in markdown)']")).sendKeys(body);
	driver.findElement(By.cssSelector("input[name='tags']")).sendKeys(tags);
	
}

public void publish() {
	driver.findElement(By.xpath("//button[text()='publish Article']")).click();
}
}
