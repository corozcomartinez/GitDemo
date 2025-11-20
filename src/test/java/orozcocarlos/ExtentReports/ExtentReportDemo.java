package orozcocarlos.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {
	
	ExtentReports extent;
	
	//vamos a ver como hacer extent reports
	@BeforeTest
	public void config() {
		//extent reports tiene dos clases: ExtentReports y ExtentSparkReporter
		String path = System.getProperty("user.dir")+ "\\reports\\index.html";
		//esta se encarga de crear el html file de los reportes y hacer unas configuracions
		ExtentSparkReporter reporter = new ExtentSparkReporter(path); 
		//cambiarle el nombre a nuestro reporte
		reporter.config().setReportName("Web Automation Results");
		//cambiar el nombre del titulo de la pagina de reporte
		reporter.config().setDocumentTitle("Test Results");
		
		//esta es la clase que se va a encargar se unir todo lo del reporter y la ejecucion
		extent = new ExtentReports();
		//ahora le agregamos el reporte de spark, extent se encargar de crear y consolodar la eecucion de tus test en el reporte
		extent.attachReporter(reporter);
		//dar el nombre del tester
		extent.setSystemInfo("Tester", "Rizzo");
		
		
	}
	
	@Test
	public void initalDemo() {
		//extent.createTest("Initial Demo"); //aqui esta para decile al test que sera parte del reporte, en framwork es diferente tho
		//cuando creas un test (Extent.createTest) se crea un objeto de tipo ExtentTest, vamos a usarlo aca, es como el listener de este test
		ExtentTest test = extent.createTest("Initial Demo");
		WebDriver cs = new ChromeDriver();
		cs.get("https://www.rahulshettyacademy.com/");
		System.out.println(cs.getTitle());
		
		//reportar un fallo
		test.fail("Result do not match");
		extent.flush();//con esto se genera el reporte
		cs.close();
	}

}
