package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class MainPage extends Form {

    private IButton getLanguageButton() {
        return getElementFactory().getButton(
                By.id("js-link-box-en"),
                "Language Button"
        );
    }

    private final ITextBox searchInput =
            getElementFactory().getTextBox(
                    By.id("searchInput"),
                    "Search Input"
            );

    private final IButton searchButton =
            getElementFactory().getButton(
                    By.xpath("//button[text()='Search']"),
                    "Search Button"
            );

    public MainPage() {
        super(By.id("www-wikipedia-org"), "Wikipedia Main Page");
    }

    public void selectLanguage() {
        getLanguageButton().click();
    }

    public void searchArticle(String articleName) {
        searchInput.clearAndType(articleName);
        searchButton.click();
    }
}

