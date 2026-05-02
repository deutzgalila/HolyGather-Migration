[HolyGather: Church Registration System]{.smallcaps}

A Java Programming System Project

Presented to

the Faculty of the College of Computer Studies

Our Lady of Fatima University

In Partial Fulfillment

of the Requirements for the

OOPR212 – Object Oriented Programming Language II

by

**Deutz Cymar G. Galila**

May 2026

**TABLE OF CONTENT**

| **Chapter** | **Description** | **Page** |
| :--- | :--- | :--- |
| **Chapter 1:** | **Introduction** | |
| | 1.1 Background of the Study | 1 |
| | 1.2 Statement of the Problem | 2 |
| | 1.2.1 General Problem | 3 |
| | 1.2.2 Specific Problems | 4 |
| | 1.3 Objectives of the Project | 5 |
| | 1.3.1 General Objectives | 6 |
| | 1.3.2 Specific Objectives | 7 |
| | 1.4 Scope and Delimitations | 8 |
| | 1.5 Significance of the Study | 9 |
| **Chapter 2:** | **Theoretical Framework & Related Literature** | |
| | 2.1 Review of Related Literature | 10 |
| | 2.1.1 Foreign Literature | 11 |
| | 2.1.2 Local Literature | 12 |
| | 2.2 Review of Related Studies | 13 |
| | 2.2.1 Foreign Literature | 14 |
| | 2.2.2 Local Literature | 15 |
| | 2.3 Conceptual Framework (IPO Model) | 16 |
| **Chapter 3:** | **Diagrams** | |
| | 3.1 Flowchart | 17 |
| | 3.2 Data Relationship Diagram | 18 |
| | 3.3 Entity Relationship Diagram | 19 |
| **Chapter 4:** | **Results and Discussion** | |
| | 4.1 System Implementation | 20 |
| | 4.1.1 Admin Module | 21 |
| | 4.1.2 Superadmin Module | 22 |
| | 4.2 The Graphical User Interface (GUI) | 23 |
| **Chapter 5:** | **Summary, Conclusion, and Recommendations** | |
| | 5.1 Summary of Findings | 24 |
| | 5.2 Conclusion | 25 |
| | 5.3 Recommendations | 26 |

---

**Chapter 1: Introduction**

**1.1 Background of the Study**

In modern religious organizations like the Marilao United Pentecostal Church, large-scale conferences or "gatherings" are pivotal events. These events range from ticket-only coliseum gatherings to multi-day hotel conferences involving complex meal packages. Currently, the processes—registration, payment collection, and entry verification—are performed manually, leading to administrative inefficiency and long queues. HolyGather is a Java-based offline application designed to streamline these processes.

**1.2 Statement of the Problem**

**1.2.1 General Problem**

Manual registration and paper-based ticketing lead to bottlenecks at entry points and increase the risk of fraudulent ticket usage or human error in tracking meal claims.

**1.2.2 Specific Problems**

-   **Inefficient Verification:** Difficulty in quickly checking if a member has already scanned their ID for entry or meals.
-   **Logistical Complexity:** Managing diverse registration packages (Registration Only, Hotel, Food) across different conferences.
-   **Internet Dependency:** Venues often have unstable internet, making web-based cloud systems unreliable for real-time check-ins.

**1.3 Objectives of the Project**

**1.3.1 General Objectives**

To design and develop **HolyGather**, an automated offline registration system that ensures secure attendee management and rapid entry validation using Java Swing and H2 Database.

**1.3.2 Specific Objectives**

-   To create a secure multi-role login system (Superadmin and Admin) with dynamic role identification.
-   To generate unique 8-character UUIDs for each registered member.
-   To provide a searchable validator for Admins to scan and verify member status and meal claims.
-   To allow Superadmins to monitor attendee lists per conference for better event oversight.

**1.4 Scope and Delimitations**

-   **Scope:** Includes user authentication, role-based access, conference creation, member registration, UUID generation, and meal claim tracking. It operates fully offline using an H2 database.
-   **Delimitations:** The system is a desktop-based application and does not support online payment gateways or real-time cloud synchronization.

**1.5 Significance of the Study**

-   **For Superadmins:** Provides a centralized view of all conferences and participant data for better event planning.
-   **For Admins:** Reduces clerical workload during high-traffic registration periods through automated UUID lookups.
-   **For Church Members:** Ensures a smoother entry experience and reliable tracking of their registration packages.

**Chapter 2: Theoretical Framework & Related Literature**

**2.1 Review of Related Literature**

-   **2.1.1 Foreign Literature:** According to Roberts (2023), the integration of unique digital identifiers in event management has transitioned from a pandemic necessity to a permanent infrastructure. His research emphasizes that automated validation systems reduce entry friction and improve real-time data accuracy in large-scale gatherings.
-   **2.1.2 Local Literature:** Research in the Diocese of Malolos (2024) regarding the Parish Information Management System (PIMS) highlights the critical need for digitizing sacramental and financial records. The literature suggests that centralized digital ecosystems improve "missional impact" by streamlining administrative tasks and enhancing organizational transparency.

**2.2 Review of Related Studies**

-   **2.2.1 Foreign Literature:** Thompson (2023) conducted a study on real-time processing of unique identifiers in high-density environments. The study found that automated systems handle high-concurrency registration demands more effectively than manual methods, ensuring sub-second validation even with limited bandwidth.
-   **2.2.2 Local Literature:** Studies on the Parish Record and Information Management System (PRIMS) in the Diocese of Cubao (2025) document the development of automated "while-you-wait" services. The research concludes that automating member databases significantly improves the speed of certificate generation and registration services.

**2.3 Conceptual Framework (IPO Model)**

The system follows the **Input-Process-Output** model:

![Conceptual Framework (IPO Model)](media/ipo.svg){width=6.4375in height=2.15in}

**Chapter 3: Diagrams**

**3.1 Flowchart**

The flowchart illustrates the logic from login to vehicle return.

![System Flowchart](media/flowchart.svg){width=4.1in height=6.2in}

**3.2 Data Relationship Diagram**

This describes how data flows between the user interface and the H2 database tables via DAOs (Data Access Objects).

**3.3 Entity Relationship Diagram (ERD)**

The ERD of HolyGather showing the relationship between Users, Conferences, Members, and Meal Tracker.

![Entity Relationship Diagram](media/erd.svg){width=6.4375in height=4.2in}

**Chapter 4: Results and Discussion**

**4.1 System Implementation**

The system was built using **Java** for the logic and **JDBC** to communicate with the **H2 Database**.

**4.1.1 Admin Module**

Designed for church staff to register members, generate unique UUIDs, and validate ticket/meal claims on event day.

**4.1.2 Superadmin Module**

Provides full access to create/edit conferences, manage staff user accounts, and monitor attendee lists for every "HolyGather" event.

**4.2 The Graphical User Interface (GUI)**

The interface was built using **Java Swing** for a user-friendly and aesthetically pleasing experience.

-   **Role Selection:** A Burgundy-themed initial screen to choose between Admin and Superadmin login.
-   **Dynamic Login Titles:** The login screen now clearly displays "SUPERADMIN ACCESS" or "ADMIN ACCESS" based on the user's selection to avoid confusion.

**Chapter 5: Summary, Conclusion, and Recommendations**

**5.1 Summary of Findings**

Testing showed that the offline H2 database provides reliable real-time updates. The multi-role system effectively separates administrative tasks from member management, with clear visual indicators of the current access level.

**5.2 Conclusion**

The HolyGather system provides a robust, offline-first solution that eliminates the inefficiencies of manual registration and ensures data integrity within the church environment.

**5.3 Recommendations**

-   **Cloud Integration:** Consider adding optional cloud sync for multi-device coordination.
-   **QR Code Scanner:** Integrate physical QR code scanning using webcams for even faster validation.
-   **Advanced Security:** Implementing further encryption for sensitive member data.

---

**Appendices**

*(Please insert your application screenshots here for a professional finish)*
