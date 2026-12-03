package com.example.components;

import com.codeborne.selenide.SelenideElement;
import com.example.constants.ColorConstants;
import io.qameta.allure.Step;
import org.openqa.selenium.support.Color;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class Pagination {

    private static final String PAGE_BUTTON_XPATH = "//div/span/a[text()='%d']";
    private final SelenideElement firstPageButton = $("[title='First']");
    private final SelenideElement previousPageButton = $("[title='Previous']");
    private final SelenideElement nextPageButton = $("[title='Next']");
    private final SelenideElement lastPageButton = $("[title='Last']");
    private final SelenideElement currentPageNumber = $x("(//div/span/span[not(@title) and normalize-space() and " +
            "translate(normalize-space(), '0123456789', '') = ''])[1]");
    private final SelenideElement lastPageNumber = $x("//div/span[contains(text(), ']')]/preceding-sibling::span[1]");


    @Step("Проверка наличия следующей страницы")
    public boolean hasNextPage() {
        return getHexColor(nextPageButton, "color").equals(ColorConstants.ACTIVE_BUTTON_COLOR);
    }

    @Step("Проверка наличия предыдущей страницы")
    public boolean hasPreviousPage() {
        return getHexColor(previousPageButton, "color").equals(ColorConstants.ACTIVE_BUTTON_COLOR);
    }

    @Step("Нажатие на кнопку перехода к следующей странице")
    public Pagination clickNextPageButton() {
        nextPageButton.shouldBe(clickable).click();
        return this;
    }

    @Step("Нажатие на кнопку перехода к предыдущей странице")
    public Pagination clickPreviousPageButton() {
        previousPageButton.shouldBe(clickable).click();
        return this;
    }

    @Step("Нажатие на кнопку перехода к последней странице")
    public Pagination clickLastPageButton() {
        lastPageButton.shouldBe(clickable).click();
        return this;
    }

    @Step("Нажатие на кнопку перехода к первой странице")
    public Pagination clickFirstPageButton() {
        firstPageButton.shouldBe(clickable).click();
        return this;
    }


    @Step("Нажатие на кнопку перехода к странице '{pageNumber}'")
    public Pagination clickPageButton(int pageNumber) {
        $x(String.format(PAGE_BUTTON_XPATH, pageNumber)).shouldBe(clickable).click();
        return this;
    }

    public int getCurrentPageNumber() {
        return Integer.parseInt(currentPageNumber.shouldBe(visible).getText());
    }

//    public int getCurrentPageNumberFromUrl() {
//        String currentUrl = WebDriverRunner.url();
//        Pattern pattern = Pattern.compile("[?&]page=([^&#]*)");
//        Matcher matcher = pattern.matcher(currentUrl);
//        String value = matcher.find() ? matcher.group(1) : null;
//        if (value == null) {
//            return 1;
//        } else {
//            return Integer.parseInt(value);
//        }
//    }

    public int getLastPageNumber() {
        return Integer.parseInt(lastPageNumber.shouldBe(visible).getText());
    }

    // тут чисто проверки стилей

    public String getPageButtonColor(int pageNumber) {
        return getHexColor($x(String.format(PAGE_BUTTON_XPATH, pageNumber)), "color");
    }

    public String getNextPageButtonColor() {
        return getHexColor(nextPageButton, "color");
    }

    public String getPreviousPageButtonColor() {
        return getHexColor(previousPageButton, "color");
    }

    public String getFirstPageButtonColor() {
        return getHexColor(firstPageButton, "color");
    }

    public String getLastPageButtonColor() {
        return getHexColor(lastPageButton, "color");
    }

    public Pagination hoverToPageNumberButton(int pageNumber) {
        $x(String.format(PAGE_BUTTON_XPATH, pageNumber)).shouldBe(visible).hover();
        return this;
    }

    public Pagination hoverToNextPageButton() {
        nextPageButton.shouldBe(visible).hover();
        return this;
    }

    public Pagination hoverToPreviousPageButton() {
        previousPageButton.shouldBe(visible).hover();
        return this;
    }

    public Pagination hoverToFirstPageButton() {
        firstPageButton.shouldBe(visible).hover();
        return this;
    }

    public Pagination hoverToLastPageButton() {
        lastPageButton.shouldBe(visible).hover();
        return this;
    }

    // Возможно нужно вынести в утильный класс
    private String getHexColor(SelenideElement se, String cssProperty) {
        return Color.fromString(se.shouldBe(visible).getCssValue(cssProperty)).asHex();
    }
}
