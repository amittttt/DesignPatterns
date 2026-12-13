package org.decoratorpattern;

public class WhatsappNotifier  extends NotifierDecorator {
    private final String whatsAppNumber;

    public WhatsappNotifier(Notifier notifier, String whatsAppNumber) {
        super(notifier);
        this.whatsAppNumber = whatsAppNumber;
    }

    @Override
    public void send(String message) {
        super.send(message); // Send previous notifications first
        System.out.println("Sending WhatsAPP to " + whatsAppNumber + ": " + message);
    }
}
