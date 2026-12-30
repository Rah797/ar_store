package utilities;

import java.awt.Desktop;
import java.io.File;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import PageObjects.Basepage;



public class ExtentReportManager  implements ITestListener {

 private ExtentSparkReporter sparkReporter;
    private ExtentReports extent;
    private String repName;

    @Override
    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(getReportFile().getPath());
        sparkReporter.config().setDocumentTitle("orangehrm Automation Report");
        sparkReporter.config().setReportName("orangehrm Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "opencart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        String os = testContext.getCurrentXmlTest().getParameter("os");
        if (os != null) {
            extent.setSystemInfo("Operating System", os);
        }

        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        if (browser != null) {
            extent.setSystemInfo("Browser", browser);
        }

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = createTest(result);
        test.log(Status.PASS, result.getName() + " got successfully executed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = createTest(result);
        test.log(Status.FAIL, result.getName() + " got failed");
        logThrowable(test, result);

        try {
            String imgPath = new Basepage().captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (Exception e) {
            test.log(Status.WARNING, "Screenshot not captured: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = createTest(result);
        test.log(Status.SKIP, result.getName() + " got skipped");
        logThrowable(test, result);
    }

    @Override
    public void onFinish(ITestContext testContext) {
        extent.flush();

        File report = getReportFile();
        openReport(report);
        emailReport(report);
    }

    private File getReportFile() {
        return new File(System.getProperty("user.dir")
                + File.separator + "reports" + File.separator + repName);
    }

    private ExtentTest createTest(ITestResult result) {
        ExtentTest test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        return test;
    }

    private void logThrowable(ExtentTest test, ITestResult result) {
        if (result.getThrowable() != null) {
            test.log(Status.INFO, result.getThrowable().getMessage());
        }
    }

    private void openReport(File report) {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(report.toURI());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void emailReport(File report) {
        String user = System.getenv("MAIL_USER");
        String password = System.getenv("MAIL_APP_PASSWORD");
        String recipient = System.getenv("MAIL_TO");

        if (user == null || password == null || recipient == null) {
            System.out.println("Email skipped: mail environment variables not set");
            return;
        }

        // try {
        //     URL url = report.toURI().toURL();

        //     ImageHtmlEmail email = new ImageHtmlEmail();
        //     email.setDataSourceResolver(new DataSourceUrlResolver(url));
        //     email.setHostName("smtp.gmail.com");
        //     email.setSmtpPort(465);
        //     email.setAuthenticator(new DefaultAuthenticator("rahultraining@gmail.com", "password"));
        //     email.setSSLOnConnect(true);
        //     email.setFrom("rahultraining@gmail.com");
        //     email.setSubject("Test Results");
        //     email.setMsg("Please find attached report.");
        //     email.addTo("kumar@gmail.com");
        //     email.attach(url, "extent-report.html", "Please check the report");
        //     email.send();
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }

}
}
