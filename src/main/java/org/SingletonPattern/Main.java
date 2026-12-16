package org.SingletonPattern;

public class Main {
    public static void main() {
        System.out.println("Singleton Pattern Started...");
        DatabaseConnection.getInstance().writeToDB();
    }
}
