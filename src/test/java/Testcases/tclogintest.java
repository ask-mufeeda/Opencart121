package Testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pageobjects.Homepage;
import Pageobjects.Loginpage;
import Pageobjects.Myaccountpage;
import Testbase.Baseclass;
import Utilities.ExcelUtility;

public class tclogintest extends Baseclass {

    @Test
    public void verifylogin() throws IOException {

        logger.info("*** Starting Login Test ***");

        String path = ".\\Testdata\\opencartdata.xlsx";
        ExcelUtility xlutil = new ExcelUtility(path);

        int rows = xlutil.getRowCount("Sheet1");

        for (int i = 1; i <= rows; i++) {

            String email = xlutil.getCellData("Sheet1", i, 0);
            String pwd = xlutil.getCellData("Sheet1", i, 1);

            logger.info("*** Testing Excel Row: " + i + " ***");

            Homepage hp = new Homepage(driver);
            hp.clickMyAccount();
            hp.clicklogin();

            Loginpage lp = new Loginpage(driver);
            lp.setEmail(email);
            lp.setPassword(pwd);
            lp.click();

            Myaccountpage mac = new Myaccountpage(driver);

            if (mac.isMyaccountpageExist()) {

                logger.info("Login successful for row: " + i);
                mac.clickLogout();

            } else {

                logger.info("Login failed for row: " + i);

                // Return to login page for next Excel data
                hp.clickMyAccount();
                hp.clicklogin();
            }
        }

        logger.info("*** Finished Login Test ***");
    }
}