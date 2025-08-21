import java.time.LocalDate;

import static com.sun.org.apache.xalan.internal.lib.ExsltDatetime.leapYear;

public class main {

    public static void leapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

        public void suggestAppVersion(int clientOS, int clientDeviceYear) {
            int currentYear = LocalDate.now().getYear();
            String versionMessage = "Установите %s версию приложения для %s по ссылке";
            String osType = clientOS == 0 ? "iOS" : "Android";
            String versionType = clientDeviceYear < currentYear ? "облегченную" : "обычную";

            System.out.println(String.format(versionMessage, versionType, osType));
        }
    }

    public static void calculateDeliveryDistance(int calculateDeliveryDistance) {
        int total = 1;
        if (calculateDeliveryDistance < 20) {
            System.out.println("Потребуется дней: " + total);
        } else if (calculateDeliveryDistance >= 20 && calculateDeliveryDistance < 60) {
            total += 1;
            System.out.println("Потребуется дней: " + total);
        } else if  (calculateDeliveryDistance >= 60 && calculateDeliveryDistance < 100) {
            total += 2;
            System.out.println("Потребуется дней: " + total);
        } else {
            System.out.println("Свыше 100 км доставки нет.");
        }
    }

    public static void main(String[] args) {

        System.out.println("Задание 1");
        leapYear(2021);

        System.out.println("Задание 2");
        new LocalDate(2015, 1);

        System.out.println("Задание 3");
        calculateDeliveryDistance(95);
    }
}
