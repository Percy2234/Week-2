import java.util.ArrayList;

class Student {
    ArrayList<Assessment> programming1;
    ArrayList<Assessment> programming2;

    Student() {
        programming1 = new ArrayList<>();
        programming2 = new ArrayList<>();
    }
}

class Menu {

    Student student = new Student();

    void runMainMenu() {

        System.out.println("--- Main Menu ---");

        while (true) {

            System.out.println("Select a course:");
            System.out.println(" 1. Programming 1");
            System.out.println(" 2. Programming 2");
            System.out.println(" 3. Exit");

            int choice = In.nextInt();

            if (choice == 1) {
                runCourseMenu(student.programming1, "Programming 1");
            } else if (choice == 2) {
                runCourseMenu(student.programming2, "Programming 2");
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Pick 1, 2 or 3");
            }
        }

        System.out.println("Exiting...");
    }

    void runCourseMenu(ArrayList<Assessment> course, String courseName) {

        System.out.println("--- " + courseName + " ---");

        while (true) {

            System.out.println("Select an option:");
            System.out.println(" 1. Add assessment");
            System.out.println(" 2. View assessments");
            System.out.println(" 3. Modify assessment grade");
            System.out.println(" 4. Back");

            int choice = In.nextInt();

            if (choice == 1) {
                addAssessment(course);
            } else if (choice == 2) {
                viewAssessments(course);
            } else if (choice == 3) {
                modifyGrade(course);
            } else if (choice == 4) {
                break;
            } else {
                System.out.println("Pick 1, 2, 3 or 4");
            }
        }

        System.out.println("Back to main menu...");
    }

    void addAssessment(ArrayList<Assessment> course) {

        In.nextLine();

        System.out.print("Assessment name: ");
        String name = In.nextLine();

        System.out.print("Mark: ");
        int mark = In.nextInt();

        System.out.print("Total possible marks: ");
        int total = In.nextInt();

        course.add(new Assessment(name, mark, total));
    }

    void viewAssessments(ArrayList<Assessment> course) {

        System.out.println("--- Assessments ---");

        if (course.size() == 0) {
            System.out.println("No assessments found.");
        }

        for (Assessment a : course) {
            System.out.println(a);
        }
    }

    void modifyGrade(ArrayList<Assessment> course) {

        In.nextLine();

        System.out.print("Assessment name: ");
        String name = In.nextLine();

        System.out.println("Choose new grade:");
        System.out.println("1. HD");
        System.out.println("2. D");
        System.out.println("3. C");
        System.out.println("4. P");
        System.out.println("5. F");

        int choice = In.nextInt();

        Grade grade;

        if (choice == 1) {
            grade = Grade.HD;
        } else if (choice == 2) {
            grade = Grade.D;
        } else if (choice == 3) {
            grade = Grade.C;
        } else if (choice == 4) {
            grade = Grade.P;
        } else {
            grade = Grade.F;
        }

        for (Assessment a : course) {

            if (a.getName().equals(name)) {
                a.penalise(grade);
                System.out.println("Grade updated.");
                return;
            }
        }

        System.out.println("Assessment not found.");
    }

    class test {
        public static void main(String[] args) {

            Menu menu = new Menu();

            menu.runMainMenu();
        }
    }
}
