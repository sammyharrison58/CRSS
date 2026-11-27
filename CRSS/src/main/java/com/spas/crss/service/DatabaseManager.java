package com.spas.crss.service;

import com.spas.crss.model.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class DatabaseManager {
    private final Map<String, Student> students = new HashMap<>();
    private final Map<String, Lecturer> lecturers = new HashMap<>();
    private final Map<String, CoD> cods = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>();
    private final Map<String, Registration> registrations = new HashMap<>();
    private final Map<String, Schedule> schedules = new HashMap<>();

    private final AtomicInteger regCounter = new AtomicInteger(1000);
    private final AtomicInteger schedCounter = new AtomicInteger(500);

    // Predefined rooms and time slots for scheduling
    private final List<String> rooms = Arrays.asList("Lab A", "Lab B", "Room 101", "Room 102", "Hall C", "Room 205");
    private final List<String> days = Arrays.asList("Monday", "Tuesday", "Wednesday", "Thursday", "Friday");
    private final List<String[]> timeSlots = Arrays.asList(
            new String[]{"08:00", "10:00"},
            new String[]{"10:00", "12:00"},
            new String[]{"12:00", "14:00"},
            new String[]{"14:00", "16:00"},
            new String[]{"16:00", "18:00"}
    );

    public DatabaseManager() {
        seedData();
    }

    private void seedData() {
        // CoD
        CoD cod = new CoD("COD001", "Dr. Jane Wambui", "jane.wambui@uni.ac.ke", "cod123", "Computer Science");
        cods.put(cod.getCodId(), cod);

        // Lecturers
        Lecturer l1 = new Lecturer("LEC001", "Prof. John Kamau", "john.kamau@uni.ac.ke", "lec123", "Computer Science");
        Lecturer l2 = new Lecturer("LEC002", "Dr. Mary Achieng", "mary.achieng@uni.ac.ke", "lec123", "Computer Science");
        Lecturer l3 = new Lecturer("LEC003", "Mr. Peter Ochieng", "peter.ochieng@uni.ac.ke", "lec123", "Computer Science");
        lecturers.put(l1.getLecturerId(), l1);
        lecturers.put(l2.getLecturerId(), l2);
        lecturers.put(l3.getLecturerId(), l3);

        // Students
        Student s1 = new Student("STU001", "Sammy Harrison Libendi", "sammy@student.uni.ac.ke", "stu123");
        Student s2 = new Student("STU002", "Joseph Omondi Ougo", "joseph@student.uni.ac.ke", "stu123");
        Student s3 = new Student("STU003", "Jackson Gitahi", "jackson@student.uni.ac.ke", "stu123");
        Student s4 = new Student("STU004", "Derick Abade Okeyo", "derick@student.uni.ac.ke", "stu123");
        Student s5 = new Student("STU005", "Linus Ayieko Omwoyo", "linus@student.uni.ac.ke", "stu123");
        students.put(s1.getStudentId(), s1);
        students.put(s2.getStudentId(), s2);
        students.put(s3.getStudentId(), s3);
        students.put(s4.getStudentId(), s4);
        students.put(s5.getStudentId(), s5);

        // Courses for current semester
        String sem = "2026/2027 Sem 1";
        Course c1 = new Course("CCS3201", "Software Engineering Principles", 3, 40, sem);
        Course c2 = new Course("CCS3202", "Database Systems", 3, 35, sem);
        Course c3 = new Course("CCS3203", "Operating Systems", 3, 30, sem);
        Course c4 = new Course("CCS3101", "Data Structures & Algorithms", 3, 40, sem);
        Course c5 = new Course("CCS3102", "Object Oriented Programming", 3, 45, sem);
        Course c6 = new Course("CCS3301", "Computer Networks", 3, 30, sem);
        Course c7 = new Course("CCS3302", "Web Application Development", 3, 35, sem);
        Course c8 = new Course("MAT2101", "Discrete Mathematics", 3, 50, sem);

        c1.addPrerequisite("CCS3101");
        c2.addPrerequisite("CCS3101");
        c3.addPrerequisite("CCS3102");
        c6.addPrerequisite("CCS3101");
        c7.addPrerequisite("CCS3102");

        courses.put(c1.getCourseCode(), c1);
        courses.put(c2.getCourseCode(), c2);
        courses.put(c3.getCourseCode(), c3);
        courses.put(c4.getCourseCode(), c4);
        courses.put(c5.getCourseCode(), c5);
        courses.put(c6.getCourseCode(), c6);
        courses.put(c7.getCourseCode(), c7);
        courses.put(c8.getCourseCode(), c8);

        // Assign some lecturers
        c1.setLecturer(l1); l1.addCourse(c1);
        c2.setLecturer(l2); l2.addCourse(c2);
        c3.setLecturer(l1); l1.addCourse(c3);
        c4.setLecturer(l3); l3.addCourse(c4);
        c5.setLecturer(l2); l2.addCourse(c5);
        c6.setLecturer(l3); l3.addCourse(c6);
        // c7 and c8 unassigned for demo

        // Some sample schedules (pre-generated for demo)
        Schedule sch1 = new Schedule("SCH501", "Monday", "08:00", "10:00", "Lab A");
        sch1.setCourse(c1); c1.setSchedule(sch1); schedules.put(sch1.getScheduleId(), sch1);

        Schedule sch2 = new Schedule("SCH502", "Monday", "10:00", "12:00", "Room 101");
        sch2.setCourse(c2); c2.setSchedule(sch2); schedules.put(sch2.getScheduleId(), sch2);

        Schedule sch3 = new Schedule("SCH503", "Tuesday", "08:00", "10:00", "Lab B");
        sch3.setCourse(c3); c3.setSchedule(sch3); schedules.put(sch3.getScheduleId(), sch3);

        Schedule sch4 = new Schedule("SCH504", "Wednesday", "14:00", "16:00", "Hall C");
        sch4.setCourse(c4); c4.setSchedule(sch4); schedules.put(sch4.getScheduleId(), sch4);

        Schedule sch5 = new Schedule("SCH505", "Thursday", "10:00", "12:00", "Room 102");
        sch5.setCourse(c5); c5.setSchedule(sch5); schedules.put(sch5.getScheduleId(), sch5);

        Schedule sch6 = new Schedule("SCH506", "Friday", "08:00", "10:00", "Room 205");
        sch6.setCourse(c6); c6.setSchedule(sch6); schedules.put(sch6.getScheduleId(), sch6);
    }

    // ========== Auth ==========
    public Object login(String id, String password) {
        if (students.containsKey(id) && students.get(id).getPassword().equals(password)) {
            return students.get(id);
        }
        if (lecturers.containsKey(id) && lecturers.get(id).getPassword().equals(password)) {
            return lecturers.get(id);
        }
        if (cods.containsKey(id) && cods.get(id).getPassword().equals(password)) {
            return cods.get(id);
        }
        return null;
    }

    // ========== Student operations ==========
    public List<Course> getCoursesForSemester(String semester) {
        return courses.values().stream()
                .filter(c -> c.getSemester().equals(semester))
                .collect(Collectors.toList());
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }

    public Course getCourse(String code) {
        return courses.get(code);
    }

    public String registerStudentForCourses(Student student, List<String> courseCodes, String semester) {
        // Check credit limit first (preliminary)
        int newCredits = 0;
        List<Course> toRegister = new ArrayList<>();
        for (String code : courseCodes) {
            Course c = courses.get(code);
            if (c == null) return "Error: Course " + code + " not found.";
            if (!c.getSemester().equals(semester)) return "Error: Course " + code + " not offered this semester.";
            toRegister.add(c);
            newCredits += c.getCreditHours();
        }

        int current = student.getCurrentCredits();
        if (current + newCredits > student.getMaxCredits()) {
            return "Error: Credit limit exceeded. Current: " + current + ", Attempting: +" + newCredits +
                    ", Max: " + student.getMaxCredits();
        }

        // Validate each course
        for (Course c : toRegister) {
            // Already registered?
            boolean already = student.getRegistrations().stream()
                    .anyMatch(r -> r.getCourse().getCourseCode().equals(c.getCourseCode())
                            && r.getStatus() == Registration.Status.CONFIRMED);
            if (already) return "Error: Already registered for " + c.getCourseCode();

            // Capacity
            if (!c.checkCapacity()) return "Error: Course is full - " + c.getCourseCode();

            // Prerequisites
            List<String> missing = new ArrayList<>();
            for (String pre : c.getPrerequisites()) {
                boolean hasPre = student.getRegistrations().stream()
                        .anyMatch(r -> r.getCourse().getCourseCode().equals(pre)
                                && r.getStatus() == Registration.Status.CONFIRMED);
                // Also allow if the prereq is being registered in the same batch? For simplicity, no.
                if (!hasPre) missing.add(pre);
            }
            if (!missing.isEmpty()) {
                return "Error: Missing prerequisites for " + c.getCourseCode() + ": " + String.join(", ", missing);
            }

            // Clash check
            String clash = checkTimetableClash(student, c);
            if (clash != null) return clash;
        }

        // All good - create registrations
        StringBuilder result = new StringBuilder("Successfully registered for:\n");
        for (Course c : toRegister) {
            String regId = "REG" + regCounter.getAndIncrement();
            Registration reg = new Registration(regId, student, c, semester);
            reg.confirm();
            registrations.put(regId, reg);
            student.addRegistration(reg);
            c.decreaseSeats();
            result.append("  - ").append(c.getCourseCode()).append(" (").append(c.getTitle()).append(")\n");
        }
        result.append("New total credits: ").append(student.getCurrentCredits());
        return result.toString();
    }

    private String checkTimetableClash(Student student, Course newCourse) {
        Schedule newSch = newCourse.getSchedule();
        if (newSch == null) return null; // no schedule yet, allow

        for (Registration r : student.getRegistrations()) {
            if (r.getStatus() != Registration.Status.CONFIRMED) continue;
            Schedule existing = r.getCourse().getSchedule();
            if (existing == null) continue;
            if (existing.getDay().equals(newSch.getDay()) &&
                    timesOverlap(existing.getStartTime(), existing.getEndTime(),
                            newSch.getStartTime(), newSch.getEndTime())) {
                return "Error: Timetable clash with " + r.getCourse().getCourseCode() +
                        " (" + existing.getTimeSlot() + ") and " + newCourse.getCourseCode() +
                        " (" + newSch.getTimeSlot() + ")";
            }
        }
        return null;
    }

    private boolean timesOverlap(String s1, String e1, String s2, String e2) {
        // Simple HH:MM comparison
        int start1 = toMinutes(s1);
        int end1 = toMinutes(e1);
        int start2 = toMinutes(s2);
        int end2 = toMinutes(e2);
        return start1 < end2 && start2 < end1;
    }

    private int toMinutes(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    public String dropCourse(Student student, String courseCode) {
        Registration found = null;
        for (Registration r : student.getRegistrations()) {
            if (r.getCourse().getCourseCode().equals(courseCode)
                    && r.getStatus() == Registration.Status.CONFIRMED) {
                found = r;
                break;
            }
        }
        if (found == null) return "Error: You are not registered for " + courseCode;

        found.cancel();
        found.getCourse().increaseSeats();
        return "Successfully dropped " + courseCode + ". Seat restored.";
    }

    // ========== CoD operations ==========
    public void addCourse(Course course) {
        courses.put(course.getCourseCode(), course);
    }

    public boolean editCourse(String code, String newTitle, Integer credits, Integer capacity) {
        Course c = courses.get(code);
        if (c == null) return false;
        if (newTitle != null && !newTitle.isBlank()) c.setTitle(newTitle);
        if (credits != null) c.setCreditHours(credits);
        if (capacity != null) {
            int diff = capacity - c.getCapacity();
            c.setCapacity(capacity);
            c.setRemainingSeats(c.getRemainingSeats() + diff);
            if (c.getRemainingSeats() < 0) c.setRemainingSeats(0);
        }
        return true;
    }

    public String assignLecturer(String courseCode, String lecturerId) {
        Course c = courses.get(courseCode);
        Lecturer l = lecturers.get(lecturerId);
        if (c == null) return "Error: Course not found.";
        if (l == null) return "Error: Lecturer not found.";

        // Soft warning for load (simple count)
        if (l.getAssignedCourses().size() >= 4) {
            // still allow but warn
        }
        if (c.getLecturer() != null) {
            c.getLecturer().removeCourse(c);
        }
        c.setLecturer(l);
        l.addCourse(c);
        return "Assigned " + l.getName() + " to " + courseCode;
    }

    public List<Registration> getAllRegistrations() {
        return new ArrayList<>(registrations.values());
    }

    public List<Registration> getPendingRegistrations() {
        return registrations.values().stream()
                .filter(r -> r.getStatus() == Registration.Status.PENDING)
                .collect(Collectors.toList());
    }

    public String manageEnrolment(String regId, boolean approve) {
        Registration r = registrations.get(regId);
        if (r == null) return "Error: Registration not found.";
        if (approve) {
            if (r.getStatus() == Registration.Status.PENDING) {
                r.confirm();
                r.getCourse().decreaseSeats();
                return "Approved registration " + regId;
            }
            return "Registration already processed.";
        } else {
            r.reject();
            return "Rejected registration " + regId;
        }
    }

    public void setCreditLimits(Student student, int min, int max) {
        student.setMinCredits(min);
        student.setMaxCredits(max);
    }

    // ========== Lecturer operations ==========
    public List<Student> getStudentsForCourse(String courseCode) {
        return registrations.values().stream()
                .filter(r -> r.getCourse().getCourseCode().equals(courseCode)
                        && r.getStatus() == Registration.Status.CONFIRMED)
                .map(Registration::getStudent)
                .collect(Collectors.toList());
    }

    // ========== Schedule ==========
    public List<Schedule> getAllSchedules() {
        return new ArrayList<>(schedules.values());
    }

    public List<String> getRooms() { return rooms; }
    public List<String> getDays() { return days; }
    public List<String[]> getTimeSlots() { return timeSlots; }

    public void saveSchedule(Schedule s) {
        schedules.put(s.getScheduleId(), s);
        if (s.getCourse() != null) {
            s.getCourse().setSchedule(s);
        }
    }

    public String nextScheduleId() {
        return "SCH" + schedCounter.getAndIncrement();
    }

    public Collection<Student> getAllStudents() { return students.values(); }
    public Collection<Lecturer> getAllLecturers() { return lecturers.values(); }
    public Collection<Course> getAllCoursesCollection() { return courses.values(); }
}
