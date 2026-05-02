# Technical Evaluation Form

| **Date** | April 28, 2026 |
| :-: | - |
| **Course Code / Description** | OOPR212 – Object Oriented Programming II |
| **Project** | Church Registration System : HolyGather |
| **Submitted by** | Galila, Deutz Cymar G. |
| **Submitted to** | Mr. Mark Anthony C. Ureta |

### Technical Evaluation

Please evaluate the system by checking (✓) the rating that best reflects your assessment.
**Numerical Rating Equivalent:** 5 - Highly Acceptable, 4 - Very Acceptable, 3 - Acceptable, 2 - Moderately Acceptable, 1 - Unacceptable

| Characteristics | Sub-Characteristics | Descriptions | 5 | 4 | 3 | 2 | 1 |
| :--- | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **Functionality** | Functional Completeness | The system performs all required church registration tasks: member registration, conference management, UUID generation, and meal tracking. | | | | | |
| | Functional Correctness | UUIDs are generated uniquely and validation accurately prevents double-usage of tickets and meal vouchers. | | | | | |
| | Functional Appropriateness | The system directly supports the Marilao UPC workflow, replacing manual record-keeping with automated UUID-based check-ins. | | | | | |
| **Efficiency** | Time Behavior | The application responds instantly to UUID searches and updates member status in real-time. | | | | | |
| | Resource Utilization | The Java application and MariaDB database run efficiently with minimal memory and CPU usage on standard hardware. | | | | | |
| | Capacity | The system comfortably handles large attendee lists and concurrent conference data without performance degradation. | | | | | |
| **Compatibility** | Interoperability | The application communicates reliably with the MariaDB database and integrates seamlessly with the UI for real-time updates. | | | | | |
| | Co-existence | The software runs alongside other standard office applications without interference or system conflicts. | | | | | |
| **Usability** | Appropriateness | The interface is specifically designed for church staff, featuring high-contrast elements and intuitive navigation. | | | | | |
| | Learnability | New admins can operate the system with minimal training due to the clear layout and straightforward UUID search process. | | | | | |
| | Operability | Users can easily manage the dashboard, search for members via UUID, and access superuser settings without confusion. | | | | | |
| | User Interface Aesthetics | The dashboard is visually clean and organized, using the official church branding and readable typography. | | | | | |
| **Reliability** | Maturity | The system remains stable during extended continuous operation throughout multi-day conferences. | | | | | |
| | Availability | All functions, including the UUID checker and registration panels, are consistently accessible. | | | | | |
| | Fault Tolerance | The system handles invalid UUID inputs and database connection issues gracefully without crashing. | | | | | |
| | Recoverability | The system ensures data persistence even after unexpected shutdowns, utilizing MariaDB's robust storage engine. | | | | | |
| **Maintainability** | Modularity | The source code is organized into distinct packages (model, repository, ui, util) so that individual parts can be updated independently. | | | | | |
| | Modifiability | Conference details, pricing, and user roles can be easily adjusted within the system settings or directly via database management. | | | | | |
| **Portability** | Installability | The system is easily set up by deploying the MariaDB database, importing the schema, and launching the application. | | | | | |

---

**Respondent's Name:** \_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_
**Type of Respondent:** [ ] End User [ ] IT Expert
**Signature:** \_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_
