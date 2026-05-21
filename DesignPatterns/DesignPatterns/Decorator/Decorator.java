package DesignPatterns.Decorator;

// Component interface
interface MessageService {
    void sendMessage(String message);
}

// Concrete component (Base functionality)
class BasicMessageService implements MessageService {
    @Override
    public void sendMessage(String message){
        System.out.println("Sending: " + message);
    }   
}

// Base decorator
abstract class MessageDecorator implements MessageService{
    private MessageService wrappedService;

    public MessageDecorator(MessageService messageService){
        this.wrappedService = messageService;
    }

    public void sendMessage(String message){
        wrappedService.sendMessage(message);
    }
}

// Concrete decorator
class EncryptionDecorator extends MessageDecorator{
    public EncryptionDecorator(MessageService messageService){
        super(messageService);
    }

    @Override
    public void sendMessage(String message){
        String encrypted = "###" + message + "###"; // Dummy encryption
        System.out.println("Log: Message Encrypted.");
        super.sendMessage(encrypted);
    }
}

class LogginDecorator extends MessageDecorator{
    public LogginDecorator(MessageService messageService){
        super(messageService);
    }

    @Override
    public void sendMessage(String message){
        System.out.println("Log: Sending message at " + new java.util.Date());
        String loggedMessgae = message + new java.util.Date();
        super.sendMessage(loggedMessgae);
    }
}

public class Decorator {
    public static void main(String[] args) {
        // MessageService simple =  new BasicMessageService();
        // simple.sendMessage("Hello BOI!");

        // MessageService logged = new LogginDecorator(simple);
        // logged.sendMessage("Hello BOI!");

        MessageService securedAndLogged = new EncryptionDecorator(new LogginDecorator(new BasicMessageService()));
        securedAndLogged.sendMessage("Top Secret");
    }
}
