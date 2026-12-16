package ru.galiev;

import ru.galiev.config.ApplicationConfig;
public class Main {
    public static void main(String[] args) throws Exception {
        try (var config = new ApplicationConfig()) { config.build().run(); }
    }
}
