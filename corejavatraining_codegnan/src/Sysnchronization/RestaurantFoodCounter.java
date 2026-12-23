package Sysnchronization;

class FoodCounterData {

    int foodQuantity = 0;
    int waitingCustomers = 0;
    int nextCustomer = 1;

    synchronized void collectFood(int id) {

        System.out.println("Customer-" + id
                + ": Checking food availability.");

        while (foodQuantity == 0) {

            try {
                System.out.println("Customer-" + id
                        + ": Food is unavailable. Waiting...\n");

                waitingCustomers++;
                notifyAll();

                wait();

            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
        }

        while (id != nextCustomer || foodQuantity == 0) {

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
        }

        System.out.println("Customer-" + id + ": Food is available.");

        foodQuantity--;

        System.out.println("Customer-" + id
                + ": Collected one food item.");

        System.out.println("Remaining food: " + foodQuantity + "\n");

        nextCustomer++;

        notifyAll();
    }

    synchronized void addFood(int quantity) {

        while (waitingCustomers < 3) {

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
        }

        System.out.println("Chef: Preparing food.");

        foodQuantity += quantity;

        System.out.println("Chef: Added " + quantity
                + " food items to counter.");

        System.out.println("Chef: Notifying all customers.\n");

        notifyAll();
    }
}

class CounterChef extends Thread {

    FoodCounterData counter;

    CounterChef(FoodCounterData counter) {
        this.counter = counter;
    }

    public void run() {
        counter.addFood(3);
    }
}

class CounterCustomer extends Thread {

    FoodCounterData counter;
    int id;

    CounterCustomer(FoodCounterData counter, int id) {
        this.counter = counter;
        this.id = id;
    }

    public void run() {
        counter.collectFood(id);
    }
}

public class RestaurantFoodCounter {

    public static void main(String[] args) {

        FoodCounterData counter = new FoodCounterData();

        CounterCustomer c1 = new CounterCustomer(counter, 1);
        CounterCustomer c2 = new CounterCustomer(counter, 2);
        CounterCustomer c3 = new CounterCustomer(counter, 3);

        CounterChef chef = new CounterChef(counter);

        c1.start();

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        c2.start();

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        c3.start();

        chef.start();

        try {
            c1.join();
            c2.join();
            c3.join();
            chef.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}