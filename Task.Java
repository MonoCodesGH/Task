import java.lang.invoke.MethodHandles;

public class Task {
    /**
     * Yields the current thread for the given number of seconds.
     * This pauses execution without blocking other threads in the program.
     *
     * @param seconds double // The amount of time to wait before resuming execution
     */
    public static void wait(double seconds) {
        try {
            Thread.sleep((long)(seconds * 1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Schedules a function to run asynchronously on a new thread.
     * The function begins execution immediately and runs independently of the caller.
     *
     * @param fn Runnable // The function to execute
     */
    public static void spawn(Runnable fn) {
        new Thread(fn).start();
    }

    /**
     * Schedules a function to run after a delay.
     * The function executes after the specified number of seconds without blocking the current thread.
     *
     * @param seconds double // The delay before execution
     * @param fn Runnable // The function to execute after the delay
     */
    public static void delay(double seconds, Runnable fn) {
        spawn(() -> {
            wait(seconds);
            fn.run();
        });
    }
    
    /**
     * Prints a message with the calling class and current class name.
     *
     * @param message String // The message to print
     */
    public static void outputMessage(String message) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String className = stackTrace.length > 3 ? stackTrace[3].getClassName() : "Unknown";
        Class currentClass = MethodHandles.lookup().lookupClass();
        
        System.out.println(String.format("[%s :: %s]: %s", className, currentClass.getName(), message));
    }
}
