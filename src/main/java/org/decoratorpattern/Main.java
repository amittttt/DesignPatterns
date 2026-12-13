package org.decoratorpattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {
        // Few Defined Variable
        boolean SMSALERT = true;
        boolean WHATSAPP = true;
        // Always start with the base Email notifier
        Notifier notifier = new EmailNotifier("customer@example.com");

        if(SMSALERT) {
            notifier = new SMSDecorator(notifier, "774823232");
        }if(WHATSAPP) {
            notifier = new WhatsappNotifier(notifier, "774823232");
        }

        // Single call triggers the entire chain
        notifier.send("Your package has been shipped!");

    }
}
