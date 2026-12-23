package Sysnchronization;

class WaiterRestaurant {

    boolean foodReady = false;
    int waitingWaiters = 0;
    int nextWaiter = 1;

    synchronized void waitForFood(int id) {

        System.out.println("Waiter-" + id + ": Waiting for food.");

        waitingWaiters++;
        notifyAll();

        while (!foodReady || id != nextWaiter) {

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
        }

        System.out.println("Waiter-" + id + ": Woke up. Collecting food.");

        System.out.println("Waiter-" + id
                + ": Serving food to Customer-" + id + ".");

        nextWaiter++;

        notifyAll();
    }

    synchronized void prepareFood() {

        while (waitingWaiters < 3) {

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
        }

        System.out.println("\nChef: Preparing food...");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
            return;
        }

        foodReady = true;

        System.out.println("Chef: Food is ready.");
        System.out.println("Chef: Notifying all waiters.\n");

        notifyAll();
    }
}

class MultipleWaiter extends Thread {

    WaiterRestaurant r;
    int id;

    MultipleWaiter(WaiterRestaurant r, int id) {
        this.r = r;
        this.id = id;
    }

    public void run() {
        r.waitForFood(id);
    }
}

class MultipleChef extends Thread {

    WaiterRestaurant r;

    MultipleChef(WaiterRestaurant r) {
        this.r = r;
    }

    public void run() {
        r.prepareFood();
    }
}

public class RestaurantMultipleWaiters {

    public static void main(String[] args) {

        WaiterRestaurant r = new WaiterRestaurant();

        MultipleWaiter w1 = new MultipleWaiter(r, 1);
        MultipleWaiter w2 = new MultipleWaiter(r, 2);
        MultipleWaiter w3 = new MultipleWaiter(r, 3);

        MultipleChef c = new MultipleChef(r);

        w1.start();
        w2.start();
        w3.start();

        c.start();

        try {
            w1.join();
            w2.join();
            w3.join();
            c.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}