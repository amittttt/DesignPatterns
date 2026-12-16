package org.SingletonPattern;

public class DatabaseConnection {

    private DatabaseConnection(){
        System.out.println("DataBaseConnection constructor");
    }

    private static class SingletonHelper {
        private static final DatabaseConnection INSTANCE = new DatabaseConnection();
    }

    public static DatabaseConnection getInstance(){
        return SingletonHelper.INSTANCE;
    }

    public void writeToDB(){
        System.out.println("Write to Single Database...");
    }

}

