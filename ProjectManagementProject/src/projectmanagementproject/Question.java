/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectmanagementproject;

/**
 *
 * @author JuBog3784
 */
public class Question {
    public String title;
    public String answer1;
    public String answer2;
    public String answer3;
    public String answer4;
    public int correctAnswer;
    
    public Question(String title, String ans1, String ans2, String ans3, String ans4, int correctAns){
        this.title = title;
        answer1 = ans1;
        answer2 = ans2;
        answer3 = ans3;
        answer4 = ans4;
        correctAnswer = correctAns;
    }
    
    public String getTitle(){
        return title;
    }
    public String getAns1(){
        return answer1;
    }
    public String getAns2(){
        return answer2;
    }
    public String getAns3(){
        return answer3;
    }
    public String getAns4(){
        return answer4;
    }
    public int getCorrectAns(){
        return correctAnswer;
    }
    
    
    public void setTitle(String title){
        this.title = title;
    }
    public void setAns1(String ans1){
        answer1 = ans1;
    }
    public void setAns2(String ans2){
        answer2 = ans2;
    }
    public void setAns3(String ans3){
        answer3 = ans3;
    }
    public void setAns4(String ans4){
        answer4 = ans4;
    }
    public void setCorrectAns(int correctAns){
        correctAnswer = correctAns;
    }
    
    
    public String toString(){
        String msg = "Question: " + title + "\nFirst answer: " + answer1 + "\nSecond answer: "
                + answer2 + "\nThird answer: " + answer3 + "\nFourth answer: " + answer4 + "\nCorrect answer: " + correctAnswer;
        return msg;
    }
    public Question clone(){
        return new Question(title, answer1, answer2, answer3, answer4, correctAnswer);
    }
    public boolean equals(Question other){
        boolean equal = false;
        if(title.equals(other.getTitle())){
            if(answer1.equals(other.getAns1())){
                if(answer2.equals(other.getAns2())){
                    if(answer3.equals(other.getAns3())){
                        if(answer4.equals(other.getAns4())){
                            if(correctAnswer == other.getCorrectAns()){
                                equal = true;
                            }
                        }
                    }
                }
            }
        }
        return equal;
    }
}
