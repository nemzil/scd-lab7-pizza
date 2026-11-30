package lab7;

class Oven extends Thread {
    boolean on = true;
    int baked = 0;

    public void run() {
        while (on) {
            baked++;
            try { Thread.sleep(100); } catch (Exception e) {} 
        }
    }
}

class Logger extends Thread {
    Oven o;

    Logger(Oven o) {
        this.o = o;
    }

    public void run() {
        try { o.join(); } catch (Exception e) {} 
        System.out.println("Logger: pizzas baked = " + o.baked);
    }
}

class Main {
    public static void main(String args[]) {
        Oven o = new Oven();
        Logger l = new Logger(o);

        System.out.println("Oven state: " + o.getState()); 
        o.start();                                         
        l.start();

        try { Thread.sleep(500); } catch (Exception e) {}
        System.out.println("Oven state: " + o.getState()); 

        o.on = false;                                      
        try { l.join(); } catch (Exception e) {}
        System.out.println("Oven state: " + o.getState()); 
    }
}