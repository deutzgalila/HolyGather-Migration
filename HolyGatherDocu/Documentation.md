# HolyGather: An Automated Offline Registration and Ticketing System for Marilao United Pentecostal Church

**Author:** [Your Name/Student Name]  
**Institution:** [Your School Name]  
**Course:** [Course Name]  
**Instructor:** [Instructor Name]  
**Date:** April 21, 2026

---

## Abstract

The manual registration and payment process for church conferences often leads to administrative inefficiency, particularly when managing diverse event types and meal options. HolyGather is a Java-based offline application designed specifically for the Marilao United Pentecostal Church to streamline attendee registration, payment verification, and entry control. Utilizing QR code technology, the system enables quick scanning for ticket validation and meal claims, preventing double-usage and ensuring accurate tracking. The system operates on a local network, allowing both desktop and mobile devices to access a centralized database without requiring an internet connection. This document outlines the project's background, objectives, system architecture, and technical implementation.

---

## Introduction

In modern religious organizations, large-scale conferences or "gatherings" are pivotal events that require meticulous planning and coordination. The Marilao United Pentecostal Church frequently hosts such events, ranging from ticket-only stadium gatherings to multi-day hotel conferences involving complex meal packages. Currently, these processes—registration, payment collection, and entry verification—are performed manually. 

### Problem Statement
The manual approach presents several challenges:
1. **Bottlenecks:** Long queues at entry points due to manual ticket checking.
2. **Fraud Risk:** Difficulty in verifying if a ticket or meal voucher has already been used.
3. **Logistical Complexity:** Managing optional meal packages (breakfast, lunch, dinner) in a hotel setting is prone to human error when tracked on paper.
4. **Internet Dependency:** Many current digital solutions require constant internet access, which may not be stable or available in all conference venues.

### Objectives
The primary objective of HolyGather is to provide a robust, offline-first digital solution that:
- Automates attendee registration and role-based management.
- Generates unique QR codes for every paid registration.
- Facilitates rapid entry validation and meal claim tracking via mobile scanning.
- Ensures data integrity and security within a local church environment.

---

## Literature Review

### Church Management Systems (ChMS)
Church Management Systems (ChMS) have evolved from simple digital record-keeping tools into comprehensive infrastructures designed to streamline religious operations. Modern congregations are increasingly data-driven, necessitating centralized systems that move beyond manual paper-based methods (Research.com, 2024). Ministry Brands (n.d.) identifies several key benefits of ChMS, including enhanced security through data encryption, efficient financial management, and automated administrative tasks. These systems allow church leaders to shift their focus from repetitive paperwork toward spiritual ministry and community engagement.

The transition from manual to automated systems is primarily driven by the need for data accuracy and institutional memory. Manual procedures often lead to an unmanageable volume of paper records and the risk of losing historical data (Sherpa, 2023). According to Barna Group (2021), a significant majority of pastors now rely on digital tools for administrative purposes, highlighting a widespread adoption of technology within the ecclesiastical sector to prevent communication breakdowns and operational inefficiencies.

### QR Code Technology in Registration and Attendance
Quick Response (QR) code technology, characterized by high storage capacity and rapid readability, has become a staple in modern registration systems (Rajendran & Hamzah, 2021). In the context of event attendance, QR codes offer a contactless, cost-effective, and efficient alternative to traditional sign-in sheets. A systematic review by Hendrawan et al. (2025) found that QR code systems significantly reduce administrative workloads and minimize human error through automated digital records.

Research comparing QR code-based systems with traditional methods concludes that the former provides superior accuracy and real-time tracking capabilities (Roberts & Green, 2020). Security is another critical advantage; unique or dynamic identifiers prevent fraudulent check-ins or "proxy attendance" (Mohammed & Zidan, 2023). User acceptability is also notably high; studies suggest that users perceive QR code registration as efficient and straightforward, which encourages higher participation rates in organizational events (Perin, 2025).

### Synthesis
The integration of QR code technology into a specialized Church Management System represents a strategic innovation for modern religious organizations like the Marilao United Pentecostal Church. While the ChMS provides the backend infrastructure for member data and payment management, QR codes offer a seamless frontend solution for rapid event registration and meal tracking. This combination directly addresses the challenges of manual record-keeping—such as time consumption and data inaccuracy—while fostering a technologically responsive church community.

---

## Methodology

### Design and Development
The system follows the Model-View-Controller (MVC) architectural pattern. 
- **Backend:** Java Spring Boot with JPA (Java Persistence API).
- **Frontend:** Responsive HTML5/CSS3 using Thymeleaf for server-side rendering.
- **Database:** H2 Database Engine for lightweight, file-based offline persistence.
- **Security:** Spring Security for role-based access control (Superadmin, Admin, User).

### Data Collection and Analysis
Registration data is collected through the user interface, where admins can mark payments as complete. Upon payment, the system generates a unique hash, which is encoded into a QR code for the member.

---

## System Design and Implementation

### User Roles
1. **Superadmin:** The primary administrator with full system control, including user management.
2. **Admin (e.g., Pastors/Staff):** Responsible for scanning QR codes at event entrances and meal stations.
3. **Users (Members):** Can view their own registration details and QR codes.

### Conference Types
- **Coliseum Type:** Standard entry ticket validation.
- **Hotel Type:** Entry ticket validation plus optional meal tracking (Breakfast, Lunch, Dinner).

### QR Scanning Workflow
1. Member presents QR code (digital or printed).
2. Admin scans QR code via the mobile-friendly web interface.
3. System verifies:
   - Valid ticket?
   - Already scanned for entry?
   - Meal inclusions (if applicable).
   - Has the meal already been claimed?

---

## Results and Discussion
[To be completed after testing and deployment]

---

## Conclusion
HolyGather addresses the critical administrative needs of the Marilao United Pentecostal Church by digitizing and automating the registration lifecycle. By leveraging offline-first technology and QR codes, the system significantly reduces wait times, eliminates voucher fraud, and provides clear data on attendee participation.

---

## References

Barna Group. (2021). *The state of the church: Technology and digital engagement*. https://www.barna.com

Hendrawan, J., Perwitasari, I. D., & Maulana, F. (2025). QR code-based attendance systems in education: A systematic literature review on data accuracy and sustainable school management. *Proceedings of the International Conference on Computer Science Engineering Social Science and Multi-Disciplinary Studies*, *1*, 80-87.

Ministry Brands. (n.d.). *10 key benefits of church management software*. https://www.ministrybrands.com

Mohammed, A. S., & Zidan, M. A. (2023). Enhanced security in attendance systems using dynamic QR codes. *Journal of Applied Technology*.

Perin, M. A. D. (2025). Technology-assisted attendance monitoring: A case study on QR code system usability and performance. *SPM Online Journal of Technology*.

Rajendran, J., & Hamzah, M. H. I. (2021). QR code based event management system. *Applied Information Technology and Computer Science*, *2*(1), 124-143.

Research.com. (2024). *How church management software supports modern church operations*. https://research.com

Roberts, L., & Green, T. (2020). A comparative study on the implementation of QR code technology for attendance tracking. *Journal of Educational Technology Systems*.

Sherpa, T. N. (2023). *Church management system* [Unpublished project report]. SRM University Sikkim.

Spring.io. (2024). *Spring Boot Framework Documentation*.
