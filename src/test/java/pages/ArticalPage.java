package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class ArticalPage extends Form {

    private final IButton toolsMenu =
            getElementFactory().getButton(
                    By.id("vector-page-tools-dropdown"),
                    "Tools Menu"
            );

    private final IButton downloadAsPdfLink =
            getElementFactory().getButton(
                    By.xpath("//span[normalize-space()='Download as PDF']"),
                    "Download as PDF Link"
            );
    public ArticalPage() {
        super(By.id("ca-nstab-main"), "Artical Main Page");
    }

    public void openDownloadPdfPage() {
        toolsMenu.click();
        downloadAsPdfLink.click();
    }
}
