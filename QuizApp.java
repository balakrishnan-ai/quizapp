package com.myproject.quizapp;

import javax.swing.*;
import java.awt.event.*;

public class QuizApp extends JFrame {
    private JLabel questionLabel;
    private JRadioButton opt1, opt2, opt3, opt4;
    private ButtonGroup optionsGroup;
    private JButton nextButton;
    
    private String[] questions = {"What is Java?", "Which is a JVM language?"};
    private String[][] options = {
        {"Programming Language", "Coffee", "OS", "Database"},
        {"Python", "C#", "Java", "HTML"}
    };
    private int[] answers = {0, 2};
    private int current = 0, score = 0;
    
    public QuizApp() {
        setTitle("Quiz System");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        questionLabel = new JLabel();
        questionLabel.setBounds(50, 30, 400, 30);
        add(questionLabel);
        
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();
        optionsGroup = new ButtonGroup();
        optionsGroup.add(opt1);
        optionsGroup.add(opt2);
        optionsGroup.add(opt3);
        optionsGroup.add(opt4);
        
        opt1.setBounds(50, 70, 200, 30);
        opt2.setBounds(50, 100, 200, 30);
        opt3.setBounds(50, 130, 200, 30);
        opt4.setBounds(50, 160, 200, 30);
        
        add(opt1); add(opt2); add(opt3); add(opt4);
        
        nextButton = new JButton("Next");
        nextButton.setBounds(200, 200, 100, 30);
        add(nextButton);
        
        loadQuestion();
        
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkAnswer();
                current++;
                if(current < questions.length) {
                    loadQuestion();
                } else {
                    JOptionPane.showMessageDialog(null, "Quiz Over! Score: " + score);
                    System.exit(0);
                }
            }
        });
        
        setVisible(true);
    }
    
    private void loadQuestion() {
        questionLabel.setText(questions[current]);
        opt1.setText(options[current][0]);
        opt2.setText(options[current][1]);
        opt3.setText(options[current][2]);
        opt4.setText(options[current][3]);
        optionsGroup.clearSelection();
    }
    
    private void checkAnswer() {
        int selected = -1;
        if(opt1.isSelected()) selected = 0;
        if(opt2.isSelected()) selected = 1;
        if(opt3.isSelected()) selected = 2;
        if(opt4.isSelected()) selected = 3;
        
        if(selected == answers[current]) score++;
    }
    
    public static void main(String[] args) {
        new QuizApp();
    }
}
