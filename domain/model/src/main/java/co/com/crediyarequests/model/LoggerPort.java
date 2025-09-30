package co.com.crediyarequests.model;

public interface LoggerPort {
    void info(String message, Object o);
    void debug(String message, Object o);
    void error(String message, Throwable t);
}
