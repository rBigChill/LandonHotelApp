package LandonHotelApp.welcome;

import java.util.Locale;
import java.util.ResourceBundle;

public class WelcomeMessagePrinter implements Runnable {

    private final Locale locale;

    public WelcomeMessagePrinter(Locale locale) {
        this.locale = locale;
    }

    @Override
    public void run() {
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
        String message = bundle.getString("welcome.message");
        System.out.println("[" + Thread.currentThread().getName() + " - " + locale + "] " + message);
    }
}

