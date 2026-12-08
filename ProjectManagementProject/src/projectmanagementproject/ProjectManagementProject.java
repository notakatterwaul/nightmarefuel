/*Justin Bogorad and Alex Van
Dec 7, 2026
ICS4U Project Management Study Program*/
package projectmanagementproject;
import javax.swing.JOptionPane;
import java.util.Scanner;
import java.io.InputStream;
import java.lang.Exception;
public class ProjectManagementProject {
    
    public static Question[] loadQuestions(){
        Question questions[] = new Question[0];
        try{
            InputStream f = ProjectManagementProject.class.getResourceAsStream("src/projectmanagementproject/questions.txt");
            Scanner s = new Scanner(f);
            while(s.hasNextLine()){
                int size = Integer.parseInt(s.nextLine());
                questions = new Question[size];
                for (int i = 0; i < size; i++) {
                    String title = s.nextLine();
                    String answer1 = s.nextLine();
                    String answer2 = s.nextLine();
                    String answer3 = s.nextLine();
                    String answer4 = s.nextLine();
                    int correctAnswer = Integer.parseInt(s.nextLine());
                    questions[i] = new Question(title, answer1, answer2, answer3, answer4, correctAnswer);
                }
            }
        }catch(Exception e){
                messagePane("Exception: " + e);
        }
        return questions;
    }
    /**
     * Asks the user the questions from the data file, in a randomized order
     * The randomizer order is given from the getQuestionOrder method
     * @param questions - The array of questions loaded from the data file
     * @return - Returns the user's score out of ten questions
     */
    public static int quiz(Question[] questions){
        int score = 0;
        int[] order = getQuestionOrder();
        //Runs for the length of the question array
        for (int i = 0; i < questions.length; i++) {
            //Asks the user the question at the order array's number
            int userAnswer = Integer.parseInt(inputPane(questions[order[i]].getTitle() + "\n"
            + questions[order[i]].getAns1() + "\n" + questions[order[i]].getAns2() + "\n" + questions[order[i]].getAns3()
            + "\n" + questions[order[i]].getAns4()));
            //Compares the user's answer to the correct answer to the question asked
            //Increasing their total score if they were correct
            if(userAnswer == questions[order[i]].getCorrectAns()){
                score++;
            }
        }
        return score;
    }
    /**
     * Fills an integer array of size 10 with a randomized sequence of the numbers 1-10
     * with no duplicates
     * This is used to randomized the order of questions asked for the quiz
     * @return - Returns the array of random numbers
     */
    public static int[] getQuestionOrder(){
        int[] order = new int[10];
        int rNum;
        boolean arrayFull = false;
        int index = 0;
        while(!arrayFull){
            if(index == 0){
                rNum = (int)(Math.random() * 10) + 1;
                order[0] = rNum;
                index++;
            }else{
                rNum = (int)(Math.random() * 10) + 1;
                boolean numberExists = false;
                for (int i = 0; i < index; i++) {
                    if(rNum == order[i]){
                        numberExists = true;
                    }
                }
                if(!numberExists){
                    order[index] = rNum;
                    index ++;
                }
            }
            if(index >= 10){
                arrayFull = true;
            }
        }
        return order;
    }
    public static void main(String[] args) {
        Question[] questions = loadQuestions();
        boolean done = false;
        while(!done){
            String uInput = inputPane("Hello User!\nWould you like to read study notes, or take a practice quiz?\nInput the number of what you want to do.\n1. Read Study Notes\n2. Take Practice Quiz\n3. Quit");
            if(uInput.equalsIgnoreCase("3")){
                done = true;
            }
            //code for study notes
            else if(uInput.equalsIgnoreCase("1")){
                //put code here please thanks
            }
            //code for practice test
            else if(uInput.equalsIgnoreCase("2")){
                //put code here please thanks
            }
            else{
                messagePane("That's not a valid option!");
            }
        }
    }
    
    public static void messagePane(String message){
        JOptionPane.showMessageDialog(null, message);
    }
    
    public static String inputPane(String message){
        String input = JOptionPane.showInputDialog(message);
        return input;
    }
    
}
