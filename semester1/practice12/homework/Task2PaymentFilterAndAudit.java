
package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

abstract class Payment {
    private final String id;
    private final String shopName;
    private final double amount;

    public Payment(String id, String shopName, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума має бути більше 0!");
        }

        this.id = id;
        this.shopName = shopName;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getShopName() {
        return shopName;
    }

    public double getAmount() {
        return amount;
    }

    public abstract double calculateFee();

    public double getNetAmount() {
        return amount - calculateFee();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Payment payment = (Payment) obj;
        return Objects.equals(id, payment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class CardPayment extends Payment {

    public CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}

class TransferPayment extends Payment {

    public TransferPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.02 + 20.0;
    }
}

class PaymentProcessor {
    private ArrayList<Payment> payments = new ArrayList<>();
    private HashSet<String> blockedShops;
    private double maxLimit;

    public PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
        this.blockedShops = new HashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public HashSet<String> getBlockedShopsCopy() {
        return new HashSet<>(blockedShops);
    }

    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }

    public int cleanPayments() {
        HashSet<String> seenIds = new HashSet<>();
        Iterator<Payment> iterator = payments.iterator();

        int removedCount = 0;

        while (iterator.hasNext()) {
            Payment payment = iterator.next();

            if (!seenIds.add(payment.getId())) {
                System.out.println("[ДУБЛІКАТ] " + payment.getId()
                        + " | " + payment.getShopName()
                        + " (" + payment.getAmount() + " грн) — видалено!");

                iterator.remove();
                removedCount++;

            } else if (blockedShops.contains(payment.getShopName())) {
                System.out.println("[ЧОРНИЙ СПИСОК] " + payment.getId()
                        + " | " + payment.getShopName()
                        + " (" + payment.getAmount() + " грн) — видалено!");

                iterator.remove();
                removedCount++;

            } else if (payment.getAmount() > maxLimit) {
                System.out.println("[ПОНАД ЛІМІТ] " + payment.getId()
                        + " | " + payment.getShopName()
                        + " (" + payment.getAmount() + " грн) — видалено!");

                iterator.remove();
                removedCount++;
            }
        }

        return removedCount;
    }

    public double getTotalGross() {
        double total = 0;

        for (Payment payment : payments) {
            total += payment.getAmount();
        }

        return total;
    }

    public double getTotalFees() {
        double total = 0;

        for (Payment payment : payments) {
            total += payment.calculateFee();
        }

        return total;
    }

    public HashSet<String> getApprovedShops() {
        HashSet<String> shops = new HashSet<>();

        for (Payment payment : payments) {
            shops.add(payment.getShopName());
        }

        return shops;
    }
}

public class Task2PaymentFilterAndAudit {

    public static void main(String[] args) {

        HashSet<String> blockedShops = new HashSet<>();
        blockedShops.add("ScamShop");
        blockedShops.add("FakeStore");

        PaymentProcessor processor =
                new PaymentProcessor(blockedShops, 20000.0);

        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new CardPayment("P-03", "ScamShop", 5000.0));
        processor.addPayment(new CardPayment("P-04", "LuxWatch", 25000.0));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));

        System.out.println("=== БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР ===");

        System.out.println("Чорний список магазинів: "
                + processor.getBlockedShopsCopy());

        System.out.println("Ліміт одного платежу: 20000.0 грн");
        System.out.println("Вхідних платежів: "
                + processor.getPaymentsCopy().size());

        System.out.println();
        System.out.println("--- Очищення черги через Iterator.remove() ---");

        int removedCount = processor.cleanPayments();

        System.out.println();
        System.out.println("--- Схвалені платежі ---");

        ArrayList<Payment> approvedPayments =
                processor.getPaymentsCopy();

        for (Payment payment : approvedPayments) {
            System.out.println("ID: " + payment.getId());
            System.out.println("Магазин: " + payment.getShopName());
            System.out.println("Сума: " + payment.getAmount() + " грн");
            System.out.println("Комісія: " + payment.calculateFee() + " грн");
            System.out.println("Нетто: " + payment.getNetAmount() + " грн");
            System.out.println();
        }

        double totalGross = processor.getTotalGross();
        double totalFees = processor.getTotalFees();
        double totalNet = totalGross - totalFees;

        System.out.println("--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removedCount);
        System.out.println("Схвалено платежів: " + approvedPayments.size());
        System.out.println("Загальна сума: " + totalGross + " грн");
        System.out.println("Загальна комісія: " + totalFees + " грн");
        System.out.println("Чиста сума: " + totalNet + " грн");

        System.out.println("Унікальні магазини: "
                + processor.getApprovedShops());

        System.out.println("====================================");

    }
}
