package com.amazon.tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;

public class AmazonSearchTest extends BaseTest {

    @Test
    public void verifyLaptopSearch() {

        HomePage homePage = new HomePage();

        homePage.searchProduct("laptop");

        SearchResultsPage resultsPage = new SearchResultsPage();

        Assert.assertEquals(
                resultsPage.getSearchText(),
                "laptop"
        );

        System.out.println("TEST PASSED: Laptop search verified!");
    }

    @Test
    public void verifyMacBookProduct() {

        HomePage homePage = new HomePage();

        homePage.searchProduct("laptop");

        SearchResultsPage resultsPage = new SearchResultsPage();

        resultsPage.clickMacBookProduct();

        String productTitle = resultsPage.getProductTitle();

        Assert.assertTrue(
                productTitle.contains("MacBook Neo"),
                "Product title verification failed!"
        );

        System.out.println("TEST PASSED: Product title verified!");
    }
}
