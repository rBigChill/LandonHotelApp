package LandonHotelApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;

import LandonHotelApp.welcome.WelcomeMessagePrinter;
import LandonHotelApp.time.PresentationTimeAnnouncer;

@SpringBootApplication
public class LandonHotelApp {

	public static void main(String[] args) {
		SpringApplication.run(LandonHotelApp.class, args);

		Thread englishThread = new Thread(new WelcomeMessagePrinter(Locale.ENGLISH), "EN-Thread");
		Thread frenchThread = new Thread(new WelcomeMessagePrinter(Locale.FRENCH), "FR-Thread");

		englishThread.start();
		frenchThread.start();

		// Announce an online live presentation time held at the Landon Hotel.
		// Uses ET as the local time at the hotel and shows ET, MT, and UTC.
		PresentationTimeAnnouncer.printForTodayAt15ET();
	}

}
