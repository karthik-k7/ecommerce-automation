package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utills.BaseTest;

public class Hooks extends BaseTest {
	
	@Before
	public void setUp() {
		initDriver();
	}
	
	@After
	public void tearDown() {
	quitDriver();	
	}

}
