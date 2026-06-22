package designpatterns.creational.singleton.Exercise.DatabaseConnectionPool;

import java.util.LinkedList;
import java.util.Queue;

class ConnectionPool {
    private final int MAX_POOL_SIZE = 3;
    private Queue<String> pool = new LinkedList<>();

    // 1. Bill Pugh Singleton inner class
    private static class ConnectionHolder {
        private static final ConnectionPool INSTANCE = new ConnectionPool();
    }

    // MISSING FIX: Provide access to the instance
    public static ConnectionPool getInstance() {
        return ConnectionHolder.INSTANCE;
    }

    // 2. Pre-fill the pool in the constructor
    private ConnectionPool() {
        for (int i = 1; i <= MAX_POOL_SIZE; i++) {
            pool.offer("DB-Conn-" + i);
        }
    }

    public synchronized String borrowConnection() {
        if (!pool.isEmpty()) {
            String conn = pool.poll();
            System.out.println("Borrowed: " + conn);
            return conn;
        } else {
            System.out.println("Warning: Pool is empty! No connections available.");
            // 3. Return null to indicate failure
            return null;
        }
    }

    public synchronized void returnConnection(String connection) {
        // 4. Added null check before returning to the pool
        if (connection != null && pool.size() < MAX_POOL_SIZE) {
            pool.offer(connection);
            System.out.println("Returned: " + connection);
        } else {
            System.out.println("Cannot return connection. Pool is full or connection is invalid.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // 1. Get the ConnectionPool instance.
        ConnectionPool pool = ConnectionPool.getInstance();

        // 2. Borrow 3 connections and store them in variables.
        System.out.println("--- Borrowing Connections ---");
        String conn1 = pool.borrowConnection();
        String conn2 = pool.borrowConnection();
        String conn3 = pool.borrowConnection();

        // 3. Try to borrow a 4th one (it should fail/return null).
        System.out.println("\n--- Attempting to over-borrow ---");
        String conn4 = pool.borrowConnection();

        // 4. Return one of the connections you borrowed.
        System.out.println("\n--- Returning a connection ---");
        pool.returnConnection(conn2);

        // 5. Try borrowing again (it should succeed this time).
        System.out.println("\n--- Borrowing again ---");
        String conn5 = pool.borrowConnection();
    }
}