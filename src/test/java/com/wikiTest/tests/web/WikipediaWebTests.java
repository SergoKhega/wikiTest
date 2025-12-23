package com.wikiTest.tests.web;

import com.wikiTest.pages.web.WikipediaArticlePage;
import com.wikiTest.pages.web.WikipediaMainPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaWebTests extends BaseWebTest {

    @Test(groups = "web", description = "Verify welcome message is displayed on English main page")
    public void openEnglishMainPageShowsWelcomeBlock() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);

        // Проверяем, что страница загружена
        Assert.assertTrue(mainPage.isLoaded(), "Main page should be loaded");

        // Используем исправленный метод
        boolean isWelcomeVisible = mainPage.isWelcomeMessageVisible();
        Assert.assertTrue(isWelcomeVisible,
                "English main page welcome block should be visible");

        // Дополнительная проверка - получаем текст приветствия
        String welcomeText = mainPage.getWelcomeMessageText();
        Assert.assertNotNull(welcomeText, "Welcome text should not be null");
        Assert.assertFalse(welcomeText.trim().isEmpty(),
                "Welcome text should not be empty");
    }

    @Test(groups = "web", description = "Verify search functionality returns correct article")
    public void searchOpensExactArticle() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        Assert.assertTrue(mainPage.isLoaded(), "Main page should be loaded");

        WikipediaArticlePage articlePage = mainPage.searchFor("Selenium (software)");
        Assert.assertTrue(articlePage.isLoaded(), "Article page should be loaded");

        String actualTitle = articlePage.getArticleTitle();
        String expectedTitle = "Selenium (software)";
        Assert.assertEquals(actualTitle, expectedTitle,
                String.format("Article title should be '%s' but was '%s'", expectedTitle, actualTitle));
    }

    @Test(groups = "web", description = "Verify featured article section has a title")
    public void featuredArticleSectionHasTitle() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        Assert.assertTrue(mainPage.isLoaded(), "Main page should be loaded");

        String featuredTitle = mainPage.getFeaturedArticleTitle();
        Assert.assertNotNull(featuredTitle, "Featured article title should not be null");
        Assert.assertFalse(featuredTitle.trim().isEmpty(),
                "Featured article title should not be empty");
        Assert.assertTrue(featuredTitle.length() > 0,
                "Featured article title should have content");
    }

    @Test(groups = "web", description = "Verify random article has heading and proper URL")
    public void randomArticleShowsHeadingAndContents() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        Assert.assertTrue(mainPage.isLoaded(), "Main page should be loaded");

        WikipediaArticlePage articlePage = mainPage.openRandomArticle();
        Assert.assertTrue(articlePage.isLoaded(), "Random article page should be loaded");

        String articleTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(articleTitle, "Random article should have a title");
        Assert.assertFalse(articleTitle.trim().isEmpty(),
                "Random article title should not be empty");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/wiki/"),
                String.format("Random article URL should contain '/wiki/' but was '%s'", currentUrl));

        // Проверяем, что есть либо таблица содержания, либо инфобокс
        boolean hasContent = articlePage.hasContentsTable() || articlePage.hasInfoBox();
        Assert.assertTrue(hasContent,
                "Random article should have either contents table or info box");
    }
}