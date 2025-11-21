/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart3;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
public class messageManagement {
    public final List<String> sentMessage = new ArrayList<>();
    public final List<String> recipientPhone = new ArrayList<>();
    public final List<String> uniqueMessageID = new ArrayList<>();
    public final List<String> hashID = new ArrayList<>();
    public final List<String> disregardMessage = new ArrayList<>();

    public void messageManagement() {

        String[] options = {"Search Id", "Delete by Hash", "Show all sent messages"};
        int action = JOptionPane.showOptionDialog(
                null,
                "Message management",
                "Management",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (action) {
            case 0 -> searchById();
            case 1 -> deleteByHash();
            case 2 -> printMessages();
            default -> {
               
            }
        }
    }

    public void searchById() {

        if (uniqueMessageID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No unique ID to search");
            return;
        }

        String uniqueID = JOptionPane.showInputDialog(null, "Enter unique ID that you want to search");

        if (uniqueID == null) {
            return;
        }

        int id = uniqueMessageID.indexOf(uniqueID);

        if (id == -1) {
            JOptionPane.showMessageDialog(null, "The ID was not found");
            return;
        }

        StringBuilder display = new StringBuilder("\n*** MESSAGE DETAILS ***\n");

        display.append("Message: ").append(id).append(":\n");
        display.append("Message HASHID: ").append(hashID.get(id)).append("\n");
        display.append("Message ID: ").append(uniqueMessageID.get(id)).append("\n");
        display.append("Message content: ").append(sentMessage.get(id)).append("\n");
        display.append("Recipient: ").append(recipientPhone.get(id)).append("\n");

        JOptionPane.showMessageDialog(null, display.toString());
    }

    public void deleteByHash() {

        if (hashID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages available to delete");
            return;
        }

        String hash = JOptionPane.showInputDialog(null, "Enter hashId to delete a message");
        if (hash == null) {
            return;
        }

        
        int index = hashID.indexOf(hash);

        if (index != -1) {
            disregardMessage.add(sentMessage.get(index));
            sentMessage.remove(index);
            recipientPhone.remove(index);
            uniqueMessageID.remove(index);
            hashID.remove(index);

            JOptionPane.showMessageDialog(
                    null,
                    "Message successfully deleted!",
                    "Deleted",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "No message exists with this hash!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void displayLongestMessage() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages available.");
            return;
        }

        int longestIndex = 0;
        for (int i = 1; i < sentMessage.size(); i++) {
            if (sentMessage.get(i).length() > sentMessage.get(longestIndex).length()) {
                longestIndex = i;
            }
        }

        StringBuilder display = new StringBuilder("\n*** Longest Sent Message ***\n");
        display.append("Message: ").append(sentMessage.get(longestIndex)).append("\n");
        display.append("HASH ID: ").append(hashID.get(longestIndex)).append("\n");
        display.append("Unique ID: ").append(uniqueMessageID.get(longestIndex)).append("\n");
        display.append("Recipient Phone: ").append(recipientPhone.get(longestIndex)).append("\n");

        JOptionPane.showMessageDialog(null, display.toString());
    }

    public void printMessages() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages to show.");
            return;
        }
        StringBuilder display = new StringBuilder();
        for (int i = 0; i < sentMessage.size(); i++) {
            display.append(i).append(": ").append(sentMessage.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(null, display.toString(), "All Messages", JOptionPane.INFORMATION_MESSAGE);
         }
    }

