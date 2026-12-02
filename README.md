# FizzBuzz Team

## สมาชิกและหน้าที่

| ชื่อ                   | รหัสนักศึกษา | Branch            | หน้าที่                     |
| ---------------------- | ------------ | ----------------- | --------------------------- |
| ธนภูมิ แทนทุมมา        | 673380271-3  | `Thanaphumi_2713` | Fizz                        |
| พิสิษฐ์ ทรัพย์อุดมโชติ | 673380285-2  | `Phisit_2852`     | Buzz                        |
| ปุณณวิชญ์ พงษ์สวโรจน์  | 673380281-0  | `Punnavit_2810`   | FizzBuzz                    |
| เพชรภิญโญ ธนศิรินรากร  | 673380073-7  | `petpinyo_0737`   | DefaultRule และ integration |

โปรเจกต์สำหรับ Lab 3 วิชา Software Engineering พัฒนาโปรแกรม FizzBuzz ด้วยภาษา Java โดยใช้ JUnit ทดสอบและฝึกกระบวนการ Test-driven development (TDD) รวมถึงการทำงานร่วมกันผ่าน Git และ GitHub

## กติกา

โปรแกรมแสดงผลตัวเลข 1–100 ทีละบรรทัด โดยใช้กฎตามลำดับดังนี้:

- หารด้วย 3 และ 5 ลงตัว: แสดง `FizzBuzz`
- หารด้วย 3 ลงตัว: แสดง `Fizz`
- หารด้วย 5 ลงตัว: แสดง `Buzz`
- กรณีอื่น: แสดงตัวเลขเดิม

## สิ่งที่ต้องติดตั้ง

- JDK 21
- Maven

## วิธีรันและทดสอบ

จาก root ของ repository ให้เข้าโฟลเดอร์โปรเจกต์แล้วรันคำสั่ง:

```sh
cd Project/FizzBuzz
mvn clean test
java -cp target/classes main.MainProgram
```

คำสั่ง `mvn` คอมไพล์โปรแกรมและรันชุดทดสอบ จากนั้นคำสั่ง `java` จะแสดงผล FizzBuzz ตั้งแต่ 1 ถึง 100

## โครงสร้างโปรเจกต์

- `Project/FizzBuzz/src/main/` — โปรแกรมและกฎ FizzBuzz
- `Project/FizzBuzz/src/test/` — unit test และ integration test
- `Project/TestSuite/` — ไฟล์บันทึกกรณีทดสอบ
- `AboutMyTeam/` — ข้อมูลการทำงานร่วมกันของทีม
