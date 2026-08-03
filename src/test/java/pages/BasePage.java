package pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String path) {
        this.page.navigate("https://blazedemo.com/" + path);
    }

    public String getPageTitle() {
        return this.page.title();
    }
}