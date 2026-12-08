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
    public static void main(String[] args) {
        
        boolean done = false;
        while(!done){
            String uInput = inputPane("Hello User!\nWould you like to read study notes, or take a practice quiz?\nInput the number of what you want to do.\n1. Read Study Notes\n2. Take Practice Quiz\n3. Quit");
            if(uInput.equalsIgnoreCase("3")){
                done = true;
            }
            //code for study notes
            else if(uInput.equalsIgnoreCase("1")){
                boolean subMenuDone = false;
                while(!subMenuDone){
                    uInput = inputPane("hoose notes");
                    if(uInput.equals("1")){
                        messagePane("Note: Systems");
                    }
                    else if(uInput.equals("2")){
                        messagePane("Note: Measuring Success");
                    }
                    else if(uInput.equals("3")){
                        messagePane("Note: The Software Development Process");
                        messagePane("Creating high-quality software involves organization, planning, and utilizing various graphical conventions"
                                + "\nIn layman's terms, making good software needs you to plan it out using diagrams."
                                + "\nComputer scientists have made a view of the software development process known as the \"software development life cycle\" (SDLC)"
                                + "\nOne method is known as the \"waterfall model\". See note 4 for more information.");
                        messagePane("The reason why planning out the SDLC before release is because fixing mistakes found early in the SDLC"
                                + "\nis much less expensive than fixing mistakes found later.");
                        
                        messagePane("Finally, just know that the cost to develop software is not spread equally across phases.");
                    }
                    else if(uInput.equals("4")){
                        messagePane("Note: The Waterfall Model");
                        messagePane("While unfortunately I cannot include a diagram of the Waterfall Model here, I will describe its phases.");
                    }
                    else if(uInput.equals("5")){
                        messagePane("Note: Project Management Tools");
                    }
                    else if(uInput.equals("6")){
                        messagePane("Note: Gantt Charts");
                    }else if(uInput.equals("7")){
                        messagePane("Note: UML");
                    }
                    else if(uInput.equals("8")){
                        subMenuDone = true;
                    }else{
                        messagePane("That is not a valid option!");
                    }
                }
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
