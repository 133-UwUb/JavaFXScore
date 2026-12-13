/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.javafxbmi;

/**
 *
 * @author Nick
 */
public class Score {
    private int chinese;
    private int english;
    private int math;

    public void setScores(int a, int b, int c) {
        this.chinese = a;
        this.english = b;
        this.math = c;
    }

    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}

