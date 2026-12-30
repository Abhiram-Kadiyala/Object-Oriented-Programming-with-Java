package Lab_Program_01;

public class Lab_Program01 {
    public static void main(String[] args) {
        Vehicle v1=new Vehicle();
        Vehicle v2=new Vehicle("BMW", "Black", 5000000);
        Vehicle v3=new Vehicle("Toyota", "White");

        v1.display();
        v2.display();
        v3.display();
    }
}

class Vehicle {
    String brand;
    String color;
    int price;

    Vehicle() {
        brand = "Unknown";
        color = "Unknown";
        price = 0;
    }

    Vehicle(String b, String c, int p) {
        brand=b;
        color=c;
        price=p;
    }

    Vehicle(String b, String c) {
        brand=b;
        color=c;
        price=100000;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println();
    }
}
