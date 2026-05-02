[Car Rental Management System]{.smallcaps}

A Java Programming System Project

Presented to

the Faculty of the College of Computer Studies

Our Lady of Fatima University

In Partial Fulfillment

of the Requirements for the

OOPR212 -- Object Oriented Programming Language II

by

Mark Anthony C. Ureta

April 2026

**TABLE OF CONTENT**

+:-----------:+------------------------------------------------+-------+
| **Chapter   | > **Introduction**                             |       |
| 1:**        |                                                |       |
+-------------+------------------------------------------------+-------+
|             | > 1.1 Background of the Study                  | 1     |
+-------------+------------------------------------------------+-------+
|             | > 1.2 Statement of the Problem                 | 2     |
+-------------+------------------------------------------------+-------+
|             | > 1.2.1 General Problem                        | 3     |
+-------------+------------------------------------------------+-------+
|             | > 1.2.2 Specific Problems                      | 4     |
+-------------+------------------------------------------------+-------+
|             | > 1.3 Objectives of the Project                | 5     |
+-------------+------------------------------------------------+-------+
|             | > 1.3.1 General Objectives                     | 6     |
+-------------+------------------------------------------------+-------+
|             | 1.3.2 Specific Objectives                      | 7     |
+-------------+------------------------------------------------+-------+
|             | 1.4 Scope and Delimitations                    | 7     |
+-------------+------------------------------------------------+-------+
|             | 1.5 Significance of the Study                  | > 9   |
+-------------+------------------------------------------------+-------+
| **Chapter   | > **Theoretical Framework & Related            |       |
| 2: **       | > Literature**                                 |       |
+-------------+------------------------------------------------+-------+
|             | 2.1 Review of Related Literature               | > 10  |
+-------------+------------------------------------------------+-------+
|             |   2.1.1 Foreign Literature                     | > 11  |
+-------------+------------------------------------------------+-------+
|             |   2.1.2 Local Literature                       | > 12  |
+-------------+------------------------------------------------+-------+
|             | 2.2 Review of Related Studies                  | > 13  |
+-------------+------------------------------------------------+-------+
|             | 2.2.1 Foreign Literature                       | > 14  |
+-------------+------------------------------------------------+-------+
|             |          2.2.2 Local Literature                | > 15  |
+-------------+------------------------------------------------+-------+
|             | 2.3 Conceptual Framework (IPO Model)           | > 16  |
+-------------+------------------------------------------------+-------+
| **Chapter   | **Diagram**                                    |       |
| 3: **       |                                                |       |
+-------------+------------------------------------------------+-------+
|             | 3.1 Flowchart                                  | > 17  |
+-------------+------------------------------------------------+-------+
|             | 3.2 Data Relationship Diagram                  | > 18  |
+-------------+------------------------------------------------+-------+
|             | 3.3 Entity Relationship Diagram                | > 19  |
+-------------+------------------------------------------------+-------+
| **Chapter   | **Results and Discussion**                     |       |
| 4:**        |                                                |       |
+-------------+------------------------------------------------+-------+
|             | 4.1 System Implementation                      | > 20  |
+-------------+------------------------------------------------+-------+
|             |   4.1.1 User Module                            | > 21  |
+-------------+------------------------------------------------+-------+
|             |             4.1.2 Admin Module                 | > 22  |
+-------------+------------------------------------------------+-------+
|             | 4.2 The Graphical User Interface (GUI)         | > 23  |
+-------------+------------------------------------------------+-------+
| **Chapter   | **Summary, Conclusion, and Recommendations**   |       |
| 5:**        |                                                |       |
+-------------+------------------------------------------------+-------+
|             | 5.1 Summary of Findings                        | > 24  |
+-------------+------------------------------------------------+-------+
|             | 5.2 Conclusion                                 | > 25  |
+-------------+------------------------------------------------+-------+
|             | 5.3 Recommendations                            | > 26  |
+-------------+------------------------------------------------+-------+

**Chapter 1: Introduction**

**1.1 Background of the Study**

In an era of high mobility, car rental services have become essential
for travelers and businesses. Traditional manual record-keeping---using
logbooks and spreadsheets---is prone to human error, data redundancy,
and slow processing times. This study focuses on automating these
processes through a centralized Java-based desktop application.

**1.2 Statement of the Problem**

**1.2.1 General Problem**

The lack of an automated system leads to inefficiencies in managing
vehicle availability, customer records, and financial transactions.

**1.2.2 Specific Problems**

-   **Difficulty in Tracking:** Difficulty in monitoring which cars are
    currently rented, overdue, or under maintenance.

-   **Data Security:** Risks of physical data loss or unauthorized
    access to customer information.

-   **Billing Errors:** Manual calculation of rental fees and penalties
    often results in discrepancies.

**1.3 Objectives of the Project**

**1.3.1 General Objectives**

To design and develop a robust **Car Rental Management System** that
streamlines the rental process and ensures data integrity using Java and
MySQL.

**1.3.2 Specific Objectives**

-   To create a secure login system for different user levels
    (Admin/Staff).

-   To develop an automated billing system that calculates costs based
    on duration and car type.

-   To generate real-time reports on revenue and fleet status.

**1.4 Scope and Delimitations**

-   **Scope:** The system covers vehicle registration, customer booking,
    rental tracking, return processing, and database management.

-   **Delimitations:** The system is a desktop-based application and
    does not support GPS tracking or online payment gateways (strictly
    cash/manual entry).

**1.5 Significance of the Study**

-   **For Management:** Provides faster decision-making through
    organized data.

-   **For Staff:** Reduces clerical workload and minimizes mathematical
    errors.

-   **For Customers:** Ensures faster service and accurate billing.

**hapter 2: Theoretical Framework & Related Literature**

**2.1 Review of Related Literature**

-   **2.1.1 Foreign Literature:** Studies on the Global Distribution
    System (GDS) and how automation in Western car rental markets has
    optimized fleet utilization.

-   **2.1.2 Local Literature:** Analysis of the growing demand for
    vehicle rentals in the local tourism and logistics sectors.

**2.2 Review of Related Studies**

-   **2.2.1 Foreign Studies:** Research regarding the efficiency of
    **Relational Database Management Systems (RDBMS)** in handling
    high-concurrency transactions.

-   **2.2.2 Local Studies:** Existing local capstone projects focusing
    on Java-based inventory systems and their adaptability to small
    businesses.

**2.3 Conceptual Framework (IPO Model)**

The system follows the **Input-Process-Output** model:

-   **Input:** Customer details, Car specifications, Rental duration.

-   **Process:** Data validation, SQL CRUD operations (Create, Read,
    Update, Delete), Rental cost calculation.

-   **Output:** Rental receipts, Availability reports, Updated database
    records.

This documentation content provides a structured framework for a **Car
Rental Management System** developed using **Java (Swing/JavaFX)** and
**MySQL**. It is designed to move from the conceptual phase to technical
implementation.

**Chapter 1: Introduction**

**1.1 Background of the Study**

In an era of high mobility, car rental services have become essential
for travelers and businesses. Traditional manual record-keeping---using
logbooks and spreadsheets---is prone to human error, data redundancy,
and slow processing times. This study focuses on automating these
processes through a centralized Java-based desktop application.

**1.2 Statement of the Problem**

> **1.2.1 General Problem**
>
> The lack of an automated system leads to inefficiencies in managing
> vehicle availability, customer records, and financial transactions.
>
> **1.2.2 Specific Problems**

-   **Difficulty in Tracking:** Difficulty in monitoring which cars are
    currently rented, overdue, or under maintenance.

-   **Data Security:** Risks of physical data loss or unauthorized
    access to customer information.

-   **Billing Errors:** Manual calculation of rental fees and penalties
    often results in discrepancies.

**1.3 Objectives of the Project**

> **1.3.1 General Objectives**
>
> To design and develop a robust **Car Rental Management System** that
> streamlines the rental process and ensures data integrity using Java
> and MySQL.
>
> **1.3.2 Specific Objectives**

-   To create a secure login system for different user levels
    (Admin/Staff).

-   To develop an automated billing system that calculates costs based
    on duration and car type.

-   To generate real-time reports on revenue and fleet status.

**1.4 Scope and Delimitations**

-   **Scope:** The system covers vehicle registration, customer booking,
    rental tracking, return processing, and database management.

-   **Delimitations:** The system is a desktop-based application and
    does not support GPS tracking or online payment gateways (strictly
    cash/manual entry).

**1.5 Significance of the Study**

-   **For Management:** Provides faster decision-making through
    organized data.

-   **For Staff:** Reduces clerical workload and minimizes mathematical
    errors.

-   **For Customers:** Ensures faster service and accurate billing.

**Chapter 2: Theoretical Framework & Related Literature**

**2.1 Review of Related Literature (use this https://consensus.app/)**

-   **2.1.1 Foreign Literature:** Studies on the Global Distribution
    System (GDS) and how automation in Western car rental markets has
    optimized fleet utilization.

-   **2.1.2 Local Literature:** Analysis of the growing demand for
    vehicle rentals in the local tourism and logistics sectors.

**2.2 Review of Related Studies (use this https://consensus.app/)**

-   **2.2.1 Foreign Studies:** Research regarding the efficiency of
    **Relational Database Management Systems (RDBMS)** in handling
    high-concurrency transactions.

-   **2.2.2 Local Studies:** Existing local capstone projects focusing
    on Java-based inventory systems and their adaptability to small
    businesses.

**2.3 Conceptual Framework (IPO Model)**

![](media/image1.png){width="6.4375in" height="4.013888888888889in"}

**Chapter 3: Diagrams**

**3.1 Flowchart**

The flowchart illustrates the logic from login to vehicle return.

![](media/image2.png){width="5.9070745844269466in"
height="8.06362532808399in"}

**3.2 Data Relationship Diagram**

This describes how data flows between the user interface and the MySQL
database tables.

![](media/image3.png){width="6.4375in" height="4.659722222222222in"}

**3.3 Entity Relationship Diagram (ERD)**

The ERD of Car Rental

![](media/image4.png){width="6.4375in" height="3.702777777777778in"}

**Chapter 4: Results and Discussion**

**4.1 System Implementation**

The system was built using **Java** for the logic and **JDBC (Java
Database Connectivity)** to communicate with the **MySQL** server.

**4.1.1 User Module**

Designed for staff to search for available cars, register customers, and
issue rental agreements.

**4.1.2 Admin Module**

Provides full access to modify the fleet (Add/Delete cars), manage user
accounts, and view financial summaries.

**4.2 The Graphical User Interface (GUI)**

The interface was built using **Java Swing** for a user-friendly
experience.

-   **Dashboard:** Displays a summary of total cars, active rentals, and
    pending returns.

-   **Inventory Tab:** A JTable displaying the MySQL car records with
    \"Update\" and \"Delete\" buttons.

**Chapter 5: Summary, Conclusion, and Recommendations**

**5.1 Summary of Findings**

The development of the Car Rental Management System successfully
automated the manual processes. Testing showed that database updates
occur in real-time, preventing \"double-booking\" of the same vehicle.

**5.2 Conclusion**

The integration of Java and MySQL provides a reliable environment for
managing rental data. Automation significantly reduces the time taken to
process a single rental transaction compared to manual methods.

**5.3 Recommendations**

-   **Cloud Integration:** Future developers should consider migrating
    the MySQL database to a cloud service (like AWS) for remote access.

-   **Mobile Extension:** Developing an Android/iOS version to allow
    customers to book directly from their phones.

-   **Security:** Implementing advanced encryption for user passwords
    and sensitive customer data.

Appendices

![](media/image5.png){width="4.563136482939632in"
height="4.7402449693788276in"}![](media/image6.png){width="6.4375in"
height="2.526388888888889in"}![](media/image7.png){width="6.4375in"
height="2.0993055555555555in"}![](media/image8.png){width="6.4375in"
height="1.4708333333333334in"}![](media/image9.png){width="4.948606736657918in"
height="5.2715693350831145in"}![](media/image10.png){width="6.4375in"
height="1.8173611111111112in"}![](media/image11.png){width="6.4375in"
height="2.4895833333333335in"}![](media/image12.png){width="6.4375in"
height="1.9166666666666667in"}
