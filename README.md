# Selenium Automation Framework – GUI Automation & ParaBank

## Project Overview

This repository contains two Selenium Automation Projects developed using Java, Selenium WebDriver, TestNG, Maven, Extent Reports, and Jenkins.

The projects demonstrate end-to-end web automation, validation, reporting, and Continuous Integration practices.

---

# Technology Stack

* Java
* Selenium WebDriver
* TestNG
* Maven
* WebDriverManager
* Extent Reports
* Jenkins
* Git & GitHub

---

# Project 1 – GUI Automation Capstone

## Application Under Test

https://testautomationpractice.blogspot.com

## Objective

Automate the GUI Elements page by interacting with various web controls and validating expected behavior using Selenium WebDriver.

## Features Automated

### Verification Module

* Page Title Validation
* URL Validation
* Key Elements Visibility Check
* Checkbox Count Verification

### Form Fields Module

* Name Field
* Email Field
* Phone Field
* Address Field
* Gender Radio Button
* Days Checkboxes

### Dropdown Module

* Country Dropdown
* Colors Dropdown
* Sorted List Dropdown

### Special Inputs Module

* Date Picker 1
* Date Picker 2
* Date Range Picker
* Single File Upload
* Multiple File Upload
* Slider Handling

### Advanced Actions Module

* Simple Alert
* Confirmation Alert
* Prompt Alert
* Mouse Hover
* Double Click
* Drag and Drop
* New Tab Handling
* Popup Window Handling

## Framework Structure

src/test/java

base
└── BaseTest.java

tests
├── VerificationTest.java
├── FormFieldsTest.java
├── DropdownTest.java
├── SpecialInputsTest.java
└── AlertsActionsTest.java

listeners
└── TestListener.java

utilities
└── ExtentManager.java

## Result

* Total Tests Executed: 22
* Passed: 22
* Failed: 0
* Skipped: 0

---

# Project 2 – ParaBank Automation

## Application Under Test

https://parabank.parasoft.com/parabank/register.htm

## Objective

Automate the customer registration and login workflow of ParaBank application using Selenium WebDriver.

## Features Automated

### Registration

* Open Registration Page
* Enter Customer Details
* Create Username and Password
* Submit Registration Form
* Validate Successful Registration

### Login

* Login Using Registered Credentials
* Validate Successful Login
* Verify Welcome Message

### Assertions

* Registration Success Validation
* Login Success Validation
* Page Navigation Validation

## Framework Design

* Page Object Model (POM)
* Base Test Class
* Reusable Locators
* TestNG Assertions
* Maven Build Management

---

# Reporting

## TestNG Reports

Generated automatically inside:

test-output/

Files:

* index.html
* emailable-report.html

## Extent Reports

Generated automatically after execution.

Location:

test-output/ExtentReport.html

Features:

* Pass/Fail Status
* Execution Time
* Exception Details
* Test Logs
* Interactive Dashboard

---

# Continuous Integration using Jenkins

The framework is integrated with Jenkins for automated execution.

## Jenkins Workflow

1. Pull latest code from GitHub
2. Build Maven Project
3. Execute TestNG Suite
4. Generate Reports
5. Display Build Status

## Maven Command Used

mvn clean test

---

# Design Principles Used

* Modular Framework Design
* Reusability
* Maintainability
* Separation of Concerns
* Data Validation using Assertions
* Automated Reporting
* Continuous Integration

---

# Key Learnings

* Selenium WebDriver Automation
* TestNG Framework
* Maven Dependency Management
* Extent Reports Integration
* Jenkins CI Pipeline
* Web Element Handling
* Alerts and Window Handling
* Drag and Drop Operations
* File Upload Automation
* Page Object Model

---

# Author

Abhishek Singh

SDET Automation Project

Java | Selenium | TestNG | Maven | Jenkins
