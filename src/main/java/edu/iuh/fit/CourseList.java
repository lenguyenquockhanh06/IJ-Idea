package edu.iuh.fit;

import java.util.Arrays;
import java.util.Comparator;
public class CourseList {
    private Course[] courses;
    private int n; // số phần tử hiện có

    public CourseList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Length of array must be greater than 0");
        }
        courses = new Course[capacity];
        n = 0;
    }

    public int size() {
        return n;
    }

    public Course[] getAll() {
        return Arrays.copyOf(courses, n);
    }

    public boolean addCourse(Course c) {
        if (c == null) return false;
        if (findById(c.getId()) != null) {
            System.err.println("ID đã tồn tại, không thêm.");
            return false;
        }
        if (n >= courses.length) {
            System.err.println("Danh sách đã đầy, không thêm.");
            return false;
        }
        courses[n++] = c;
        return true;
    }

    public boolean removeCourse(String id) {
        int idx = indexOf(id);
        if (idx == -1) {
            System.err.println("Không tìm thấy ID để xóa.");
            return false;
        }
        for (int i = idx; i < n - 1; i++) courses[i] = courses[i+1];
        courses[--n] = null;
        return true;
    }

    public Course findById(String id) {
        int idx = indexOf(id);
        return idx == -1 ? null : courses[idx];
    }

    private int indexOf(String id) {
        for (int i = 0; i < n; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) return i;
        }
        return -1;
    }

    public Course[] findByTitle(String keyword) {
        keyword = keyword.toLowerCase();
        Course[] tmp = new Course[n];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (courses[i].getTitle().toLowerCase().contains(keyword)) {
                tmp[cnt++] = courses[i];
            }
        }
        return cnt == 0 ? null : Arrays.copyOf(tmp, cnt);
    }

    public Course[] findByDepartment(String dept) {
        dept = dept.toLowerCase();
        Course[] tmp = new Course[n];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (courses[i].getDepartment().toLowerCase().equals(dept)) {
                tmp[cnt++] = courses[i];
            }
        }
        return cnt == 0 ? null : Arrays.copyOf(tmp, cnt);
    }

    public Course[] sortByTitle() {
        Course[] copy = getAll();
        Arrays.sort(copy, Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER));
        return copy;
    }

    public Course[] findMaxCreditCourses() {
        if (n == 0) return null;
        int max = courses[0].getCredit();
        for (int i = 1; i < n; i++) if (courses[i].getCredit() > max) max = courses[i].getCredit();
        Course[] tmp = new Course[n];
        int cnt = 0;
        for (int i = 0; i < n; i++) if (courses[i].getCredit() == max) tmp[cnt++] = courses[i];
        return Arrays.copyOf(tmp, cnt);
    }

    public String findDepartmentWithMostCourses() {
        if (n == 0) return null;
        String[] depts = new String[n];
        int[] counts = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            String d = courses[i].getDepartment();
            boolean found = false;
            for (int j = 0; j < m; j++) {
                if (depts[j].equalsIgnoreCase(d)) {
                    counts[j]++;
                    found = true;
                    break;
                }
            }
            if (!found) {
                depts[m] = d;
                counts[m] = 1;
                m++;
            }
        }
        int idxMax = 0;
        for (int i = 1; i < m; i++) if (counts[i] > counts[idxMax]) idxMax = i;
        return depts[idxMax];
    }
}
