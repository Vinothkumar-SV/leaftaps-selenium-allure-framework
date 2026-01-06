package com.framework.utils;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ReportMailer {

    // Generate Allure report (runs maven goal) then zip report directory and send via email
    public static void generateReportAndSend(String projectDir, String smtpHost, String smtpPort,
                                             final String username, final String password, String recipient) {
        try {
            // 1. Run `mvn allure:report` to generate the report into target/allure-report
            ProcessBuilder pb = new ProcessBuilder("mvn", "allure:report");
            pb.directory(Paths.get(projectDir).toFile());
            pb.redirectErrorStream(true);
            Process process = pb.start();

            // print mvn output (optional)
            try (InputStream is = process.getInputStream()) {
                is.transferTo(System.out);
            } catch (IOException ignored) {}

            int exit = process.waitFor();
            if (exit != 0) {
                System.out.println("Maven allure:report failed with exit code: " + exit);
                // continue to attempt send if report exists
            }

            // 2. Zip the generated report folder
            Path reportDir = Paths.get(projectDir, "target", "allure-report");
            Path zipPath = Paths.get(projectDir, "target", "allure-report.zip");

            if (Files.exists(reportDir)) {
                zipDirectory(reportDir, zipPath);
            } else {
                System.out.println("Allure report directory not found: " + reportDir.toString());
            }

            // 3. Send email with attachment
            sendEmailWithAttachment(smtpHost, smtpPort, username, password, recipient, zipPath);

        } catch (Exception e) {
            System.err.println("Error in generateReportAndSend: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void zipDirectory(Path sourceDirPath, Path zipFilePath) throws IOException {
        try (ZipOutputStream zs = new ZipOutputStream(Files.newOutputStream(zipFilePath))) {
            Files.walkFileTree(sourceDirPath, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Path relative = sourceDirPath.relativize(file);
                    zs.putNextEntry(new ZipEntry(relative.toString().replace("\\", "/")));
                    Files.copy(file, zs);
                    zs.closeEntry();
                    return FileVisitResult.CONTINUE;
                }
            });
        }
    }

    private static void sendEmailWithAttachment(String host, String port, final String user, final String pass,
                                                String to, Path attachmentPath) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, pass);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(user));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));
        message.setSubject("Allure Test Report");

        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText("Please find attached the generated Allure report.");

        MimeMultipart multipart = new MimeMultipart();
        multipart.addBodyPart(textPart);

        if (attachmentPath != null && Files.exists(attachmentPath)) {
            MimeBodyPart attachmentPart = new MimeBodyPart();
            DataSource source = new FileDataSource(attachmentPath.toFile());
            attachmentPart.setDataHandler(new DataHandler(source));
            attachmentPart.setFileName(attachmentPath.getFileName().toString());
            multipart.addBodyPart(attachmentPart);
        } else {
            System.out.println("Attachment not found, sending email without attachment.");
        }

        message.setContent(multipart);

        Transport.send(message);
        System.out.println("Report email sent to: " + to);
    }
}