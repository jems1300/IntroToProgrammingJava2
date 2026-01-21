public class Message {
    private String payload = "";

    public Message(String payload) {
        for (int index = 0; index < payload.length(); index++) {
            this.payload += (char) (payload.charAt(index) + 3) + ""; //<-- This is a Caesar cipher (I have no clue what that is)
        }
    }

    public String getPayload() {
        return payload;
    }

    public String decryptPayload() {
        String decryptedPayload = "";
        for (int index = 0; index < payload.length(); index++) {
            decryptedPayload += (char) (payload.charAt(index) - 3) + "";
        }
        return decryptedPayload;
    }
}
