package Sysnchronization;
class FoodPreparation {

    boolean foodReady = false;

    synchronized void waitForFood() {

        System.out.println("Waiter: Received customer order.");

        while (!foodReady) {
            try {
                System.out.println("Waiter: Food is not ready. Waiting...");
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
        }

        System.out.println("Waiter: Received notification.");
        System.out.println("Waiter: Serving food to customer.");
    }

    synchronized void prepareFood() {

        System.out.println("Chef: Started preparing food.");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
            return;
        }

        foodReady = true;

        System.out.println("Chef: Food preparation completed.");
        System.out.println("Chef: Notifying waiter.");

        notify();
    }
}

class WaiterThread extends Thread {

    FoodPreparation f;

    WaiterThread(FoodPreparation f) {
        this.f = f;
    }

    public void run() {
        f.waitForFood();
    }
}

class ChefThread extends Thread {

    FoodPreparation f;

    ChefThread(FoodPreparation f) {
        this.f = f;
    }

    public void run() {
        f.prepareFood();
    }
}

public class FoodPreparationandServing {

    public static void main(String[] args) {

        FoodPreparation f = new FoodPreparation();

        WaiterThread w = new WaiterThread(f);
        ChefThread c = new ChefThread(f);

        w.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        c.start();

        try {
            w.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Customer: Enjoying the food.");
    }
}