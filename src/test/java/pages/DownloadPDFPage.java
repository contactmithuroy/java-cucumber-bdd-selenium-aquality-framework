package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class DownloadPDFPage extends Form {

    private final ILabel fileNameLabel =
            getElementFactory().getLabel(
                    By.xpath("//div[@class='mw-electronpdfservice-selection-label-desc']"),
                    "File Name Label"
            );

    private final IButton downloadButton =
            getElementFactory().getButton(
                    By.xpath("//button[@type='submit' and .//span[text()='Download']]"),
                    "Download PDF Button"
            );

    public DownloadPDFPage() {
        super(By.id("mw-content-text"), "Wikipedia Content Area");
    }

    public String getFileName() {
        return fileNameLabel.getText();
    }

    public void downloadPdf() {
        downloadButton.click();
    }
}
