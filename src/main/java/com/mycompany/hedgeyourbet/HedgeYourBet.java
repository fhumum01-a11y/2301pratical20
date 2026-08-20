/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hedgeyourbet;

/**
 *
 * @author fhumu
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HedgeYourBet extends JFrame {

    private JLabel questionLabel;
    private JCheckBox option1, option2, option3;
    private JButton submitButton;
    private JLabel scoreLabel;

    private int questionNumber = 0;
    private int score = 0;

    // Five questions
    private final String[] questions = {
        "1. What is the capital city of South Africa?",
        "2. Which language is mainly used for Android development?",
        "3. Which planet is known as the Red Planet?",
        "4. How many days are there in a week?",
        "5. Which company developed Java?"
    };

    // Three choices for each question
    private final String[][] options = {
        {"Pretoria", "Cape Town", "Johannesburg"},
        {"Java", "HTML", "SQL"},
        {"Mars", "Venus", "Jupiter"},
        {"5", "7", "10"},
        {"Sun Microsystems", "Microsoft", "Apple"}
    };

    // Correct answer index
    private final int[] correctAnswers = {
        0,  // Pretoria
        0,  // Java
        0,  // Mars
        1,  // 7
        0   // Sun Microsystems
    };

    public HedgeYourBet() {

        setTitle("Hedge Your Bet Quiz");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 1, 10, 10));

        questionLabel = new JLabel();
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);

        option1 = new JCheckBox();
        option2 = new JCheckBox();
        option3 = new JCheckBox();

        submitButton = new JButton("Submit Answer");

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(questionLabel);
        panel.add(option1);
        panel.add(option2);
        panel.add(option3);
        panel.add(submitButton);
        panel.add(scoreLabel);

        add(panel);

        displayQuestion();

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkAnswer();
            }
        });
    }

    private void displayQuestion() {

        questionLabel.setText(questions[questionNumber]);

        option1.setText(options[questionNumber][0]);
        option2.setText(options[questionNumber][1]);
        option3.setText(options[questionNumber][2]);

        option1.setSelected(false);
        option2.setSelected(false);
        option3.setSelected(false);

        submitButton.setText("Submit Answer");
    }

    private void checkAnswer() {

        boolean[] selected = {
            option1.isSelected(),
            option2.isSelected(),
            option3.isSelected()
        };

        int selectedCount = 0;

        for (boolean answer : selected) {
            if (answer) {
                selectedCount++;
            }
        }

        // Check whether the correct answer was selected
        boolean correctSelected = selected[correctAnswers[questionNumber]];

        // Calculate points
        if (correctSelected) {

            if (selectedCount == 1) {
                score += 5;
            } 
            else if (selectedCount == 2) {
                score += 2;
            } 
            else if (selectedCount == 3) {
                score += 1;
            }
        }

        scoreLabel.setText("Score: " + score);

        questionNumber++;

        if (questionNumber < questions.length) {

            displayQuestion();

        } else {

            showFinalResult();
        }
    }

    private void showFinalResult() {

        String message;

        if (score > 21) {
            message = "Fantastic!";
        } 
        else if (score > 15) {
            message = "Very good";
        } 
        else {
            message = "OK";
        }

        JOptionPane.showMessageDialog(
            this,
            "Quiz completed!\n\nYour score: "
            + score
            + " / 25\n\n"
            + message,
            "Final Result",
            JOptionPane.INFORMATION_MESSAGE
        );

        submitButton.setEnabled(false);
        option1.setEnabled(false);
        option2.setEnabled(false);
        option3.setEnabled(false);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new HedgeYourBet().setVisible(true);
            }
        });
    }
}