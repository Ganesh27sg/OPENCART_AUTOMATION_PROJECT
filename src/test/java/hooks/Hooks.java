package hooks;

import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	@Before
	public void startTest() {

		DriverSetup.setupBrowser();
	}

	@After
	public void endTest() {

		DriverSetup.closeBrowser();
	}
}