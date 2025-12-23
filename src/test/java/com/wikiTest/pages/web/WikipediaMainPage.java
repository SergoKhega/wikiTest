package com.wikiTest.pages.web;

import com.wikiTest.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WikipediaMainPage extends BasePage {

    // Page URL
    private static final String PAGE_URL = "https://en.wikipedia.org/wiki/Main_Page";

    // Locators using PageFactory
    @FindBy(id = "mp-welcome")
    private WebElement welcomeMessage;

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(id = "searchButton")
    private WebElement searchButton;

    @FindBy(id = "n-randompage")
    private WebElement randomArticleLink;

    @FindBy(css = "#mp-tfa b a")
    private WebElement featuredArticleTitle;

    @FindBy(id = "www-wikipedia-org")
    private WebElement pageBody;

    // Alternative locators as By objects
    private static final By WELCOME_MESSAGE_LOCATOR = By.id("mp-welcome");
    private static final By SEARCH_INPUT_LOCATOR = By.id("searchInput");
    private static final By RANDOM_ARTICLE_LOCATOR = By.id("n-randompage");

    public WikipediaMainPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public boolean isLoaded() {
        try {
            return pageBody.isDisplayed() || driver.getTitle().contains("Wikipedia");
        } catch (Exception e) {
            return false;
        }
    }

    // Вариант 1: Использование методов из BasePage
    public boolean isWelcomeMessageVisible() {
        try {
            WebElement element = waitForElementToBeVisible(WELCOME_MESSAGE_LOCATOR);
            return element != null && element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Вариант 2: Использование PageFactory элементов
    public boolean isWelcomeMessageVisibleWithPageFactory() {
        try {
            return welcomeMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Вариант 3: Самый простой вариант
    public boolean isWelcomeMessageVisibleSimple() {
        return isElementDisplayed(WELCOME_MESSAGE_LOCATOR);
    }

    public WikipediaArticlePage searchFor(String term) {
        typeText(SEARCH_INPUT_LOCATOR, term);
        searchButton.click();
        return new WikipediaArticlePage(driver);
    }

    public WikipediaArticlePage searchForWithEnter(String term) {
        WebElement input = waitForElementToBeVisible(SEARCH_INPUT_LOCATOR);
        input.clear();
        input.sendKeys(term + org.openqa.selenium.Keys.ENTER);
        return new WikipediaArticlePage(driver);
    }

    public WikipediaArticlePage openRandomArticle() {
        try {
            clickElement(RANDOM_ARTICLE_LOCATOR);
        } catch (Exception e) {
            // Fallback if random link is not clickable
            driver.get("https://en.wikipedia.org/wiki/Special:Random");
        }
        return new WikipediaArticlePage(driver);
    }

    public String getFeaturedArticleTitle() {
        try {
            return featuredArticleTitle.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getFeaturedArticleTitleViaBaseMethod() {
        return getText(By.cssSelector("#mp-tfa b a"));
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void navigateToMainPage() {
        driver.get(PAGE_URL);
    }

    public String getWelcomeMessageText() {
        return getText(WELCOME_MESSAGE_LOCATOR);
    }
}