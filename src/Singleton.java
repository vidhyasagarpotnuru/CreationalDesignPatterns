class Counter {
//    private static Counter counter;
//    private Counter() {}

    // Lazy initialization - not Thread safe
//    public static Counter getInstance() {
//        if (counter == null) {
//            counter = new Counter();
//        }
//        return counter;
//    }
    // Thread safe (synchronized)
//    public static synchronized Counter getInstance() {
//        if (counter == null) {
//            counter = new Counter();
//        }
//        return counter;
//    }

    // Eager initialization (static block)
//    private static Counter counter = new Counter();
//    private Counter() {}
//    public static Counter getInstance() {
//        return counter;
//    }

    // Double-Checked Locking (Most Efficient)
//    private static Counter counter = null;
//    private Counter() {}
//    public static Counter getInstance() {
//        if (counter == null) {
//            synchronized (Counter.class) {
//                if (counter == null) {
//                    counter = new Counter();
//                }
//            }
//        }
//        return counter;
//    }

    // Static inner class (best java way)
    private Counter() {}

    private static class CounterHolder {
        private static final Counter INSTANCE = new Counter();
    }
    public static Counter getInstance() {
        return CounterHolder.INSTANCE;
    }

}

public class Singleton {

    public static void main(String[] args) {
        Counter counter = Counter.getInstance();
        System.out.println(counter);

        Counter counter2 = Counter.getInstance();
        System.out.println(counter2);
    }

}