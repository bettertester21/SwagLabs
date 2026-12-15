package com.bit.utilities;

//public class TestUtil {
//}



import com.bit.base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.DataProvider;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.openqa.selenium.Platform; 
import java.util.Hashtable;
import java.lang.reflect.Method;


public class TestUtil extends BaseTest {

    public static String screenshotPath, screenshotName;
    public static String userDir = System.getProperty("user.dir");

    public static void captureScreenshot()
    {
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        //screenshotName = "Img_"+new SimpleDateFormat("yyyyMMddHHmm'.jpg'").format(new Date());
        //screenshotName = "Img_"+new Date().getTime()+".jpg";
//        screenshotName = "Img_"+DateTime.now().toString("yyyyMMddHHmmss")+".jpg";
        screenshotName = "Img_"+ new SimpleDateFormat("yyyyMMddHHmmss'.jpg'", Locale.getDefault()).format(new Date());
        System.out.println("screenshotName: "+screenshotName);  //For debugging
        try {
            FileUtils.copyFile(scrFile, new File( userDir + "/target/screenshots/"+screenshotName ));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void captureScreenshot(String path)
    {
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        //screenshotName = "Img_"+new SimpleDateFormat("yyyyMMddHHmm'.jpg'").format(new Date());
        screenshotName = "Img_"+ new SimpleDateFormat("yyyyMMddHHmmss'.jpg'", Locale.getDefault()).format(new Date());
        log.info("screenshotName: "+screenshotName);  //For debugging
        try {
            FileUtils.copyFile(scrFile, new File( path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isTestRunnable(String testName, ExcelReader excel) {
        String sheetName = "TestSuite";
        String testCase = null, runMode = null;
        int rows = excel.getRowCount(sheetName);
        for (int rNum = 2; rNum <= rows; rNum++) {

            testCase = excel.getCellData(sheetName, "TC_ID", rNum);
            System.out.println("testCase.equalsIgnoreCase(testName): "+testCase.equalsIgnoreCase(testName));
            if (testCase.equalsIgnoreCase(testName)) {
                runMode = excel.getCellData(sheetName, "RunMode", rNum);
                System.out.println("runMode: "+runMode);
                if (runMode.equalsIgnoreCase("Y"))
                    return true;
                else
                    return false;
            }
        }
        return false;
    }


   public static Platform getPlatformDetails()
   {
       Platform platform = null;

       if (platform == null) {
           String operSys = System.getProperty("os.name").toLowerCase();
           if (operSys.contains("win")) {
               platform = Platform.WINDOWS;
           } else if (operSys.contains("nix") || operSys.contains("nux")
                   || operSys.contains("aix")) {
               platform = Platform.LINUX;
           } else if (operSys.contains("mac")) {
               platform = Platform.MAC;
           }
       }
       return platform;
   }

 // @DataProvider(name = "dp")
 //   public static Object[][] getData(String testCase, ExcelReader excel) {

 //        int rows = excel.getRowCount(Constants.DATA_SHEET);
 //        System.out.println("Total rows are : " + rows);
 //        String testName = testCase;

 //        // Find the test case start row
 //        int testCaseRowNum = 1;
 //        for (testCaseRowNum = 1; testCaseRowNum <= rows; testCaseRowNum++) {
 //            String testCaseName = excel.getCellData(Constants.DATA_SHEET, 0, testCaseRowNum);
 //            if (testCaseName.equalsIgnoreCase(testName))
 //                break;
 //        }
 //        System.out.println("Test case starts from row num: " + testCaseRowNum);

 //        // Checking total rows in test case
 //        int dataStartRowNum = testCaseRowNum + 2;
 //        int testRows = 0;
 //        while (!excel.getCellData(Constants.DATA_SHEET, 0, dataStartRowNum + testRows).equals("")) {
 //            testRows++;
 //        }
 //        System.out.println("Total rows of data are : " + testRows);

 //        // Checking total cols in test case
 //        int colStartColNum = testCaseRowNum + 1;
 //        int testCols = 0;
 //        while (!excel.getCellData(Constants.DATA_SHEET, testCols, colStartColNum).equals("")) {
 //            testCols++;
 //        }
 //        System.out.println("Total cols are : " + testCols);

 //        // Printing data
 //        Object[][] data = new Object[testRows][1];
 //        int i = 0;
 //        for (int rNum = dataStartRowNum; rNum < (dataStartRowNum + testRows); rNum++) {
 //            Hashtable<String, String> table = new Hashtable<String, String>();
 //            for (int cNum = 0; cNum < testCols; cNum++) {
 //                // System.out.println(excel.getCellData(Constants.DATA_SHEET,
 //                // cNum, rNum));
 //                String testData = excel.getCellData(Constants.DATA_SHEET, cNum, rNum);
 //                String colName = excel.getCellData(Constants.DATA_SHEET, cNum, colStartColNum);
 //                table.put(colName, testData);
 //            }
 //            data[i][0] = table;
 //            i++;
 //        }
 //        return data;
 //    }

 @DataProvider(name = "dp")
    public Object[][] getData(Method m) {

        String sheetName = m.getName();
        int rows = excel.getRowCount(sheetName);
        int cols = excel.getColumnCount(sheetName);

        Object[][] data = new Object[rows - 1][1];
        Hashtable<String, String> table = null;

        for (int rowNum = 2; rowNum <= rows; rowNum++) { // 2
            table = new Hashtable<String, String>();
            for (int colNum = 0; colNum < cols; colNum++) {
                // data[0][0]
//                data[rowNum - 2][colNum] = excel.getCellData(sheetName, colNum, rowNum);
                table.put(excel.getCellData(sheetName, colNum, 1), excel.getCellData(sheetName, colNum, rowNum));
                data[rowNum - 2][0] = table;
            }
        }
        return data;
    }
}
