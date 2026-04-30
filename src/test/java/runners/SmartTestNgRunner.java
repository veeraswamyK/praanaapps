package runners;

import core.DeviceManager;
import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SmartTestNgRunner {

    public static void main(String[] args) {

        List<String> devices =
                DeviceManager.getConnectedDevices();

        if (devices.isEmpty()) {
            throw new RuntimeException(
                    "No devices connected."
            );
        }

        XmlSuite suite = new XmlSuite();
        suite.setName("Stable Multi Device Suite");

        /*
         Parallel by DEVICE only
         One XmlTest = One Device
        */
        suite.setParallel(
                XmlSuite.ParallelMode.TESTS
        );

        suite.setThreadCount(
                devices.size()
        );

        int systemPort = 8201;

        for (String udid : devices) {

            XmlTest test =
                    new XmlTest(suite);

            test.setName(
                    "Device-" + udid
            );

            Map<String,String> params =
                    new HashMap<>();

            params.put(
                    "platform",
                    "Android"
            );

            params.put(
                    "udid",
                    udid
            );

            params.put(
                    "systemPort",
                    String.valueOf(
                            systemPort++
                    )
            );

            /*
             appType intentionally blank
             BaseTest decides by class name
            */
            params.put(
                    "appType",
                    ""
            );

            test.setParameters(params);

            List<XmlClass> classes =
                    new ArrayList<>();

            /*
             Runs sequentially inside device
             Guide then Companion
            */

            classes.add(
                    new XmlClass(
                            "mobile.tests.GuideAppTest"
                    )
            );

            classes.add(
                    new XmlClass(
                            "mobile.tests.CompanionAppTest"
                    )
            );

            test.setXmlClasses(
                    classes
            );
        }

        TestNG testng =
                new TestNG();

        testng.setXmlSuites(
                List.of(suite)
        );

        testng.run();
    }
}