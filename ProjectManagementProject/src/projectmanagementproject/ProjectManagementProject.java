/*Justin Bogorad and Alex Van
Dec 7, 2026
ICS4U Project Management Study Program*/
package projectmanagementproject;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import javax.swing.JOptionPane;
public class ProjectManagementProject {
    
    public static Question[] loadQuestions(){
        Question questions[] = new Question[0];
        try{
            File f = new File("src/projectmanagementproject/questions.txt");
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
        }catch(FileNotFoundException e){
                System.out.println("Error: " + e);
        }
        return questions;
    }
    public static void main(String[] args) {
        
    }
    
}
