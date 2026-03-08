package comdavivienda.orangehrm.config;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CustomOptions implements OptionsFactory {
    @Override
    public Options getOptions() {
        String bsUrl = "wss://cdp.browserstack.com/playwright?caps=" +
                URLEncoder.encode("{" +
                        "\"browser\":\"chrome\"," +
                        "\"browser_version\":\"latest\"," +
                        "\"os\":\"Windows\"," +
                        "\"os_version\":\"11\"," +
                        "\"name\":\"OrangeHRM Test\"," +
                        "\"build\":\"Build-1\"," +
                        "\"browserstack.username\":\"" + Config.get("bs.user") + "\"," +
                        "\"browserstack.accessKey\":\"" + Config.get("bs.key") + "\"" +
                        "}", StandardCharsets.UTF_8);

        return new Options()
                .setContextOptions(createContextOptions())
                .setHeadless(false)
                .setBrowserName("chromium")
                .setBaseUrl(Config.get("base.url"))
                .setWsEndpoint(bsUrl);
    }
    //opciones del browser
    private BrowserType.LaunchOptions createLaunchOptions() {
        return new BrowserType.LaunchOptions()
                .setSlowMo(Integer.parseInt(Config.get("slow.mo")));

    }

    //opciones del browser context
    private Browser.NewContextOptions createContextOptions() {
        return new Browser.NewContextOptions().setViewportSize(1920, 1080);
    }
}
