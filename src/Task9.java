import java.util.Scanner;

class Employee {
    String name;
    int salary;
}

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] employees = new Employee[n];

        int sum = 0;
        for (int i = 0; i < n; i++) {
            employees[i] = new Employee();
            employees[i].name = sc.next();
            employees[i].salary = sc.nextInt();
            sum += employees[i].salary;
        }

        double avg = (double) sum / n;
        for (int i = 0; i < n; i++) {
            if (employees[i].salary > avg) {
                System.out.println(employees[i].name);
            }
        }
    }
}