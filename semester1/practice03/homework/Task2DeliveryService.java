
package semester1.practice03.homework;

import java.util.Scanner;

public class Task2DeliveryService {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ТАРИФІКАТОР СЛУЖБИ ДОСТАВКИ ===");

        System.out.println("Введіть вагу відправлення (кг):");
        double weight = scanner.nextDouble();

        System.out.println("Введіть відстань транспортування (км):");
        int distance = scanner.nextInt();

        System.out.println("Оберіть пункт призначення:");
        System.out.println("1 - Відділення");
        System.out.println("2 - Поштомат");
        System.out.println("3 - Кур'єрська доставка");
        int deliveryType = scanner.nextInt();

        scanner.nextLine();

        System.out.println("Чи є у вас карта Premium? (так/ні):");
        String premiumAnswer = scanner.nextLine();

        if (weight <= 0 || weight > 50) {
            System.out.println("Помилка: вага має бути більше 0 та не перевищувати 50 кг!");
            scanner.close();
            return;
        }

        if (distance <= 0) {
            System.out.println("Помилка: відстань має бути більше 0 км!");
            scanner.close();
            return;
        }

        double baseTariff = switch (deliveryType) {
            case 1 -> 50.0;
            case 2 -> {
                if (weight > 15) {
                    System.out.println("Поштомат не підтримує вантажі понад 15 кг!");
                    yield -1;
                } else {
                    yield 60.0;
                }
            }
            case 3 -> 100.0;
            default -> -1;
        };

        if (baseTariff == -1) {
            if (deliveryType != 2 || weight <= 15) {
                System.out.println("Помилка: невідомий тип доставки!");
            }
            scanner.close();
            return;
        }

        double distanceFee;

        if (distance <= 50) {
            distanceFee = 0;
        } else if (distance <= 200) {
            distanceFee = 35;
        } else {
            distanceFee = 80;
        }

        double totalBeforeDiscount = baseTariff + distanceFee;

        boolean isPremium = premiumAnswer.equalsIgnoreCase("так");

        double finalCost = isPremium ? totalBeforeDiscount * 0.8 : totalBeforeDiscount;

        String deliveryName = switch (deliveryType) {
            case 1 -> "Відділення";
            case 2 -> "Поштомат";
            case 3 -> "Кур'єрська доставка";
            default -> "Невідомо";
        };

        System.out.println();
        System.out.println("------------- НАКЛАДНА ДОСТАВКИ -------------");
        System.out.println("Тип доставки: " + deliveryName);
        System.out.println("Базовий тариф: " + baseTariff + " грн");
        System.out.println("Доплата за відстань: " + distanceFee + " грн");
        System.out.println("Сума до знижки: " + totalBeforeDiscount + " грн");

        if (isPremium) {
            System.out.println("Статус клієнта: Premium (-20%)");
        } else {
            System.out.println("Статус клієнта: Звичайний клієнт");
        }

        System.out.println("---------------------------------------------");
        System.out.println("РАЗОМ ДО СПЛАТИ: " + finalCost + " грн");
        System.out.println("=============================================");

        scanner.close();
    }
}
