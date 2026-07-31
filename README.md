# Android Loan Calculator App

## Project Overview
A native Android application built with Java and XML that allows users to calculate simple interest and monthly loan repayments based on principal, interest rate, and time.

Developed and submitted as part of the Mobile Application Development and Big Data module (ITMBA2-33) at Eduvos.

## Features
- Input fields for Principal Amount, Interest Rate (%), and Time (in years).
- Two calculation buttons:
  - **Calculate Simple Interest** – calculates interest based on the formula: `(P × R × T) / 100`.
  - **Calculate Loan Repayment** – calculates monthly installments using the amortization formula.
- Quit button to exit the application.
- Comprehensive error validation (handles empty fields gracefully).

## Screenshots
<img width="583" height="583" alt="image" src="https://github.com/user-attachments/assets/9909d2ea-50e9-47dc-91c6-512338c1299a" />

*Figure 1: Simple Interest calculation.*

<img width="583" height="583" alt="image" src="https://github.com/user-attachments/assets/e4ae841a-b724-43bd-b05a-1942ca5630aa" />

*Figure 2: Monthly Loan Repayment calculation.*

<img width="583" height="583" alt="image" src="https://github.com/user-attachments/assets/e4625f9e-8145-4858-bcc7-f4884f628b54" />

*Figure 3: Toast message when fields are left empty.*

## How to Run
This is an Android application.
1. Open the project in **Android Studio**.
2. Connect an Android device or start an emulator.
3. Click **Run** (the green play button).
4. Enter the loan details and press a calculation button to see the result.

## Code Structure
```text
app/
├── src/
│   └── main/
│       ├── java/com/obtech/loancalculatorapp/
│       │   └── MainActivity.java
│       └── res/layout/
│           └── activity_main.xml
├── build.gradle
└── .gitignore
```
## Author
Kamogelo Phale
