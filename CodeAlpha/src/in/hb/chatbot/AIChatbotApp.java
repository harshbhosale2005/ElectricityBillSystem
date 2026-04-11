package in.hb.chatbot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


class NLPProcessor {

    public static String preprocess(String input) {
        input = input.toLowerCase();
        input = input.replaceAll("[^a-zA-Z0-9 ]", "");
        return input;
    }
}
class KnowledgeBase {
    private Map<String, String> responses;

    public KnowledgeBase() {
        responses = new HashMap<>();

        // Pre-trained FAQ
        responses.put("hello", "Hi! How can I help you?");
        responses.put("hi", "Hello! What can I do for you?");
        responses.put("how are you", "I'm just a bot, but I'm doing great!");
        responses.put("what is your name", "I am Java AI Chatbot.");
        responses.put("bye", "Goodbye! Have a nice day.");
    }

    public String getResponse(String input) {
        input = NLPProcessor.preprocess(input);

        for (String key : responses.keySet()) {
            if (input.contains(key)) {
                return responses.get(key);
            }
        }

        return null;
    }

    public void learn(String question, String answer) {
        responses.put(question.toLowerCase(), answer);
    }
}


class Chatbot {
    private KnowledgeBase kb;

    public Chatbot() {
        kb = new KnowledgeBase();
    }

    public String reply(String userInput) {
        String response = kb.getResponse(userInput);

        if (response != null) {
            return response;
        } else {
            return "I don't know that yet. Can you teach me?";
        }
    }

    public void learn(String question, String answer) {
        kb.learn(question, answer);
    }
}


class ChatbotGUI extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private Chatbot bot;
    private String lastUnknownQuestion = null;

    public ChatbotGUI() {
        bot = new Chatbot();

        setTitle("AI Chatbot");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);

        inputField = new JTextField();

        JScrollPane scrollPane = new JScrollPane(chatArea);

        add(scrollPane, BorderLayout.CENTER);
        add(inputField, BorderLayout.SOUTH);

        inputField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String userText = inputField.getText();
                chatArea.append("You: " + userText + "\n");

                String response = bot.reply(userText);

                
                if (response.contains("teach me")) {
                    lastUnknownQuestion = userText;
                }

                chatArea.append("Bot: " + response + "\n");

                
                if (lastUnknownQuestion != null && !response.contains("teach me")) {
                    bot.learn(lastUnknownQuestion, userText);
                    chatArea.append("Bot: Learned new response!\n");
                    lastUnknownQuestion = null;
                }

                inputField.setText("");
            }
        });
    }
}


public class AIChatbotApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ChatbotGUI().setVisible(true);
            }
        });
    }
}