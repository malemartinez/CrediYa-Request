package co.com.crediyarequests.r2dbc.helper;

import co.com.crediyarequests.model.LoggerPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class Slf4jLoggerAdapter implements LoggerPort {

    private static final Logger log = LoggerFactory.getLogger(Slf4jLoggerAdapter.class);


    @Override
    public void info(String message, Object o) {
        log.info(message,o);
    }

    @Override
    public void debug(String message, Object o) {
        log.debug(message,o);
    }

    @Override
    public void error(String message, Throwable t) {
        log.error(message, t);
    }
}
