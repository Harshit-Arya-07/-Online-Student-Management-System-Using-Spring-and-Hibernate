package com.example.studentmgmt;

import com.example.studentmgmt.model.Course;
import com.example.studentmgmt.model.Student;
import com.example.studentmgmt.service.CourseService;
import com.example.studentmgmt.service.FeeService;
import com.example.studentmgmt.service.PaymentService;
import com.example.studentmgmt.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner sc = new Scanner(System.in)) {

            StudentService studentService = ctx.getBean(StudentService.class);
            CourseService courseService = ctx.getBean(CourseService.class);
            FeeService feeService = ctx.getBean(FeeService.class);
            PaymentService paymentService = ctx.getBean(PaymentService.class);

            while (true) {
                System.out.println("\n=== Online Student Management System ===");
                System.out.println("1. Add Course");
                System.out.println("2. List Courses");
                System.out.println("3. Add Student");
                System.out.println("4. List Students");
                System.out.println("5. Assign Course to Student");
                System.out.println("6. Update Student Name");
                System.out.println("7. Delete Student");
                System.out.println("8. View Student");
                System.out.println("9. Pay Fee");
                System.out.println("10. Refund Fee");
                System.out.println("11. List Payments for Student");
                System.out.println("12. List All Payments");
                System.out.println("0. Exit");
                System.out.print("Choose: ");
                String choice = sc.nextLine().trim();
                try {
                    switch (choice) {
                        case "1":
                            System.out.print("Course name: ");
                            String cname = sc.nextLine();
                            System.out.print("Duration (hours): ");
                            Integer dur = Integer.parseInt(sc.nextLine());
                            Long cid = courseService.addCourse(cname, dur);
                            System.out.println("Added course id: " + cid);
                            break;
                        case "2":
                            List<Course> courses = courseService.listCourses();
                            courses.forEach(System.out::println);
                            break;
                        case "3":
                            System.out.print("Student name: ");
                            String sname = sc.nextLine();
                            System.out.print("Initial balance: ");
                            BigDecimal bal = new BigDecimal(sc.nextLine());
                            Long sid = studentService.addStudent(sname, bal);
                            System.out.println("Added student id: " + sid);
                            break;
                        case "4":
                            List<Student> students = studentService.listStudents();
                            students.forEach(System.out::println);
                            break;
                        case "5":
                            System.out.print("Student id: ");
                            Long sidAssign = Long.parseLong(sc.nextLine());
                            System.out.print("Course id: ");
                            Long cidAssign = Long.parseLong(sc.nextLine());
                            studentService.assignCourse(sidAssign, cidAssign);
                            System.out.println("Assigned.");
                            break;
                        case "6":
                            System.out.print("Student id: ");
                            Long sidUpd = Long.parseLong(sc.nextLine());
                            System.out.print("New name: ");
                            String newName = sc.nextLine();
                            studentService.updateStudentName(sidUpd, newName);
                            System.out.println("Updated.");
                            break;
                        case "7":
                            System.out.print("Student id: ");
                            Long sidDel = Long.parseLong(sc.nextLine());
                            studentService.deleteStudent(sidDel);
                            System.out.println("Deleted.");
                            break;
                        case "8":
                            System.out.print("Student id: ");
                            Long sidView = Long.parseLong(sc.nextLine());
                            Student st = studentService.getStudent(sidView);
                            System.out.println(st != null ? st : "Not found");
                            break;
                        case "9":
                            System.out.print("Student id: ");
                            Long sidPay = Long.parseLong(sc.nextLine());
                            System.out.print("Amount: ");
                            BigDecimal amt = new BigDecimal(sc.nextLine());
                            Long pid = feeService.payFee(sidPay, amt);
                            System.out.println("Payment recorded id: " + pid);
                            break;
                        case "10":
                            System.out.print("Student id: ");
                            Long sidRef = Long.parseLong(sc.nextLine());
                            System.out.print("Amount: ");
                            BigDecimal ramt = new BigDecimal(sc.nextLine());
                            Long rid = feeService.refund(sidRef, ramt);
                            System.out.println("Refund recorded id: " + rid);
                            break;
                        case "11":
                            System.out.print("Student id: ");
                            Long sidList = Long.parseLong(sc.nextLine());
                            paymentService.findByStudent(sidList).forEach(System.out::println);
                            break;
                        case "12":
                            paymentService.findAll().forEach(System.out::println);
                            break;
                        case "0":
                            return;
                        default:
                            System.out.println("Invalid choice");
                    }
                } catch (Exception ex) {
                    System.out.println("Operation failed: " + ex.getMessage());
                }
            }
        }
    }
}
