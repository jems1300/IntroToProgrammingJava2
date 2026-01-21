public class Main {
    public static void main(String[] args) {
        Message secretMessage = new Message("You're slipping Jimmy! I won't stand for this chicanery!");

        System.out.println(secretMessage.getPayload());
        System.out.println(secretMessage.decryptPayload());
    }
}