package app;

public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.log("Початок програми");

        doSomething();

        Logger logger2 = Logger.getInstance();
        System.out.println("logger1 == logger2? " + (logger1 == logger2));
    }

    public static void doSomething() {
        Logger logger = Logger.getInstance();
        logger.log("Виконання doSomething()");
    }
}
