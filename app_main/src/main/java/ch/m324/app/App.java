package ch.m324.app;

import ch.m324.greeter.Greeter;

public class App {
    public static void main(String[] args) {
        Greeter greeter = new Greeter();
        // Aufruf der Methode aus dem Submodul greeter_lib
        System.out.println(greeter.greet(args.length > 0 ? args[0] : "M324"));
    }
}
