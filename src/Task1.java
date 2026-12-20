import java.util.Scanner;

    class Student {
        String name;
        String surname;
        int grade;
    }

    public class Task1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            Student[] students = new Student[n];

            for (int i = 0; i < n; i++) {
                students[i] = new Student();
                students[i].name = sc.next();
                students[i].surname = sc.next();
                students[i].grade = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                if (students[i].grade > 75) {
                    System.out.println(students[i].name + " " + students[i].surname + " " + students[i].grade);
                }
            }
        }
    }
