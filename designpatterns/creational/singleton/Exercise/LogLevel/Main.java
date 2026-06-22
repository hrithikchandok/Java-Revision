package designpatterns.creational.singleton.Exercise.LogLevel;
// Enum to define severity levels (0=INFO, 1=WARNING, 2=ERROR)
enum LogLevel {
    INFO, WARNING, ERROR
}

class Logger {

    // TODO: 1. Add an instance variable for the current log level (default to INFO)
    private LogLevel level=LogLevel.INFO;
    private Logger(){}
    private static class LoggerHolder {
        private static final Logger INSTANCE = new Logger();
    }
    public static Logger getInstance() {
        return LoggerHolder.INSTANCE;
    }
    // TODO: 2. Implement the Singleton pattern (Bill Pugh recommended)
    // Don't forget to prevent outside instantiation!

    public synchronized void setLogLevel(LogLevel level) {
        // TODO: 3. Update the current log level.
        // Make sure this is thread-safe!
        this.level = level;
    }

    public synchronized void log(LogLevel level, String message) {
        // TODO: 4. Print the message ONLY if the passed 'level' is equal to or higher
        // than the current configured log level.
        // Hint: Use level.ordinal() to compare the severity numbers!
        // Make sure the logging action is thread-safe!
        // Check if the PASSED level is >= the CONFIGURED level
        if (level.ordinal() >= this.level.ordinal()) {
            // Pro-tip: It's helpful to print the level in the message so you know what you're looking at!
            System.out.println("[" + level + "] " + message);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Test your implementation here:
        // 1. Get the Logger instance.
        // 2. Log an INFO message: logger.log(LogLevel.INFO, "App started");
        // 3. Log an ERROR message.
        // 4. Change log level to WARNING.
        // 5. Try logging an INFO message again (it shouldn't print this time).

        Logger logger = Logger.getInstance();
        logger.setLogLevel(LogLevel.INFO);
        logger.log(LogLevel.INFO, "App started");
        logger.log(LogLevel.WARNING, "App is slow");
        logger.log(LogLevel.INFO, "App is fine");
        logger.log(LogLevel.WARNING, "App is fine");



    }
}
