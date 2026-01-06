# 🧪 Leaftaps Selenium Allure Framework

🔗 **Repo**: `leaftaps-selenium-allure-framework`
👨‍💻 **Author**: Vinoth Kumar S
🧪 **Framework**: Selenium + TestNG + Allure (Hybrid)



## 📖 Overview

**Leaftaps Selenium Allure Framework** is a robust, hybrid automation testing framework built to automate the **Leaftaps CRM application** using **Selenium WebDriver with Java**, **TestNG**, and **Allure Reports**.

This framework follows **industry best practices** such as Page Object Model (POM), data-driven testing using Excel, reusable base utilities, and rich reporting using **Allure** with screenshots attached for failures.

---

## 🚀 Key Features

* 🧱 **Hybrid Framework**

  * Page Object Model (POM)
  * Data-driven testing (Excel)
  * TestNG-based execution

* 📊 **Allure Reporting**

  * Detailed test execution reports
  * Screenshots attached for failures
  * Test metadata (Story, Severity, Owner, Tags)

* 🧪 **TestNG Integration**

  * Parallel execution support
  * DataProviders
  * Annotations-based lifecycle control

* 📸 **Automatic Screenshot Capture**

  * Screenshots attached directly to Allure reports
  * Failure-based screenshot handling

* ⚙️ **Reusable Utilities**

  * WebDriver management
  * Excel reader
  * Property file handling
  * Reporting utilities

* 🏗️ **Maven Managed**

  * Easy dependency management
  * CLI & CI-friendly execution

---

## 🧰 Tech Stack

| Category       | Tools / Libraries       |
| -------------- | ----------------------- |
| Language       | Java                    |
| Automation     | Selenium WebDriver      |
| Test Framework | TestNG                  |
| Build Tool     | Maven                   |
| Reporting      | Allure Reports          |
| Design Pattern | Page Object Model (POM) |
| Data Handling  | Excel (Apache POI)      |
| Utilities      | Apache Commons IO       |

---

## 📁 Project Structure

```
leaftaps-selenium-allure-framework
│
├── src/test/java
│   ├── base/
│   │   └── ProjectSpecificMethods.java
│   ├── testcases/
│   │   ├── TC001_Login.java
│   │   ├── TC002_VerifyLogout.java
│   │   └── TC003_CreateLead.java
│   ├── pages/
│   │   ├── LoginPage.java
│   │   ├── HomePage.java
│   │   └── CreateLeadPage.java
│
├── src/main/resources
│   ├── config.properties
│   └── testdata/
│       └── CreateLead.xlsx
│
├── allure-results/
├── pom.xml
├── testng.xml
└── README.md
```

---

## ⚙️ Configuration Setup

### 1️⃣ Update `config.properties`

```properties
browser=chrome
url=http://leaftaps.com/opentaps/control/main
username=DemoSalesManager
password=crmsfa
```

---

### 2️⃣ Maven Dependencies (pom.xml)

Key dependencies used:

```xml
<dependencies>
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.25.0</version>
    </dependency>

    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.10.0</version>
        <scope>test</scope>
    </dependency>

    <dependency>
        <groupId>io.qameta.allure</groupId>
        <artifactId>allure-testng</artifactId>
        <version>2.29.0</version>
    </dependency>

    <dependency>
        <groupId>commons-io</groupId>
        <artifactId>commons-io</artifactId>
        <version>2.15.1</version>
    </dependency>
</dependencies>
```

---

## 🧩 How to Run the Tests

### 🖥️ From IDE (Eclipse / IntelliJ)

1. Import the project as **Maven Project**
2. Right-click on `testng.xml`
3. Select **Run As → TestNG Suite**

---

### 💻 From Command Line

```bash
mvn clean test
```

---

## 📊 Generate Allure Report

### 🧾 Serve Report Locally

```bash
allure serve allure-results
```

### 📁 Generate Static Report

```bash
allure generate allure-results -o allure-report --clean
```

---

## 📸 Example Output

* 📊 **Allure Report Dashboard**

  * Test status overview
  * Steps & logs
  * Screenshot attachments

* 📁 Output Folder

  ```
  allure-report/
  ```

---

## 🧪 Sample Test Case (Create Lead)

```java
@Test(dataProvider = "fetchData")
public void runLogin(String uname, String pass, String companyName,
                     String firstName, String lastName) {

    new LoginPage()
        .enterUsername(uname)
        .enterPassword(pass)
        .clickLogin()
        .clickCrmsfaLink()
        .clickLeadsLink()
        .clickCreateLeadLink()
        .enterCompanyName(companyName)
        .enterFirstName(firstName)
        .enterLastName(lastName)
        .clickCreateLeadButton()
        .verifyFirstName(firstName);
}
```

---

## 🤝 Contributions

Contributions are welcome 🚀

1. Fork the repository
2. Create a feature branch

   ```bash
   git checkout -b feature/your-feature
   ```
3. Commit and push changes
4. Raise a Pull Request

---

## 👨‍💻 Author

**Vinoth Kumar S**
SDET | Automation Trainer | Selenium with Java | TestLeaf

📧 Email: vinothkumar.automation@gmail.com)
🔗 GitHub: https://github.com/Vinothkumar-SV
---

## 🏁 Future Enhancements

* 🔄 Jenkins CI/CD integration
* 🧪 Parallel execution using Selenium Grid
* 🐳 Dockerized execution
* 📊 Extent + Allure combined reporting
* 🤖 AI-based test healing

---

⭐ **If you found this project helpful, don’t forget to give it a star!** ⭐


