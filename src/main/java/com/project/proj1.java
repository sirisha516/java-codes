package com.project;

import javax.swing.*;
import java.awt.event.*;

public class proj1 extends JFrame implements ActionListener {

    JLabel question;
    JRadioButton r1, r2, r3, r4;
    ButtonGroup bg;
    JButton next;

    int current = 0;
    int marks = 0;

    String questions[] = {
            "Java is a ?",
            "JVM stands for ?",
            "Which package contains Swing classes ?"
    };

    String options[][] = {
            {"Language", "Animal", "Vehicle", "Fruit"},
            {"Java Virtual Machine", "Java Variable Method", "Java Version Manager", "None"},
            {"java.swing", "javax.swing", "java.awt", "javax.awt"}
    };

    String answers[] = {
            "Language",
            "Java Virtual Machine",
            "javax.swing"
    };

    proj1() {

        question = new JLabel();
        question.setBounds(50, 30, 500, 30);

        r1 = new JRadioButton();
        r2 = new JRadioButton();
        r3 = new JRadioButton();
        r4 = new JRadioButton();

        r1.setBounds(50, 80, 300, 30);
        r2.setBounds(50, 120, 300, 30);
        r3.setBounds(50, 160, 300, 30);
        r4.setBounds(50, 200, 300, 30);

        bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);
        bg.add(r4);

        next = new JButton("Next");
        next.setBounds(180, 260, 100, 30);
        next.addActionListener(this);

        add(question);
        add(r1);
        add(r2);
        add(r3);
        add(r4);
        add(next);

        loadQuestion();

        setSize(600, 400);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void loadQuestion() {

        if (current < questions.length) {

            question.setText((current + 1) + ". " + questions[current]);

            r1.setText(options[current][0]);
            r2.setText(options[current][1]);
            r3.setText(options[current][2]);
            r4.setText(options[current][3]);

        } else {

            JOptionPane.showMessageDialog(this,
                    "Exam Finished!\nMarks = " + marks + "/" + questions.length);

            System.exit(0);
        }
    }

    public void actionPerformed(ActionEvent e) {

        String selected = "";

        if (r1.isSelected()) selected = r1.getText();
        if (r2.isSelected()) selected = r2.getText();
        if (r3.isSelected()) selected = r3.getText();
        if (r4.isSelected()) selected = r4.getText();

        if (selected.equals(answers[current])) {
            marks++;
        }

        current++;
        bg.clearSelection();
        loadQuestion();
    }

    public static void main(String[] args) {
        new proj1();
    }
}