import java.util.*;
public class Product {
    private String name;
    private double price;
    private int quantity;
    private double discount;
    private static double taxRate=0.1;
    private static double totalRevenue=0;
    public Product(String name, double price, int quantity, double discount) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
    }
    public static void updateTaxRate(double newRate) {
        taxRate = newRate;
    }

    public double calculateFinalPrice() {
        return (price - discount) * (1 + taxRate);
    }

    public void updateDiscount(double newDiscount) {
        this.discount = newDiscount;
    }

    public void sell(int amount) {
        if (amount <= quantity) {
            double finalPrice = calculateFinalPrice();
            double revenue = amount * finalPrice;
            quantity -= amount;
            totalRevenue += revenue;
            System.out.println("Ban thanh cong " + amount + " san pham " + name);
            System.out.println("Doanh thu: " + revenue);

        } else {
            System.err.println("Khong du hang trong kho");
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("name1:");
        String name1 = sc.nextLine();
        System.out.println("price1:");
        double price1 = sc.nextDouble();
        System.out.println("quantity1:");
        int quantity1 = sc.nextInt();
        System.out.println("discount1:");
        double discount1 = sc.nextDouble();

        sc.nextLine();
        System.out.println("name2:");
        String name2 = sc.nextLine();
        System.out.println("price2:");
        double price2 = sc.nextDouble();
        System.out.println("quantity2:");
        int quantity2 = sc.nextInt();
        System.out.println("discount2:");
        double discount2 = sc.nextDouble();

        Product p1 = new Product(name1, price1, quantity1, discount1);
        Product p2 = new Product(name2, price2, quantity2, discount2);
        System.out.println("so luong can mua 1:");
        int buy1 = sc.nextInt();
        System.out.println("so luong can mua 2:");
        int buy2 = sc.nextInt();

        p1.sell(buy1);
        p2.sell(buy2);

        System.out.println("Gia p1: " + p1.calculateFinalPrice());
        System.out.println("Gia p2: " + p2.calculateFinalPrice());

        Product.updateTaxRate(0.08);

        System.out.println("Sau khi giam thue:");
        System.out.println("Gia p1: " + p1.calculateFinalPrice());
        System.out.println("Gia p2: " + p2.calculateFinalPrice());
        p1.updateDiscount(10.0);

        System.out.println("Sau khi giam gia p1:");
        System.out.println("Gia p1: " + p1.calculateFinalPrice());
        System.out.println("Gia p2: " + p2.calculateFinalPrice());

        System.out.println("Tong doanh thu: " + totalRevenue);
        sc.close();
    }
}
