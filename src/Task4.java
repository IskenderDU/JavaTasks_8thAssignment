import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Temperature {
    String city;
    int value;

    int getTemperature() {
        return value;
    }

    public String toString() {
        return city + " " + value;
    }
}

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Temperature> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            Temperature t = new Temperature();
            t.city = sc.next();
            t.value = sc.nextInt();
            list.add(t);
        }

        int max = list.get(0).getTemperature();
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getTemperature() > max) {
                max = list.get(i).getTemperature();
            }
        }

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getTemperature() == max) {
                System.out.println(list.get(i));
            }
        }
    }
}