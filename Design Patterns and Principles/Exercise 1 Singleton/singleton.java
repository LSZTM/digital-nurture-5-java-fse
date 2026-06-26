class singleton {
    private static singleton instance;

    private singleton() {
        System.out.println("singleton object created");
    }

    public static synchronized singleton getInstance() {
        if (instance == null) {
            instance = new singleton();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("same singleton instance is used");
    }
}

class eager_singleton {
    private static final eager_singleton instance = new eager_singleton();

    private eager_singleton() {
    }

    public static eager_singleton getInstance() {
        return instance;
    }
}

class multi_thread_singleton {
    private static volatile multi_thread_singleton instance;

    private multi_thread_singleton() {
    }

    public static multi_thread_singleton getInstance() {
        if (instance == null) {
            synchronized (multi_thread_singleton.class) {
                if (instance == null) {
                    instance = new multi_thread_singleton();
                }
            }
        }
        return instance;
    }
}

class SingletonPatternDemo {
    public static void main(String[] args) {
        singleton first = singleton.getInstance();
        singleton second = singleton.getInstance();
        first.showMessage();
        System.out.println("first == second : " + (first == second));
        System.out.println("eager same : " + (eager_singleton.getInstance() == eager_singleton.getInstance()));
        System.out.println("thread safe same : " + (multi_thread_singleton.getInstance() == multi_thread_singleton.getInstance()));
    }
}
