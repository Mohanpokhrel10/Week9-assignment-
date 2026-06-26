public class CourseEnrollmentManager {

    public static void enrollStudent(String studentId, String courseId, EligibilityRule rule) {
        System.out.println("Attempting to enroll " + studentId + " in " + courseId + "...");
        try {
            boolean eligible = rule.isEligible(studentId, courseId);
            if (eligible) {
                System.out.println("Enrollment successful for " + studentId + " in " + courseId + "! Happy learning!");
            } else {
                System.out.println("Enrollment failed for " + studentId + ": Not eligible for this course.");
            }
        } catch (EnrollmentDeniedException e) {
            System.out.println("Enrollment failed for " + studentId + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        EligibilityRule rule = (studentId, courseId) -> {
            if (studentId.equals("SKILL999")) {
                throw new EnrollmentDeniedException("Student account suspended due to outstanding fees, Roshan!");
            }
            if (courseId.equals("JAVA101") && !studentId.startsWith("SKILL")) {
                throw new EnrollmentDeniedException("Invalid student ID format. Please use 'SKILL' prefix, Anisha!");
            }
            return studentId.startsWith("SKILL") && courseId.equals("JAVA101");
        };

        System.out.println("=== Skill Nepal - Course Enrollment ===\n");

        System.out.println("Test 1: Ram enrolls with valid credentials");
        enrollStudent("SKILL101", "JAVA101", rule);

        System.out.println("\nTest 2: Shyam tries with a suspended account");
        enrollStudent("SKILL999", "JAVA101", rule);

        System.out.println("\nTest 3: Gita tries without SKILL prefix");
        enrollStudent("STUDENT042", "JAVA101", rule);

        System.out.println("\nTest 4: Hari tries a course he is not eligible for");
        enrollStudent("SKILL202", "PYTHON202", rule);
    }
}
