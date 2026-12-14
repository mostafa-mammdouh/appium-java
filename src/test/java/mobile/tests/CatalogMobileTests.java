package mobile.tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import mobile.screens.CatalogScreen;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public final class CatalogMobileTests {
    @Test
    public void showsBookAfterBrowsing() throws Exception {
        Path apk = Path.of("target", "demo-catalog.apk").toAbsolutePath();
        if (!Files.isRegularFile(apk)) {
            throw new IllegalStateException("Build the demo APK with pwsh -File ./demo-app/build.ps1");
        }
        String server = System.getenv().getOrDefault("APPIUM_SERVER_URL", "http://127.0.0.1:4723");
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android")
                .setApp(apk.toString());
        String udid = System.getenv("APPIUM_UDID");
        if (udid != null && !udid.isBlank()) {
            options.setUdid(udid);
        }

        AndroidDriver driver = new AndroidDriver(URI.create(server).toURL(), options);
        try {
            CatalogScreen screen = new CatalogScreen(driver);
            screen.browseBooks();

            assertEquals(screen.displayedBook(), "Moonlight Atlas");
        } finally {
            driver.quit();
        }
    }
}
