package mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class CatalogScreen {
    private final WebDriverWait wait;

    public CatalogScreen(AndroidDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void browseBooks() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId("Browse books"))).click();
    }

    public String displayedBook() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("Catalog book"))).getText();
    }
}
