import java.util.*;
// ---------- Interfaces ----------
interface Payment {
    void pay(double amount);
}

interface Delivery {
    void deliver(String address);
}

interface Notification {
    void notifyCustomer(String message);
}

// ---------- Payment gateways ----------
class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI.");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Credit/Debit Card.");
    }
}

class CashOnDelivery implements Payment {
    public void pay(double amount) {
        System.out.println("Rs." + amount + " will be collected as Cash on Delivery.");
    }
}

// ---------- Delivery partners ----------
class BikeDelivery implements Delivery {
    public void deliver(String address) {
        System.out.println("Bike partner is delivering the order to " + address);
    }
}

class ScooterDelivery implements Delivery {
    public void deliver(String address) {
        System.out.println("Scooter partner is delivering the order to " + address);
    }
}

// ---------- Notification services ----------
class SmsNotification implements Notification {
    public void notifyCustomer(String message) {
        System.out.println("[SMS] " + message);
    }
}

class EmailNotification implements Notification {
    public void notifyCustomer(String message) {
        System.out.println("[EMAIL] " + message);
    }
}

// ---------- Order class ----------
class Order {
    int orderId;
    String customerName;
    String item;
    double amount;
    String address;

    Order(int orderId, String customerName, String item, double amount, String address) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.item = item;
        this.amount = amount;
        this.address = address;
    }
}

// ---------- Order service ----------
class OrderService {
    Payment payment;
    Delivery delivery;
    Notification notification;

    OrderService(Payment payment, Delivery delivery, Notification notification) {
        this.payment = payment;
        this.delivery = delivery;
        this.notification = notification;
    }

    void placeOrder(Order o) {
        System.out.println("Order ID: " + o.orderId + " | Customer: " + o.customerName
                + " | Item: " + o.item);
        notification.notifyCustomer("Order placed successfully.");

        payment.pay(o.amount);
        notification.notifyCustomer("Payment received.");

        notification.notifyCustomer("Your order is out for delivery.");
        delivery.deliver(o.address);

        notification.notifyCustomer("Order delivered. Enjoy your meal!");
        System.out.println("----------------------------------------");
    }
}

// ---------- Main class ----------
public class FoodDeliveryApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name : ");
        String customerName = sc.nextLine();
        System.out.print("Enter the item you want to order : ");
        String item = sc.nextLine();
        System.out.print("Enter your address : ");
        String address = sc.nextLine();
        Order order1 = new Order(101, customerName, item, 250.0, address);
       // Order order2 = new Order(102, "Anita", "Masala Dosa", 120.0, "Kadri, Mangaluru");

        // Order 1: UPI + Bike partner + SMS
        OrderService s1 = new OrderService(new UpiPayment(), new BikeDelivery(), new SmsNotification());
        s1.placeOrder(order1);

        // Order 2: Cash on Delivery + Scooter partner + Email
        //OrderService s2 = new OrderService(new CashOnDelivery(), new ScooterDelivery(), new EmailNotification());
        //s2.placeOrder(order2);
    }
}