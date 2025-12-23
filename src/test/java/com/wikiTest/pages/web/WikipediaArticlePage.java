package com.wikiTest.pages.web;

import com.wikiTest.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WikipediaArticlePage extends BasePage {

    // Locators using PageFactory
    @FindBy(id = "firstHeading")
    private WebElement articleTitle;

    @FindBy(id = "vector-toc")
    private WebElement contentsTable;

    @FindBy(id = "mw-content-text")
    private WebElement contentText;

    @FindBy(css = ".infobox")
    private WebElement infoBox;

    @FindBy(id = "p-lang-btn")
    private WebElement languageButton;

    // Alternative locators as By objects
    private static final By ARTICLE_TITLE_LOCATOR = By.id("firstHeading");
    private static final By CONTENTS_TABLE_LOCATOR = By.id("vector-toc");
    private static final By INFOBOX_LOCATOR = By.cssSelector(".infobox");

    public WikipediaArticlePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public boolean isLoaded() {
        try {
            return articleTitle.isDisplayed() && driver.getCurrentUrl().contains("/wiki/");
        } catch (Exception e) {
            return false;
        }
    }

    // Using PageFactory
    public String getArticleTitle() {
        return articleTitle.getText();
    }

    // Using BasePage methods
    public String getArticleTitleViaBaseMethod() {
        return getText(ARTICLE_TITLE_LOCATOR);
    }

    public boolean hasContentsTable() {
        return isElementDisplayed(CONTENTS_TABLE_LOCATOR);
    }

    public boolean hasInfoBox() {
        return isElementDisplayed(INFOBOX_LOCATOR);
    }

    public String getContentText() {
        try {
            return contentText.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLanguageSelectorAvailable() {
        try {
            return languageButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public WikipediaMainPage navigateToMainPage() {
        driver.get("https://en.wikipedia.org/wiki/Main_Page");
        return new WikipediaMainPage(driver);
    }

    public String getArticleHeading() {
        return getText(ARTICLE_TITLE_LOCATOR);
    }
}