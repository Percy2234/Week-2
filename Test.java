import java.util.ArrayList;

enum Grade {
    HD, D, C, P, F
}

class Assessment {

    private String name;
    private int mark;
    private int totalPossibleMarks;
    private int fudgeMark;

    Assessment(String name, int mark, int totalPossibleMarks) {

        this.name = name;
        this.mark = mark;
        this.totalPossibleMarks = totalPossibleMarks;
        this.fudgeMark = 0;
    }

    Assessment(String name, int mark, int totalPossibleMarks, int fudgeMark) {

        this.name = name;
        this.mark = mark;
        this.totalPossibleMarks = totalPossibleMarks;
        this.fudgeMark = fudgeMark;
    }

    public String getName() {
        return name;
    }

    public int getMark() {
        return mark;
    }

    public int getTotalPossibleMarks() {
        return totalPossibleMarks;
    }

    public int getFudgeMark() {
        return fudgeMark;
    }

    Grade computeGrade() {

        double percentage = (((double) this.mark + this.fudgeMark) / this.totalPossibleMarks) * 100;

        if (percentage >= 85) {
            return Grade.HD;
        } else if (percentage >= 75) {
            return Grade.D;
        } else if (percentage >= 65) {
            return Grade.C;
        } else if (percentage >= 50) {
            return Grade.P;
        } else {
            return Grade.F;
        }
    }

    public void penalise(int penalty) {
        this.fudgeMark = -penalty;
    }

    public void penalise(Grade newGrade) {

        int target;

        if (newGrade == Grade.HD) {
            target = 100;
        } else if (newGrade == Grade.D) {
            target = 84;
        } else if (newGrade == Grade.C) {
            target = 74;
        } else if (newGrade == Grade.P) {
            target = 64;
        } else {
            target = 49;
        }

        this.fudgeMark = target - mark;
    }

    public String toString() {

        int finalMark = mark + fudgeMark;

        return name + ": " + finalMark + "/" + totalPossibleMarks + " Grade : " + computeGrade();
    }
}

class Student {

    private ArrayList<Assessment> assessments;

    public Student() {
        assessments = new ArrayList<>();
    }

    void addAssessment(String name, int mark, int totalPossibleMarks) {
        for (Assessment a : assessments) {
            if (a.getName().equals(name)) {
                System.out.println("Error: Same assementexists");
            } else {
                continue;
            }
        }

        assessments.add(
                new Assessment(name, mark, totalPossibleMarks));
    }

    void addAssessment(String name, Grade grade) {
        for (Assessment a : assessments) {
            if (a.getName().equals(name)) {
                System.out.println("Error: Same assementexists");
                return;
            } else {
                continue;
            }
        }

        int mark;

        if (grade == Grade.HD) {
            mark = 100;
        } else if (grade == Grade.D) {
            mark = 84;
        } else if (grade == Grade.C) {
            mark = 74;
        } else if (grade == Grade.P) {
            mark = 64;
        } else {
            mark = 49;
        }

        assessments.add(new Assessment(name, mark, 100));
    }

    public String toString() {

        String output = "";

        for (Assessment a : assessments) {
            output += a;
        }

        return output;
    }
}

public class Test {

    public static void main(String[] args) {

        Assessment a1 = new Assessment("Assignment 1", 77, 100);

        System.out.println(a1);

        a1.penalise(Grade.C);

        System.out.println(a1);

        a1.penalise(Grade.P);

        System.out.println(a1);

        System.out.println();

        Student s = new Student();

        s.addAssessment("Quiz", 88, 100);
        s.addAssessment("Quiz", 90, 100);

        System.out.println();

        System.out.println(s);
    }
}