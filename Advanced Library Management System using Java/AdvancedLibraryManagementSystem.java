import java.util.*;
class Book {
 private int bookId;
 private String title;
 private String author;
 private boolean available;
 private String borrowedBy;
 public Book(int bookId, String title, String author) {
 this.bookId = bookId;
 this.title = title;
 this.author = author;
 this.available = true;
 this.borrowedBy = "-";
 }
 public int getBookId() {
 return bookId;
 }
 public String getTitle() {
 return title;
 }
 public boolean isAvailable() {
 return available;
 }
 public String getBorrowedBy() {
 return borrowedBy;
 }
 public void borrow(String userName) {
 available = false;
 borrowedBy = userName;
 }
 public void returnBook() {
 available = true;
 borrowedBy = "-";
 }
 public void display() {
 System.out.println(bookId + " | " + title + " | " + author + " | " +
 (available ? "Available" : "Borrowed") + " | " + borrowedBy);
 }
}
class User {
 protected String name;
 public User(String name) {
 this.name = name;
 }
 public void login() {
 System.out.println(name + " logged in as User");
 }
 public void showRole() {
 System.out.println("Role: User");
 }
}
class Student extends User {
 public Student(String name) {
 super(name);
 }
 public void login() {
 System.out.println(name + " logged in as Student");
 }
 public void showRole() {
 System.out.println("Role: Student");
 }
}
class Librarian extends User {
 public Librarian(String name) {
 super(name);
 }
 @Override
 public void login() {
 System.out.println(name + " logged in as Librarian");
 }
 @Override
 public void showRole() {
 System.out.println("Role: Librarian");
 }
}
class Library {
 private ArrayList<Book> books = new ArrayList<>();
 public void addBook(Book book) {
 books.add(book);
 System.out.println("✅Book Added Successfully!");
 }
 public void viewBooks() {
 if (books.isEmpty()) {
 System.out.println("⚠️No Books Available!");
 return;
 }
 System.out.println("\n📚BOOK LIST");
 System.out.println("ID | Title | Author | Status | Borrowed By");
 System.out.println("----------------------------------------------------------");
 for (Book b : books) {
 b.display();
 }
 }
 public void searchBook(int id) {
 for (Book b : books) {
 if (b.getBookId() == id) {
 System.out.println("✅Book Found!");
 System.out.println("ID | Title | Author | Status | Borrowed By");
 System.out.println("----------------------------------------------------------");
 b.display();
 return;
 }
 }
 System.out.println("❌Book Not Found!");
 }
 public void borrowBook(int id, String studentName) {
 for (Book b : books) {
 if (b.getBookId() == id) {
 if (b.isAvailable()) {
 b.borrow(studentName);
 System.out.println("✅Book Borrowed Successfully!");
 } else {
 System.out.println("❌Book Already Borrowed by " + b.getBorrowedBy());
 }
 return;
 }
 }
 System.out.println("❌Book Not Found!");
 }
 public void returnBook(int id, String studentName) {
 for (Book b : books) {
 if (b.getBookId() == id) {
 if (!b.isAvailable() && b.getBorrowedBy().equals(studentName)) {
 b.returnBook();
 System.out.println("✅Book Returned Successfully!");
 } else {
 System.out.println("❌Return not possible (wrong user or book already
available)");
 }
 return;
 }
 }
 System.out.println("❌Book Not Found!");
 }
 public void deleteBook(int id) {
 Iterator<Book> it = books.iterator();
 while (it.hasNext()) {
 Book b = it.next();
 if (b.getBookId() == id) {
 it.remove();
 System.out.println("✅Book Deleted Successfully!");
 return;
 }
 }
 System.out.println("❌Book Not Found!");
 }
 public void sortBooks() {
 books.sort(Comparator.comparing(Book::getTitle));
 System.out.println("✅Books Sorted by Title!");
 }
 public void statistics() {
 int total = books.size();
 int availableCount = 0;
 int borrowedCount = 0;
 for (Book b : books) {
 if (b.isAvailable()) availableCount++;
 else borrowedCount++;
 }
 System.out.println("\n📊LIBRARY STATISTICS");
 System.out.println("---------------------------------");
 System.out.println("Total Books : " + total);
 System.out.println("Available Books : " + availableCount);
 System.out.println("Borrowed Books : " + borrowedCount);
 }
}
public class AdvancedLibraryManagementSystem {
 static Scanner sc = new Scanner(System.in);
 static Library library = new Library();
 public static void header() {
 System.out.println("===================================================");
 System.out.println(" 📚ADVANCED LIBRARY MANAGEMENT");
 System.out.println("===================================================");
 }
 public static void menu() {
 System.out.println("\n1️⃣Add Book (Librarian)");
 System.out.println("2️⃣View Books");
 System.out.println("3️⃣Search Book");
 System.out.println("4️⃣Borrow Book (Student)");
 System.out.println("5️⃣Return Book (Student)");
 System.out.println("6️⃣Delete Book (Librarian)");
 System.out.println("7️⃣Sort Books");
 System.out.println("8️⃣Library Statistics");
 System.out.println("9️⃣Exit");
 System.out.print("👉 Enter Choice: ");
 }
 public static void main(String[] args) {
 library.addBook(new Book(101, "Java Programming", "James Gosling"));
 library.addBook(new Book(102, "Python Basics", "Guido van Rossum"));
 library.addBook(new Book(103, "Web Development", "Tim Berners-Lee"));
 header();
 System.out.print("Enter Your Name: ");
 String uname = sc.nextLine();
 System.out.println("Select Role:");
 System.out.println("1. Student");
 System.out.println("2. Librarian");
 System.out.print("Enter choice: ");
 int roleChoice = sc.nextInt();
 sc.nextLine();
 User user;
 if (roleChoice == 1) {
 user = new Student(uname);
 } else {
 user = new Librarian(uname);
 }
 user.login();
 user.showRole();
 int ch;
 do {
 menu();
 ch = sc.nextInt();
 sc.nextLine();
 switch (ch){
 case 1:
 if (user instanceof Librarian) {
 System.out.print("Enter Book ID: ");
 int id = sc.nextInt();
 sc.nextLine();
 System.out.print("Enter Book Title: ");
 String title = sc.nextLine();
 System.out.print("Enter Author Name: ");
 String author = sc.nextLine();
 library.addBook(new Book(id, title, author));
 } else {
 System.out.println("❌Only Librarian can Add Books!");
 }
 break;
 case 2:
 library.viewBooks();
 break;
 case 3:
 System.out.print("Enter Book ID to Search: ");
 int sid = sc.nextInt();
 library.searchBook(sid);
 break;
 case 4:
 if (user instanceof Student) {
 System.out.print("Enter Book ID to Borrow: ");
 int bid = sc.nextInt();
 library.borrowBook(bid, user.name);
 } else {
 System.out.println("❌Only Student can Borrow Books!");
 }
 break;
 case 5:
 if (user instanceof Student) {
 System.out.print("Enter Book ID to Return: ");
 int rid = sc.nextInt();
 library.returnBook(rid, user.name);
 } else {
 System.out.println("❌Only Student can Return Books!");
 }
 break;
 case 6:
 if (user instanceof Librarian) {
 System.out.print("Enter Book ID to Delete: ");
 int did = sc.nextInt();
 library.deleteBook(did);
 } else {
 System.out.println("❌Only Librarian can Delete Books!");
 }
 break;
 case 7:
 library.sortBooks();
 break;
 case 8:
 library.statistics();
 break;
 case 9:
 System.out.println("👋Thank You! Visit Again...");
 break;
 default:
 System.out.println("❌Invalid Choice!");
 }
 } while (ch != 9);
 }
}
