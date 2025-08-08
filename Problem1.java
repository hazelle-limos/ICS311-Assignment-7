import java.util.*;

// Represents an individual user in the communication graph.
// Each user has a unique ID and may have associated metadata, such as email.
class User {
    private final String id;
    private final Map<String, String> metadata;

    public User(String id) {
        this.id = id;
        this.metadata = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void setMetadata(String key, String value) {
        metadata.put(key, value);
    }

    public String getMetadata(String key) {
        return metadata.getOrDefault(key, null);
    }
}

// Represents a message being sent between two users.
// Includes the sender ID, receiver ID, message metadata (e.g., compression method), and the message body.
class Message {
    private final String sender;
    private final String receiver;
    private final String metadata;
    private final String body;

    public Message(String sender, String receiver, String metadata, String body) {
        this.sender = sender;
        this.receiver = receiver;
        this.metadata = metadata;
        this.body = body;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getMetadata() {
        return metadata;
    }

    public String getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "From: " + sender + "\n" + "To: " + receiver + "\n" + "Metadata: " + metadata + "\n" + "Message: " + body;
    }
}

// Represents the network (graph) of users.
// Users (nodes) are stored in a map and messages can be sent between any two nodes.
class CommunicationGraph {
    private final Map<String, User> nodes;

    public CommunicationGraph() {
        this.nodes = new HashMap<>();
    }

    // Adds a user (node) to the graph if they are not already present.
    public User addNode(String id) {
        if (!nodes.containsKey(id)) {
            User node = new User(id);
            nodes.put(id, node);
            return node;
        }
        return nodes.get(id);
    }

    public User getNode(String id) {
        return nodes.getOrDefault(id, null);
    }

    // Simulates whether a message has been successfully sent between users.
    public void sendMessage (Message message) {
        User sender = nodes.get(message.getSender());
        User receiver = nodes.get(message.getReceiver());

        if (sender == null || receiver == null) {
            System.out.println("Error: Sender or receiver was not found.");
            return;
        }

        System.out.println("Message has been sent!\n" + message);
    }
}

// Provides run-length encoding and decoding methods for message compression.
class RLECompressor {
    // Compresses a string using run-length encoding.
    public static String runLengthEncode(String input) {
        StringBuilder encoded = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= input.length(); i++) {
            if (i < input.length() && input.charAt(i) == input.charAt(i-1)) {
                count++;
            } else {
                encoded.append(input.charAt(i-1)).append(count);
                count = 1;
            }
        }
        return encoded.toString();
    }

    // Decodes a run-length encoded string.
    public static String runLengthDecode(String encoded) {
        StringBuilder decoded = new StringBuilder();
        for (int i = 0; i < encoded.length(); i += 2) {
            char ch = encoded.charAt(i);
            int count = Character.getNumericValue(encoded.charAt(i + 1));
            decoded.append(String.valueOf(ch).repeat(count));
        }
        return decoded.toString();
    }
}

public class Problem1 {
    public static void main(String[] args) {
        CommunicationGraph graph = new CommunicationGraph();

        // Add users (nodes) to the communication graph
        User john = graph.addNode("John");
        User jane = graph.addNode("Jane");

        // Assign metadata to each user (e.g., email)
        john.setMetadata("email", "john@example.com");
        jane.setMetadata("email", "jane@example.com");

        // Example message 1
        String messageBody = "AAABBBBCDDDDD";
        String compressedBody = RLECompressor.runLengthEncode(messageBody);

        Message message = new Message("John", "Jane", "Run-Length Encoded", compressedBody);
        graph.sendMessage(message);
        System.out.println("Decoded: " + RLECompressor.runLengthDecode(compressedBody) + "\n");

        // Example message 2
        String messageBody2 = "ppppqqrrrrsstt";
        String compressedBody2 = RLECompressor.runLengthEncode(messageBody2);

        Message message2 = new Message("Jane", "John", "Run-Length Encoded", compressedBody2);
        graph.sendMessage(message2);
        System.out.println("Decoded: " + RLECompressor.runLengthDecode(compressedBody2));
    }

}