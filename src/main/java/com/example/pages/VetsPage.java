package com.example.pages;

import com.codeborne.selenide.SelenideElement;
import com.example.components.Pagination;
import com.example.utils.UrlUtils;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VetsPage extends BasePage {

    private final Pagination pagination = new Pagination();

    public static final String PATH = "/vets.html";

    private final SelenideElement headline = $("h2");
    private final SelenideElement table = $("#vets");

    public String getHeadlineText() {
        return headline.shouldBe(visible).getText();
    }

    public int getDataRowsCount() {
        return table.$$("tbody tr").size();
    }

    public int getColumnsCount() {
        return table.$$("tr").get(0).$$("th").size();
    }

    public String getTableHeadingText(int columnIndex) {
        return table.$$("tr").get(0).$$("th").get(columnIndex).getText();
    }

    public String getTableCellText(int rowIndex, int columnIndex) {
        return table.$$("tr").get(rowIndex).$$("td").get(columnIndex).getText();
    }

    public boolean hasNextPage() {
        return pagination.hasNextPage();
    }

    public boolean hasPreviousPage() {
        return pagination.hasPreviousPage();
    }

    public VetsPage goToNextPage() {
        pagination.clickNextPageButton();
        return this;
    }

    public VetsPage goToPreviousPage() {
        pagination.clickPreviousPageButton();
        return this;
    }

    public VetsPage goToLastPage() {
        pagination.clickLastPageButton();
        return this;
    }

    public VetsPage goToFirstPage() {
        pagination.clickFirstPageButton();
        return this;
    }

    public VetsPage goToPage(int pageNumber) {
        pagination.clickPageButton(pageNumber);
        return this;
    }

    public int getCurrentPageNumber() {
        return pagination.getCurrentPageNumber();
    }

    public int getCurrentPageNumberFromUrl() {
        return UrlUtils.getCurrentPageNumberFromUrl();
    }

    public int getLastPageNumber() {
        return pagination.getLastPageNumber();
    }

    // Тут чисто UI
    public String getPageButtonColor(int pageNumber) {
        return pagination.getPageButtonColor(pageNumber);
    }

    public String getNextPageButtonColor() {
        return pagination.getNextPageButtonColor();
    }

    public String getPreviousPageButtonColor() {
        return pagination.getPreviousPageButtonColor();
    }

    public String getFirstPageButtonColor() {
        return pagination.getFirstPageButtonColor();
    }

    public String getLastPageButtonColor() {
        return pagination.getLastPageButtonColor();
    }

    public VetsPage hoverToPageNumberButton(int pageNumber) {
        pagination.hoverToPageNumberButton(pageNumber);
        return this;
    }

    public VetsPage hoverToNextPageButton() {
        pagination.hoverToNextPageButton();
        return this;
    }

    public VetsPage hoverToPreviousPageButton() {
        pagination.hoverToPreviousPageButton();
        return this;
    }

    public VetsPage hoverToFirstPageButton() {
        pagination.hoverToFirstPageButton();
        return this;
    }

    public VetsPage hoverToLastPageButton() {
        pagination.hoverToLastPageButton();
        return this;
    }
}
