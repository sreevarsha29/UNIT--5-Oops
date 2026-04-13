
import java.util.*;
class Course {
 private String name;
 public Course(String name) {
 this.name = name;
 }
 public String getName() {
 return name;
 }
}
class Student {
 private String name;
 private String regNo;
 private Course course;
 public Student(String name, String regNo, Course course) {
 this.name = name;
 this.regNo = regNo;
 this.course = course;
 }
 public String getRegNo() {
 return regNo;
 }
 public String getName() {
 return name;
 }
 public void setName(String name) {
 this.name = name;
 }
 public void setCourse(Course course) {
 this.course = course;
 }
 public String getCourseName() {
 return course.getName();
 }
 public void display() {
 System.out.println("-------------------------------------------------------");
 System.out.println(" 👤STUDENT PROFILE");
 System.out.println("-------------------------------------------------------");
 System.out.println(" Name : " + name);
 System.out.println(" Register No : " + regNo);
 System.out.println(" Course : " + course.getName());
 System.out.println("-------------------------------------------------------");
 }
}
public class EnrollmentSystem {
 static Scanner sc = new Scanner(System.in);
 static ArrayList<Student> students = new ArrayList<>();
 static Course[] courses = {
 new Course("B.Tech AIDS"),
 new Course("B.E CSE"),
 new Course("B.E Cyber Security"),
 new Course("B.E Biomedical Engineering")
 };
 public static void header() {

System.out.println("=======================================================");
 System.out.println(" 🎓PRINCE DR. K. VASUDEVAN COLLEGE OF ENGINEERING");
 System.out.println(" & TECHNOLOGY");

System.out.println("=======================================================");
 System.out.println(" 🌐www.pkvacet.edu.in | 📧info@pkvacet.edu");
 System.out.println("-------------------------------------------------------");
 }
 public static void showCourses() {
 System.out.println("\n📚AVAILABLE COURSES");
 System.out.println("-------------------------------------------------------");
 for (int i = 0; i < courses.length; i++) {
 System.out.println((i + 1) + ". " + courses[i].getName());
 }
 }
 public static boolean isDuplicate(String reg) {
 for (Student s : students) {
 if (s.getRegNo().equals(reg)) return true;
 }
 return false;
 }
 public static void addStudent() {
 header();
 System.out.println("📝STUDENT ENROLLMENT FORM");
 System.out.println("-------------------------------------------------------");
 System.out.print("Enter Name : ");
 String name = sc.nextLine();
 System.out.print("Enter Register No : ");
 String reg = sc.nextLine();
 if (isDuplicate(reg)) {
 System.out.println("❌Register Number already exists!");
 return;
 }
 showCourses();
 System.out.print("Select Course (1-4): ");
 int ch = sc.nextInt();
 sc.nextLine();
 if (ch < 1 || ch > courses.length) {
 System.out.println("❌Invalid Course!");
 return;
 }
 Student s = new Student(name, reg, courses[ch - 1]);
 students.add(s);
 System.out.println("\n✅ENROLLMENT SUCCESSFUL!");
 s.display();
 }
 public static void viewStudents() {
 header();
 if (students.isEmpty()) {
 System.out.println("⚠️No students enrolled!");
 return;
 }
 System.out.println("📋ENROLLED STUDENTS");
 for (Student s : students) {
 s.display();
 }
 }
 public static void searchStudent() {
 header();
 System.out.print("Enter Register No: ");
 String reg = sc.nextLine();
 for (Student s : students) {
 if (s.getRegNo().equals(reg)) {
 System.out.println("✅Student Found!");
 s.display();
 return;
 }
 }
 System.out.println("❌Student Not Found!");
 }
 public static void updateStudent() {
 header();
 System.out.print("Enter Register No: ");
 String reg = sc.nextLine()
 for (Student s : students) {
 if (s.getRegNo().equals(reg)) {
 System.out.print("New Name: ");
 s.setName(sc.nextLine());
 showCourses();
 System.out.print("New Course: ");
 int c = sc.nextInt();
 sc.nextLine();
 s.setCourse(courses[c - 1]);
 System.out.println("✅Updated Successfully!");
 return;
 }
 }
 System.out.println("❌Student Not Found!");
 }
 public static void deleteStudent() {
 header();
 System.out.print("Enter Register No: ");
 String reg = sc.nextLine();
 Iterator<Student> it = students.iterator();
 while (it.hasNext()) {
 Student s = it.next();
 if (s.getRegNo().equals(reg)) {
 it.remove();
 System.out.println("✅Student Deleted!");
 return;
 }
 }
 System.out.println("❌Student Not Found!");
 }
 public static void stats() {
 header();
 int[] count = new int[courses.length];
 for (Student s : students) {
 for (int i = 0; i < courses.length; i++) {
 if (s.getCourseName().equals(courses[i].getName())) {
 count[i]++;
 }
 }
 }
 System.out.println("📊COURSE STATISTICS");
 for (int i = 0; i < courses.length; i++) {
 System.out.println(courses[i].getName() + " : " + count[i]);
 }
 }
 public static void sortStudents() {
 students.sort(Comparator.comparing(Student::getName));
 System.out.println("✅Students Sorted!");
 }
 public static void menu() {
 System.out.println("\n🏫STUDENT ENROLLMENT PORTAL");
 System.out.println("-------------------------------------------------------");
 System.out.println("1️⃣ Add Student");
 System.out.println("2️⃣ View Students");
 System.out.println("3️⃣ Search Student");
 System.out.println("4️⃣ Update Student");
 System.out.println("5️⃣ Delete Student");
 System.out.println("6️⃣ Course Statistics");
 System.out.println("7️⃣ Sort Students");
 System.out.println("8️⃣ Exit");
 System.out.println("-------------------------------------------------------");
 System.out.print("👉 Enter your choice: ");
 }
 public static void main(String[] args) {
 int choice;
 do {
 header();
 menu();
 choice = sc.nextInt();
 sc.nextLine();
 switch (choice) {
 case 1: addStudent(); break;
 case 2: viewStudents(); break;
 case 3: searchStudent(); break;
 case 4: updateStudent(); break;
 case 5: deleteStudent(); break;
 case 6: stats(); break;
 case 7: sortStudents(); break;
 case 8: System.out.println("👋Thank You! Visit Again"); break;
 default: System.out.println("❌Invalid Choice!");
 }
 } while (choice != 8);
 }
}
Output:

Result:
The Student Enrollment System program was executed successfully. It can add, view, search,
update, delete, sort students and display course statistics using Java OOPS concepts.