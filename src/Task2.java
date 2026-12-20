import java.util.Scanner;

class Point {
    double x;
    double y;

    double distance(Point p) {
        double dx = this.x - p.x;
        double dy = this.y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point p1 = new Point();
        p1.x = sc.nextDouble();
        p1.y = sc.nextDouble();

        Point p2 = new Point();
        p2.x = sc.nextDouble();
        p2.y = sc.nextDouble();

        double d = p1.distance(p2);
        System.out.printf("%.2f%n", d);
    }
}