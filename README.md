# HolyGather - Church Registration System

HolyGather is an offline-first registration and ticketing system designed for the Marilao United Pentecostal Church.

## Features
- **Role-based Access:** Superadmin (User management), Admin (Scanning & Payments), and User (Members).
- **Conference Types:** Supports Coliseum (Ticket only) and Hotel (Ticket + Food options).
- **QR Code System:** Unique QR codes for members with real-time validation to prevent double-usage.
- **Offline Capability:** Designed to run on a local network without internet access.
- **Cross-Platform:** Accessible via laptops and mobile devices through a local Wi-Fi IP.

## Prerequisites
- Java 17 or higher.
- A local Wi-Fi router (no internet connection required).

## Installation & Setup
1. **Download/Extract** the project to the primary laptop (Server).
2. **Build the project** (requires Maven):
   ```bash
   mvn clean package
   ```
3. **Run the application:**
   ```bash
   java -jar target/holygather-0.0.1-SNAPSHOT.jar
   ```
4. **Initial Login:**
   - **Username:** `superadmin`
   - **Password:** `password`
   *Note: Change this immediately in the management console.*

## Using on Other Devices (Laptops & Phones)
1. Ensure all devices are connected to the same Wi-Fi network as the Server laptop.
2. Find the Local IP Address of the Server laptop (e.g., `192.168.1.100`).
3. Open a browser on any phone or laptop and type: `http://192.168.1.100:8080`.
4. Admins can now use their phone cameras to scan QR codes at the entrance or meal stations.

## Documentation
APA-formatted documentation is available in the `HolyGatherDocu/Documentation.md` file.

## Technical Details
- **Backend:** Spring Boot (Java)
- **Frontend:** Thymeleaf, HTML5, CSS3, JS
- **Database:** H2 (Embedded File-based for persistence)
- **Scanning:** html5-qrcode library (included for offline use)
