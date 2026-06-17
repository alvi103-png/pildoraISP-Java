package org.example;

import java.beans.ConstructorProperties;

public class Airplane implements Drivable, Flyable {

@Override
    public void drive() {
    System.out.println("Airplane is taxiing on the runway");
}

@Override
    public void fly() {
    System.out.println("Airplane is flying");
}
}
