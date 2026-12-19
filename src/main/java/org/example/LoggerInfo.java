package org.example;

import java.util.logging.Logger;
public class LoggerInfo {
    private static final Logger logger = Logger.getLogger(LoggerInfo.class.getName());

    public static void main(String[] args) {

        LoggerInfo app = new LoggerInfo();
        app.doSinethisng();

    }

    private void doSinethisng() {
        logger.info("Hola como están");
        logger.info("Este es mi primer programa");

    }
}