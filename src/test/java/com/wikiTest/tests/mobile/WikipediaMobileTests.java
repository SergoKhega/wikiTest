package com.wikiTest.tests.mobile;

import com.wikiTest.pages.mobile.ArticlePage;
import com.wikiTest.pages.mobile.OnboardingPage;
import com.wikiTest.pages.mobile.SearchPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class WikipediaMobileTests extends BaseMobileTest {

    private SearchPage searchPage;
    private OnboardingPage onboardingPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        // Убрали проверку на null - теперь setUpDriver() гарантирует инициализацию
        onboardingPage = new OnboardingPage(driver, wait);
        searchPage = new SearchPage(driver, wait);
        onboardingPage.skipIfPresent();
    }

    @Test(groups = "mobile")
    public void searchShowsTitlesAndDescriptions() {
        searchPage.openSearch();
        searchPage.typeQuery("Selenium");

        List<String> titles = searchPage.resultTitleTexts();
        Assert.assertFalse(titles.isEmpty(), "Search results should not be empty");
        Assert.assertTrue(
                titles.stream().anyMatch(t -> t.toLowerCase().contains("selenium")),
                "At least one title should contain the query");
        Assert.assertFalse(searchPage.resultDescriptions().isEmpty(), "Descriptions should be present for results");
    }

    @Test(groups = "mobile")
    public void openArticleFromSearch() {
        searchPage.openSearch();
        searchPage.typeQuery("Software testing");

        String selectedTitle = searchPage.openResultWithText("Software testing");
        ArticlePage articlePage = new ArticlePage(driver, wait);
        String openedTitle = articlePage.waitForTitleContaining(selectedTitle);

        // Улучшенная проверка: заголовок статьи должен содержать выбранный текст ИЛИ быть ему равен
        // Убрали слабое условие "selectedTitle.toLowerCase().contains(openedTitle.toLowerCase())"
        boolean isMatch = openedTitle.equalsIgnoreCase(selectedTitle)
                || openedTitle.toLowerCase().contains(selectedTitle.toLowerCase());

        Assert.assertTrue(isMatch,
                String.format("Opened article title '%s' should match or contain selected title '%s'",
                        openedTitle, selectedTitle));
    }

    @Test(groups = "mobile")
    public void clearSearchResetsResults() {
        searchPage.openSearch();
        searchPage.typeQuery("Selenium");
        Assert.assertFalse(searchPage.resultTitles().isEmpty(), "Results should appear after typing query");

        searchPage.clearSearch();
        searchPage.waitResultsDisappear();
        Assert.assertEquals(searchPage.resultTitlesCount(), 0, "Results should disappear after clearing search");
    }
}