# School ID RFID Attendance System

## Project summary
A Java Swing desktop application that records attendance when a registered RFID card ID is entered or scanned into the input field. The sample records are stored in memory and displayed in the attendance list with the date, time, member name, role, and card ID.

## Sample card IDs
- `STU001` — Alex Santos, Student, BSIT 1A
- `STU002` — Jamie Cruz, Student, BSIT 1A
- `STF001` — Morgan Reyes, Staff, Teacher

## OOP pillars used
1. **Encapsulation** — `SchoolMember` keeps `name` and `cardId` private and provides public getter methods. `Student` and `Staff` also keep their specific fields private.
2. **Abstraction** — `SchoolMember` is an abstract class and declares the abstract method `getRole()`.
3. **Inheritance** — `Student` and `Staff` extend `SchoolMember`, reusing its common data and behavior.
4. **Polymorphism** — `recordAttendance()` stores members as `SchoolMember` references and calls `getRole()`. Java runs the overridden implementation belonging to the actual `Student` or `Staff` object.

## Project structure
- `src/SchoolAttendanceApp.java` — application and member classes
- `assets/attendance-icon.png` — sample application icon asset
- `assets/README.txt` — asset note
- `nbproject/` and `build.xml` — Apache NetBeans Ant project configuration

## How to open and run
1. Extract the ZIP file.
2. Open Apache NetBeans.
3. Select **File > Open Project** and choose the extracted `School_ID_RFID_Attendance_System` folder.
4. Run the project (F6), or right-click the project and select **Run**.

The project uses standard Java Swing and does not require an external library.

## Important notes
- This version simulates RFID scanning by accepting a card ID typed into the field. A USB RFID reader that behaves like a keyboard can usually type its scanned ID into that field.
- Attendance records are held in memory and will be cleared when the application closes. A database can be added for permanent storage.
- The GUI is created directly in Java code, not with the NetBeans GUI Builder. Therefore there is no `.form` file in this project; NetBeans `.form` files are only needed for GUI Builder-managed forms. The application remains a valid runnable NetBeans Java project.
