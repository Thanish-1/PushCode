package testcase;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Demo {

	public static void morgan() {
		
		Playwright play=Playwright.create();
		
		Browser browser=play.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //browser open
		
		BrowserContext context=browser.newContext();
		
		Page page=context.newPage();
		
		page.navigate("https://claude.ai/chat/e597be58-797f-48e6-a137-0eb5a3111177");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		morgan();
	}

}
