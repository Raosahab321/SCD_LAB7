class CalculationThread extends Thread {
    public void run() {
        try {
            System.out.println("Calculation Thread Started");
            for(int i = 1; i <= 5; i++) {
                System.out.println("Calculating: " + i);
                sleep(500); // demonstrates thread sleep
            }
            System.out.println("Calculation Thread Finished");
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class LoggingThread extends Thread {
    public void run() {
        try {
            System.out.println("Logging Thread Started");
            for(int i = 1; i <= 3; i++) {
                System.out.println("Logging data: Entry " + i);
                sleep(700);
            }
            System.out.println("Logging Thread Finished");
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
//i have add these comment for pull and push
//test comment for comit
public class Main {
    public static void main(String[] args) {
        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        t1.start();   // thread 1 starts
        try {
            t1.join();  // main waits until t1 finishes
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        t2.start();   // thread 2 starts after t1
    }
}
