# 🚗 EasyWash
> **Easy Booking · Fast Wash · Sparkling Clean**

ระบบจองคิวล้างรถออนไลน์ที่ช่วยให้ลูกค้าสามารถเลือกเวลาที่สะดวก และช่วยให้ร้านบริหารจัดการคิวได้อย่างมีประสิทธิภาพ โดยมีการแสดงข้อมูล log และสรุปภาพรายรับโดยภาพรวม

---

## 📌 ภาพรวมโปรเจกต์

EasyWash เป็นแอปพลิเคชัน Desktop ที่พัฒนาด้วยภาษา **Java (Swing)** และใช้ **MySQL** เป็นฐานข้อมูล สำหรับรายวิชา Object-Oriented Programming โดยรองรับผู้ใช้งาน 2 ประเภท คือ **User (ลูกค้า)** และ **Admin (ผู้ดูแลร้าน)**

---

## ✨ ฟีเจอร์หลัก

### 🔐 Login & Register
- ล็อกอินด้วย Username และ Password
- สมัครสมาชิกพร้อมกรอกชื่อ, นามสกุล, รหัสผ่าน และเบอร์โทรศัพท์

### 👤 Profile
- แสดงข้อมูลส่วนตัว (ชื่อ, นามสกุล, เบอร์โทร, รูปโปรไฟล์)
- เปลี่ยนรูปโปรไฟล์ได้
- **User** — ดูประวัติการจองคิวของตนเอง
- **Admin** — ดูข้อมูลการจองของลูกค้าทั้งหมด

### 📅 Booking Service
- **CalendarView** — เลือกวันที่ต้องการจอง
- **BookingDayView** — เลือก Time Slot ที่ต้องการ
- **ServiceView** — เลือกบริการที่ต้องการ (Car Wash, Vacuum, Waxing, Ozone Sterilization ฯลฯ)
- **DetailCustomer** — กรอกข้อมูลรถ (ยี่ห้อ, ป้ายทะเบียน, เวลารับรถ, รูปรถ) พร้อมแสดงราคารวม

### 🛠️ Service Menu
| Role | สิทธิ์การใช้งาน |
|------|----------------|
| User | ดูรายการบริการ |
| Admin | ดู + เพิ่ม (Add) + ลบ (Delete) + แก้ไข (Update) |

### 📊 Dashboard *(Admin เท่านั้น)*
- **Result** — กราฟ Bar Chart แสดงรายได้รายเดือน
- **Log** — ตารางข้อมูลการจองทั้งหมด (ID, ชื่อ, บริการ, ราคา, เวลา, ป้ายทะเบียน)
- **Queue** — คิวลูกค้าจัดกลุ่มตามวันที่ พร้อมเวลาและรายการบริการ

---

## 🧱 OOP Concepts ที่ใช้

| Concept | การนำไปใช้ |
|---------|-----------|
| **Inheritance** | `BookingDayController extends BaseController`, `BookingImp extends Booking` |
| **Interface** | `interface ID` — กำหนด method `login()` และ `register()` |
| **Abstract Class** | `abstract class Booking` — เก็บข้อมูลหลักของการจอง |
| **Encapsulation** | ตัวแปร `private` พร้อม getter/setter ทุก attribute |
| **Override** | `@Override` method `login()` และ `register()` จาก interface ID |
| **Overload** | method `showSelectedServices()` รับ parameter ต่างกัน |

---

## 🗄️ เทคโนโลยีที่ใช้

- **Language:** Java
- **GUI:** Java Swing (JFrame, JTable, JScrollPane, MDI Form)
- **Database:** MySQL (via JDBC)
- **IDE:** NetBeans / IntelliJ IDEA

---

## 🚀 วิธีติดตั้งและรันโปรเจกต์

1. **Clone repository**
   ```bash
   git clone <repository-url>
   cd OOP_Easy_Wash
   ```

2. **ตั้งค่าฐานข้อมูล**
   - สร้าง database ใน MySQL
   - รัน SQL script ใน `/database`
   - แก้ไขค่า connection ใน `DatabaseConnection.java`

3. **เพิ่ม MySQL Connector**
   - เพิ่ม `mysql-connector-java.jar` ใน classpath ของโปรเจกต์

4. **รันโปรแกรม**
   - รัน `/login_main/MainLogin.java` เพื่อเปิดหน้า Login

---
