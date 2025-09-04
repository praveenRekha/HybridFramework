package utilitities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

public class Base {
	public  WebDriver driver;
	
	public WebDriver browserSetup(String browserName) throws InterruptedException {
		
		if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if(browserName.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		return driver;
	}
	
	public String randomName() {
		String randomString = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        
        return randomString;
	}
	public void commonLogin(String userName,String password) throws InterruptedException {
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(userName);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(1000);

	}
	@DataProvider(name="data")
	public String[][] exccelData() throws Exception {
		File file=new File("./src/test/resources/Data/Book 8.xlsx");
		FileInputStream fis=new FileInputStream(file);
		XSSFWorkbook book=new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Invaliddata");
		int rows=sheet.getLastRowNum();
		int cols=sheet.getRow(0).getLastCellNum();
		String[][]data=new String[rows][cols];
		for(int r=1;r<=rows;r++) {
			for(int c=0;c<cols;c++) {
				DataFormatter df=new DataFormatter();
				data[r-1][c]=df.formatCellValue(sheet.getRow(r).getCell(c));
			}
		}
		book.close();
		fis.close();
		return data;
	}
	public static String takeScrenShot(WebDriver driver,String testname) throws IOException {
		
		TakesScreenshot screenshot=(TakesScreenshot)driver;
		File src=screenshot.getScreenshotAs(OutputType.FILE);
		String destination =System.getProperty("user.dir")+"//Screenshot//screenshotof "+testname+".jpg";
		
		FileUtils.copyFile(src,new File(destination));
		
		return destination;
	}
}
