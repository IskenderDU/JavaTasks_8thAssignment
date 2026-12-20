import java.util.ArrayList;
import java.util.Collections;

class Date implements Comparable<Date> {
    int day;
    int month;
    int year;

    Date() {
        day = 1;
        month = 1;
        year = 2000;
    }

    Date(int d, int m, int y) {
        day = d;
        month = m;
        year = y;
        if (!isValidDate()) {
            System.out.println("Ошибка: плохая дата " + d + "." + m + "." + y);
        }
    }

    boolean isValidDate() {
        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return false;
        }

        int maxDay = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDay = 30;
        } else if (month == 2) {
            boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            if (leap) {
                maxDay = 29;
            } else {
                maxDay = 28;
            }
        }

        return day <= maxDay;
    }

    void updateDate(int d, int m, int y) {
        int oldDay = day;
        int oldMonth = month;
        int oldYear = year;

        day = d;
        month = m;
        year = y;

        if (!isValidDate()) {
            System.out.println("Не удалось обновить дату");
            day = oldDay;
            month = oldMonth;
            year = oldYear;
        }
    }

    int countDays() {
        int total = 0;
        for (int y = 1; y < year; y++) {
            boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
            if (leap) {
                total += 366;
            } else {
                total += 365;
            }
        }

        for (int m = 1; m < month; m++) {
            if (m == 4 || m == 6 || m == 9 || m == 11) {
                total += 30;
            } else if (m == 2) {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                if (leap) {
                    total += 29;
                } else {
                    total += 28;
                }
            } else {
                total += 31;
            }
        }

        total += day;
        return total;
    }

    String getDayOfWeek() {
        String[] names = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        int index = (countDays() - 1) % 7;
        return names[index];
    }

    int calculateDifference(Date otherDate) {
        int diff = countDays() - otherDate.countDays();
        if (diff < 0) {
            diff = -diff;
        }
        return diff;
    }

    String monthName() {
        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };
        return months[month - 1];
    }

    void printDate() {
        System.out.println(monthName() + " " + day + ", " + year);
    }

    public int compareTo(Date other) {
        if (year != other.year) {
            return year - other.year;
        }
        if (month != other.month) {
            return month - other.month;
        }
        return day - other.day;
    }
}

public class Task11 {
    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date bad = new Date(29, 2, 2023);

        d1.printDate();
        System.out.println(d1.getDayOfWeek());

        d2.printDate();
        System.out.println(d2.getDayOfWeek());

        System.out.println("Разница: " + d1.calculateDifference(d2));

        d1.updateDate(10, 5, 2024);
        d1.updateDate(31, 4, 2024);
        d1.printDate();

        ArrayList<Date> list = new ArrayList<>();
        list.add(new Date(10, 12, 2023));
        list.add(new Date(1, 1, 2022));
        list.add(new Date(5, 12, 2023));

        Collections.sort(list);

        System.out.println("После сортировки:");
        for (int i = 0; i < list.size(); i++) {
            list.get(i).printDate();
        }
    }
}