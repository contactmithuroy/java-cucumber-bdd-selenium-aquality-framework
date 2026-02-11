package tests;

import models.TestData;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.ArticalPage;
import pages.DownloadPDFPage;
import pages.MainPage;
import utils.FileUtils;
import utils.TestDataReader;

import java.io.File;

public class WikipediaPdfDownloadTest extends BaseTest {

    private final MainPage mainPage = new MainPage();

    private final ArticalPage articalPage = new ArticalPage();

    private final DownloadPDFPage downloadPDFPage = new DownloadPDFPage();

    final TestData testData = TestDataReader.getFileData();

    private File downloadedFile;

    @Test
    public void verifyWikipediaPdfDownload() {

        Assert.assertTrue(
                mainPage.state().isDisplayed(),
                "Wikipedia main page is not displayed"
        );
        mainPage.selectLanguage();
        mainPage.searchArticle(testData.getArticleName());
        articalPage.openDownloadPdfPage();

        String fileName = downloadPDFPage.getFileName();
        downloadedFile = new File(
                System.getProperty("user.dir") + "/downloads/" + fileName
        );

        downloadPDFPage.downloadPdf();

        Assert.assertTrue(
                FileUtils.isFileExist(downloadedFile),
                "PDF file was not downloaded within configured timeout"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpDownloadedFile() {
        if (downloadedFile != null) {
            FileUtils.deleteFileIfExist(downloadedFile);
        }
    }
}
