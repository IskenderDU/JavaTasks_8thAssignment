import java.util.Scanner;

class Student_Task7 {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student_Task7[] students = new Student_Task7[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Student_Task7();
            students[i].name = sc.next();
            students[i].mathScore = sc.nextInt();
            students[i].physicsScore = sc.nextInt();
            students[i].chemistryScore = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (students[i].hasPassed()) {
                System.out.println(students[i].name + " " + students[i].average());
            }
        }
    }
}