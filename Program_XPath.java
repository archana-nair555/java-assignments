package weeklyAssignment_XPath;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_XPath {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.engineerdiaries.com/selenium");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		// 1) Employee ID   Name   Department   Report ID
		List<WebElement> headers = driver.findElements(By.xpath("(//table//tr)[1]/th"));
		for (WebElement header : headers) {
			System.out.print(header.getText() + " ");
		}
		System.out.println();

		// 2) 501 502 503 504 505 506 507 508 509 510
		List<WebElement> reportIds = driver.findElements(By.xpath("(//table)[1]//tr/td[4]"));
		for (WebElement id : reportIds) {
			System.out.print(id.getText() + " ");
		}
		System.out.println();

		// 3) EMP105   Arjun Desai   Finance   505
		WebElement emp105 = driver.findElement(By.xpath("(//table//tr)[6]"));
		System.out.println(emp105.getText());

		// 4) EMP101 EMP102 EMP103 EMP104.....EMP110
				List<WebElement> empIds = driver.findElements(By.xpath("(//table)[1]//tr/td[1]"));
				for (WebElement emp : empIds) {
					System.out.print(emp.getText() + " ");
				}
				System.out.println();

		// 5) Engineering Marketing Sales Human Resources Finances
		List<WebElement> depts = driver.findElements(By.xpath("(//table)[1]//tr/td[3]"));
		for (int i = 0; i < depts.size(); i++) {
			String current = depts.get(i).getText();
			boolean alreadyPrinted = false;
			for (int j = 0; j < i; j++) {
				if (depts.get(j).getText().equals(current)) {
					alreadyPrinted = true;
					break;
				}
			}
			if (!alreadyPrinted) {
				System.out.print(current + " ");
			}
		}

		driver.quit();
	}
}