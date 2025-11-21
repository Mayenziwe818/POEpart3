package poepart3;

import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;

public class Registeration {

    String registeredUser;
    String registeredPassword;
    String registeredPhone;

    ArrayList<String> disregardMessage = new ArrayList<>();
    ArrayList<String> storeMessage = new ArrayList<>();
    ArrayList<String> sentMessage = new ArrayList<>();
    ArrayList<String> uniqueMessageID = new ArrayList<>();

    ArrayList<String> messageIDs = new ArrayList<>();
    ArrayList<String> hashIDs = new ArrayList<>();
    ArrayList<String> recipientPerMessage = new ArrayList<>();

    Random random = new Random();

    
    public boolean userNameCheck(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public boolean passwordCheck(String password) {
        return password != null && password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*+=-]).{8,}$");
    }

    public boolean cellNumberCheck(String cellphone) {
        return cellphone != null && cellphone.matches("^(\\+27|0)[6-8][0-9]{8}$");
    }

    
    public void signUp() {

        String userName;
        do {
            userName = JOptionPane.showInputDialog("Enter Username (must include '_' and be <= 5 characters)");
            if (userName == null) return;
            if (!userNameCheck(userName)) {
                JOptionPane.showMessageDialog(null, "Invalid username. Example: ab_c");
            }
        } while (!userNameCheck(userName));
        registeredUser = userName;

        String userPassword;
        do {
            userPassword = JOptionPane.showInputDialog("Enter Password (uppercase, lowercase, number, special char)");
            if (userPassword == null) return;
            if (!passwordCheck(userPassword)) {
                JOptionPane.showMessageDialog(null, "Weak password. Please try again.");
            }
        } while (!passwordCheck(userPassword));
        registeredPassword = userPassword;

        String userCell;
        do {
            userCell = JOptionPane.showInputDialog("Enter Cellphone (+27 / 0 start)");
            if (userCell == null) return;
            if (!cellNumberCheck(userCell)) {
                JOptionPane.showMessageDialog(null, "Invalid cellphone number.");
            }
        } while (!cellNumberCheck(userCell));
        registeredPhone = userCell;

        JOptionPane.showMessageDialog(null, "Registration successful!");
    }

    public void signIn() {

        if (registeredUser == null || registeredPassword == null) {
            JOptionPane.showMessageDialog(null, "You must sign up first!");
            return;
        }

        String userName = JOptionPane.showInputDialog("Enter your username:");
        String userPassword = JOptionPane.showInputDialog("Enter your password:");

        if (userName == null || userPassword == null) {
            JOptionPane.showMessageDialog(null, "Login cancelled.");
            return;
        }

        if (!userName.equals(registeredUser) || !userPassword.equals(registeredPassword)) {
            JOptionPane.showMessageDialog(null, "Incorrect credentials!");
            return;
        }

        // Login success
        String[] options = {"Send message", "Coming soon", "Exit"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Welcome to chatbot!",
                "Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case 0 -> sendMessage();
            case 1 -> JOptionPane.showMessageDialog(null, "Coming soon!");
            case 2 -> System.exit(0);
            default -> JOptionPane.showMessageDialog(null, "Invalid option");
        }
    }

    public void sendMessage() {

        String recipient;
        do {
            recipient = JOptionPane.showInputDialog("Enter recipient number:");
            if (recipient == null) return;
            if (!cellNumberCheck(recipient)) JOptionPane.showMessageDialog(null, "Invalid recipient.");
        } while (!cellNumberCheck(recipient));

        String msgCountStr = JOptionPane.showInputDialog("How many messages do you want to send?");
        if (msgCountStr == null) return;

        try {
            int msgCount = Integer.parseInt(msgCountStr);

            for (int i = 0; i < msgCount; i++) {
                String message = JOptionPane.showInputDialog("Enter message (" + (i + 1) + " of " + msgCount + ")");
                if (message == null) return;

                String[] options = {"Send message", "Store message", "Disregard message"};
                int action = JOptionPane.showOptionDialog(
                        null,
                        "Choose action:",
                        "Message Action",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        options[0]
                );

                switch (action) {
                    case 0 -> {
                        String id = checkMessageId();
                        sentMessage.add(message);
                        uniqueMessageID.add(id);
                        messageIDs.add(id);
                        recipientPerMessage.add(recipient);

                        String hash = createMessageHash(id, sentMessage.size());
                        hashIDs.add(hash);

                        JOptionPane.showMessageDialog(null,
                                "Message Sent\nID: " + id + "\nHash: " + hash);
                    }

                    case 1 -> storeMessage.add(message);
                    case 2 -> disregardMessage.add(message);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid number!");
        }
        printMessages();
        JOptionPane.showMessageDialog(null, "Total messages sent: " + sentMessage.size());

        String[] afterOptions = {"Message Management", "Exit Chatbot"};
        int afterChoice = JOptionPane.showOptionDialog(
                null,
                "What would you like to do next?",
                "Next Step",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                afterOptions,
                afterOptions[0]
        );

        messageManagement manage = new messageManagement();
        manage.sentMessage.addAll(sentMessage);
        manage.recipientPhone.addAll(recipientPerMessage);
        manage.uniqueMessageID.addAll(uniqueMessageID);
        manage.hashID.addAll(hashIDs);

        if (afterChoice == 0) {
            manage.messageManagement();
        } else {
            System.exit(0);
        }
    }

    public String checkMessageId() {
        String id;
        do {
            id = (1 + random.nextInt(9)) + String.format("%09d", random.nextInt(1_000_000_000));
        } while (uniqueMessageID.contains(id));
        return id;
    }

    public String createMessageHash(String messageId, int messageNum) {
        String prefix = messageId.substring(0, 2);
        return prefix + ":" + messageNum;
    }

    public void printMessages() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages sent.");
            return;
        }

        StringBuilder sb = new StringBuilder("*** SENT MESSAGES ***\n");

        for (int i = 0; i < sentMessage.size(); i++) {
            sb.append("Message ").append(i + 1).append("\n")
              .append("Hash: ").append(hashIDs.get(i)).append("\n")
              .append("ID: ").append(uniqueMessageID.get(i)).append("\n")
              .append("To: ").append(recipientPerMessage.get(i)).append("\n")
              .append("Content: ").append(sentMessage.get(i)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
