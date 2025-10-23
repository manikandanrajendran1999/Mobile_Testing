package org.androidUtils;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseClass {
	AppiumDriverLocalService service;
	public AndroidDriver driver;
	
	@BeforeClass
	public void appiumConfiguration() throws MalformedURLException, URISyntaxException {
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File("/usr/local/lib/node_modules/appium/build/lib/main.js"))
				.withIPAddress("127.0.0.1").usingPort(4724).build();
		service.start();

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("Automation");
		options.setUdid("RZCW20Y655Z");
		options.setAppPackage("in.amazon.mShop.android.shopping");
		options.setAppActivity("com.amazon.mShop.home.HomeActivity");
		options.setUiautomator2ServerInstallTimeout(Duration.ofSeconds(60));
		options.autoGrantPermissions();
		driver = new AndroidDriver(new URI("http://127.0.0.1:4724/").toURL(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
		if (service != null) {
			service.stop();
		}
	}

	public List<HashMap<String, String>> getData(String filePath) throws IOException {
		String path = FileUtils.readFileToString(
				new File(System.getProperty("user.dir") + filePath), StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> value = mapper.readValue(path, new TypeReference<List<HashMap<String, String>>>() {
		});
		return value;
	}
}
