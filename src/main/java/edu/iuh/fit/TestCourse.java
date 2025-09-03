package edu.iuh.fit;

import java.util.Scanner;


public class TestCourse {
    private static CourseList courseList;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Nhap kich thuoc danh sach khoa hoc: ");
        int size = Integer.parseInt(sc.nextLine());
        courseList = new CourseList(size);

        boolean running = true;
        while (running) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addCourse(); break;
                case "2": listCourses(); break;
                case "3": removeCourse(); break;
                case "4": findById(); break;
                case "5": findByTitle(); break;
                case "6": findByDepartment(); break;
                case "7": sortByTitle(); break;
                case "8": findMaxCredit(); break;
                case "9": findDeptMostCourses(); break;
                case "0": running = false; break;
                default: System.out.println("Lựa chọn không hợp lệ."); break;
            }
        }
        System.out.println("Kết thúc chương trình.");
    }

    private static void showMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Them khoa hoc");
        System.out.println("2. In danh sach khoa hoc");
        System.out.println("3. Xoa khoa hoc theo ma");
        System.out.println("4. Tim khoa hoc theo ma");
        System.out.println("5. Tim khoa hoc theo tên (tương đối)");
        System.out.println("6. Tìm khóa học theo khoa");
        System.out.println("7. Sắp xếp theo tên và in");
        System.out.println("8. Tìm khóa học có số tín chỉ lớn nhất");
        System.out.println("9. Tìm khoa có nhiều khóa học nhất");
        System.out.println("0. Thoát");
        System.out.print("Chọn: ");
    }

    private static void addCourse() {
        try {
            System.out.print("Mã (id): ");
            String id = sc.nextLine();
            System.out.print("Tên (title): ");
            String title = sc.nextLine();
            System.out.print("Số tín chỉ (credit): ");
            int credit = Integer.parseInt(sc.nextLine());
            System.out.print("Khoa (department): ");
            String dept = sc.nextLine();
            Course c = new Course(id, title, credit, dept);
            if (courseList.addCourse(c)) {
                System.out.println("Thêm thành công.");
            }
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }

    private static void listCourses() {
        Course[] arr = courseList.getAll();
        if (arr.length == 0) System.out.println("(Danh sách rỗng)");
        else {
            System.out.println(String.format("%-8s | %-30s | %-6s | %-15s", "ID", "Title", "Credit", "Department"));
            for (Course c : arr) System.out.println(c);
        }
    }

    private static void removeCourse() {
        System.out.print("Nhập mã cần xóa: ");
        String id = sc.nextLine();
        if (courseList.removeCourse(id)) System.out.println("Xóa thành công.");
    }

    private static void findById() {
        System.out.print("Nhập mã cần tìm: ");
        String id = sc.nextLine();
        Course c = courseList.findById(id);
        System.out.println(c == null ? "Không tìm thấy" : c);
    }

    private static void findByTitle() {
        System.out.print("Nhập từ khóa tên: ");
        String kw = sc.nextLine();
        Course[] res = courseList.findByTitle(kw);
        if (res == null) System.out.println("Không tìm thấy");
        else for (Course c : res) System.out.println(c);
    }

    private static void findByDepartment() {
        System.out.print("Nhập tên khoa: ");
        String dept = sc.nextLine();
        Course[] res = courseList.findByDepartment(dept);
        if (res == null) System.out.println("Không tìm thấy");
        else for (Course c : res) System.out.println(c);
    }

    private static void sortByTitle() {
        Course[] sorted = courseList.sortByTitle();
        for (Course c : sorted) System.out.println(c);
    }

    private static void findMaxCredit() {
        Course[] arr = courseList.findMaxCreditCourses();
        if (arr == null) System.out.println("Không có");
        else for (Course c : arr) System.out.println(c);
    }

    private static void findDeptMostCourses() {
        String dept = courseList.findDepartmentWithMostCourses();
        System.out.println(dept == null ? "Không có dữ liệu" : "Khoa có nhiều khóa học nhất: " + dept);
    }
}
