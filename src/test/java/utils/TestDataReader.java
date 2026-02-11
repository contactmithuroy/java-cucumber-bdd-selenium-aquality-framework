package utils;

import lombok.experimental.UtilityClass;
import models.TestData;

@UtilityClass
public class TestDataReader {

    private static final String FILE_DATA_PATH =
            JsonUtils.RESOURCES_PATH + "testdata/testdata.json";

    public static TestData getFileData() {
        return JsonUtils.deserializeJson(FILE_DATA_PATH, TestData.class);
    }
}
