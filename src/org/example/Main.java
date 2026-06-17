package org.example;

public class Main {

    public  static void main(String[] args) {
        Drivable car = new Car();
        Drivable biclycle = new Bicycle();

        Airplane airplane = new Airplane();

        car.drive();
        biclycle.drive();

        airplane.drive();
        airplane.fly();
    }
}
