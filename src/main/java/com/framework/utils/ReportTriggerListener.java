package com.framework.utils;

import org.testng.IExecutionListener;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.Properties;

public class ReportTriggerListener implements IExecutionListener {

    @Override
    public void onExecutionStart() {
        // no-op
    }

    @Override
    public void onExecutionFinish() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("email.properties")) {
            Properties props = new Properties();
            if (is != null) {
                props.load(is);
            } else {
                System.out.println("email.properties not found on classpath. Skipping report send.");
                return;
            }

            String host = props.getProperty("smtp.host");
            String port = props.getProperty("smtp.port", "587");
            String user = props.getProperty("smtp.user");
            String pass = props.getProperty("smtp.pass");
            String to = props.getProperty("smtp.to");

            String projectDir = System.getProperty("user.dir");

            if (host == null || user == null || pass == null || to == null) {
                System.out.println("SMTP configuration incomplete in email.properties. Skipping report send.");
                return;
            }

            ReportMailer.generateReportAndSend(projectDir, host, port, user, pass, to);

        } catch (IOException e) {
            System.err.println("Failed to load email.properties: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
