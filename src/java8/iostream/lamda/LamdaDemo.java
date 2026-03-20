package java8.iostream.lamda;
@FunctionalInterface
interface Message {
    void displayMessage();
}

// Concrete implementation class
class MessageImpl implements Message {
    @Override
    public void displayMessage() {
        System.out.println("Hello from concrete class!");
    }
}
public class LamdaDemo {
    public static void main(String[] args) {
        // CASE I: Concrete implementation
        MessageImpl messageImpl = new MessageImpl();
        messageImpl.displayMessage();

        // CASE II: Anonymous class (FIXED: added ; and method call)
        Message messageRef = new Message() {
            @Override
            public void displayMessage() {
                System.out.println("Hello Lambda expressions !!");
            }
        };  // ← MISSING SEMICOLON ADDED
        messageRef.displayMessage();  // ← CALL THE METHOD

        // CASE III: Lambda (bonus)
        Message lambdaMsg = () -> System.out.println("Hello from Lambda!");
        lambdaMsg.displayMessage();
    }
}

