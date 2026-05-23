package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.DriverSetup;

public class ScreenshotUtil {

	public static void captureScreenshot(String screenshotName) {

		TakesScreenshot ts = (TakesScreenshot) DriverSetup.driver;

		File source = ts.getScreenshotAs(OutputType.FILE);

		File destination = new File("./Screenshots/" + screenshotName + ".png");

		try {

			FileUtils.copyFile(source, destination);

			System.out.println("Screenshot Captured");

		} catch (IOException e) {

			e.printStackTrace();
		}
	}
}