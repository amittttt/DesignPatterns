package org.decoratorpattern;

public class SMSDecorator extends NotifierDecorator {
    private final String phoneNumber;

    public SMSDecorator(Notifier notifier, String phoneNumber) {
        super(notifier);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send(String message) {
        super.send(message); // Send previous notifications first
        System.out.println("Sending SMS to " + phoneNumber + ": " + message);
    }
}
