# Gym Management System

A JavaFX desktop application for running a gym. Staff can add, view, delete and save memberships, fitness assessments, personal training packages, shop items and facility bookings.

CMPE313 / ISYE313 Object Oriented Programming, Cyprus International University, Fall 2026/27.

## Team

| Student ID | Name | Module | Shared part |
| --- | --- | --- | --- |
| 22412815 | Mohamed	Abdelrahman | A: Memberships | `DataStore` |
| 22401288 | Mievee Uyu | B: Fitness assessments | `DataObserver` |
| 22410154 | Amazu Wisdom	Chijioke | C: Personal training | `DataManager` |
| 22408428 | Ali	Ibrahim | D: Gym shop | `Main`, `MainView`, `MainController` |
| 22408194 | Astley	Jorge  | E: Facility bookings | `Billable`, UML diagram, README |

## How to run

You need JDK 21. JavaFX 21 is downloaded automatically by Maven the first time, so the first run needs internet.

**In Eclipse**

1. File > Import > Maven > Existing Maven Projects, then choose this folder.
2. Right-click the project > Run As > Maven build...
3. In Goals, type `clean javafx:run`, then click Run.

**From a terminal**

- Windows(Powershell): `.\mvnw.cmd clean javafx:run` for Bash `./mvnw.cmd clean javafx:run`
- macOS or Linux: `sh mvnw clean javafx:run`

Run it from the project folder, because the app reads and saves its files in `data/`.

## What the app does

The main window has five tabs. Every tab works the same way: fill in the form, choose a type and click **Add**, or select a row and click **Delete**. The table and the total under it update straight away, and the data is saved.

| Tab | Types | How each type is calculated | Total shown |
| --- | --- | --- | --- |
| Memberships | Monthly, Annual, Pay-per-visit | price × months; price × 12 with 20% off; price × visits | Total membership revenue |
| Assessments | BMI, Endurance, Flexibility | distance from the healthy BMI range; running pace; reach against a target for the member's age | Average fitness score |
| Training | One-on-one, Partner, Online | 10% off for 10 or more sessions; 1.5 × price for two people; 60% of the price plus weekly check-ins | Total training income |
| Shop | Supplement, Apparel, Drink | 10% markup, half price near expiry; 20% off when overstocked; bottle deposit added | Total stock value |
| Facilities | Court, Pool lane, Sauna | hourly rate, 30% more at peak time; hourly rate × lanes; flat price | Booking income |

Wrong input, such as letters in a number field or an age out of range, shows an error message. Nothing is saved and the app keeps running.

## Project structure

```text
GymManagementSystem/
├── src/main/java/
│   ├── module-info.java
│   ├── main/            Main: starts the app
│   ├── model/           the data and the rules, no JavaFX
│   │   ├── membership/  Membership, MonthlyPlan, AnnualPlan, PayPerVisitPlan, MembershipException
│   │   ├── assessment/  Assessment, BmiAssessment, EnduranceTest, FlexibilityTest, AssessmentException
│   │   ├── training/    TrainingPackage, OneOnOnePackage, PartnerPackage, OnlinePackage, TrainingException
│   │   ├── shop/        ShopItem, Supplement, Apparel, Drink, ShopException
│   │   └── facility/    FacilityBooking, CourtBooking, PoolLaneBooking, SaunaBooking, FacilityException
│   ├── interfaces/      Billable, DataObserver
│   ├── datastore/       DataStore (all data), DataManager (save and load)
│   ├── view/            MainView and one view per tab: form, table, buttons
│   └── controller/      MainController and one controller per tab: what the buttons do
├── data/                one CSV file per module
├── pom.xml              Java and JavaFX versions
├── UML.png              class diagram
└── README.md
```

## How it works

1. The user clicks **Add**. The tab's controller reads the form from its view.
2. The controller creates a model object, for example a `BmiAssessment`. The setters check every value and throw the module's exception if one is wrong. The controller catches it and shows an `Alert`.
3. If the values are fine, the controller adds the object to `DataStore`. There is only one `DataStore`, shared by all tabs (Singleton).
4. `DataStore` calls `dataChanged()` on every `DataObserver` (Observer).
5. The controllers refresh their tables and totals, and `DataManager` saves the CSV files.

When the app starts, `Main` first loads the CSV files and then registers `DataManager` as an observer, so loading never overwrites the files. A missing file just means an empty table.

`Billable` is implemented by memberships, training packages and facility bookings, because a member pays for all three. It lets the app treat them the same way: `getAmount()` gives the amount and `getBillTo()` gives the person who pays.

## Requirement map

Paths are inside `src/main/java/`.

| Req. | Where |
| --- | --- |
| R1 Encapsulation | All classes in `model/`: private fields, and constructors that call the checking setters. Example: `model/assessment/Assessment.java`, `setAge()` |
| R2 Inheritance and abstraction | `Membership`, `Assessment`, `TrainingPackage`, `ShopItem` and `FacilityBooking` are abstract. Each has 3 subclasses that call `super(...)` and override the calculation. Example: `model/assessment/BmiAssessment.java`, `calculateScore()` |
| R3 Polymorphism | `updateTotal()` in each tab's controller. Example: `controller/AssessmentController.java`: loop over `List<Assessment>`, calls `calculateScore()` |
| R4 Interface | `interfaces/Billable.java`, implemented by `Membership`, `TrainingPackage` and `FacilityBooking` |
| R5 Collections and generics | `datastore/DataStore.java`: one typed `ArrayList` per module, for example `ArrayList<Assessment>` |
| R6 Exceptions | `MembershipException`, `AssessmentException`, `TrainingException`, `ShopException`, `FacilityException`: thrown in the model setters, caught in `onAdd()` in each controller. Example: thrown in `Assessment.setAge()`, caught in `AssessmentController.onAdd()` |
| R7 File I/O | `datastore/DataManager.java`: `loadAll()` and `saveAll()`; sample files in `data/` |
| R8 JavaFX GUI | `view/MainView.java` (TabPane) and the five tab views (form, `TableView`, buttons); lambdas in the controllers' constructors |
| R9 MVC | `model/` has no JavaFX imports; the GUI is in `view/` and `controller/` |
| R10 Singleton and Observer | `datastore/DataStore.java`: private constructor, `getInstance()`, `notifyObservers()`; `interfaces/DataObserver.java`: `dataChanged()`, implemented by the five tab controllers and `DataManager` |
| R11 UML | `UML.png` in the project folder |
