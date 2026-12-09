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
            InputStream f = ProjectManagementProject.class.getResourceAsStream("questions.txt");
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
     * Fills an integer array of size 10 with a randomized sequence of the numbers 0-9
     * with no duplicates
     * This is used to randomized the order of questions asked for the quiz
     * @return - Returns the array of random numbers
     */
    public static int[] getQuestionOrder(){
        int[] order = new int[10];
        int rNum;
        boolean arrayFull = false;
        //Variable index is the index of the array where the current number is attempting to be placed
        int index = 0;
        //While loop will run until the array of 10 numbers has been filled
        //Which means that all 10 unique numbers 0-9 have been placed in a random order
        while(!arrayFull){
            //First check if the index is zero
            //If it is, we don't need to check for a duplicate number because this is the first number
            if(index == 0){
                //Random number is generated and placed in the array
                //Index is increased by 1 so the next loop attempts to place a number in the next empty space
                rNum = (int)(Math.random() * 10);
                order[0] = rNum;
                index++;
            }else{
                //If the index is greater than zero, we need to check through the rest of the array
                //To ensure a duplicate number is not being placed in the array
                rNum = (int)(Math.random() * 10);
                System.out.println(rNum);
                //A random number is generated, and then compared to every other number in the array
                boolean numberExists = false;
                for (int i = 0; i < index; i++) {
                    if(rNum == order[i]){
                        numberExists = true;
                    }
                }
                //If the number is unique, it is placed in the array at the current index
                //And index is increased by 1 to move along rightwards as new values are added
                if(!numberExists){
                    order[index] = rNum;
                    index ++;
                }
            }
            //When the index reaches 10, this means that the array has been filled 
            //The loop terminates, and then order is returned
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
                boolean subMenuDone = false;
                while(!subMenuDone){
                    uInput = inputPane("Pick a note to read (Input the number of the note desired.)"
                            + "\n1. Systems"
                            + "\n2. Measuring Success"
                            + "\n3. The Software Development Process"
                            + "\n4. The Waterfall Model"
                            + "\n5. Project Management Tools"
                            + "\n6. Gantt Charts"
                            + "\n7. UML"
                            + "\n8. Return to Main Menu.");
                    if(uInput.equals("1")){
                        messagePane("Note: Systems");
                        messagePane("A system is a combination of software (and sometimes hardware) that provides a solution to a problem."
                                + "\nA system involves clients, analysts, designers and developers, testers, users, and others (lawyers, communications officers, specialists, etc.)"
                                + "\nIt does not, however, include Bigfoot.");
                    }
                    else if(uInput.equals("2")){
                        messagePane("Note: Measuring Success");
                        messagePane("Success may be measured by answering the following questions:"
                                + "\nDoes the project solve what it was meant to solve?"
                                + "\nIs it easy to maintain and administer?"
                                + "\nIs it scalable to meet the needs of the client?"
                                + "\nIs there a successful support system in place for the client?"
                                + "\nWas it delivered on time and ready to go?"
                                + "\nWas the client happy with the finished product?"
                                + "\nSome of these questions may be more important than others, depending on what type of software is being developed.");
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
                        
                        messagePane("Phase 0: Problem Statement. Think of a problem to solve.");
                        
                        messagePane("Phase 1: Analysis. Determine how your system should perform."
                                + "\nMake a brief description of the system, its purpose, an overview of how it should work, and how it will exit."
                                + "\nThis phase moves on to the Design phase, and does not return to any phase.");
                        
                        messagePane("Phase 2: Design. Using a top down approach, break up the task into managable parts."
                                + "\nDetermine what classes will be required, and how they will interact.\n(create a list of classes, write class summary boxes, make a class hierarchy diagram.)"
                                + "\nDevelop a flowchart of how your system will work, and write pseudocode for any difficult tasks your system will perform."
                                + "\nCreate a timeline for completion, specify how much time each person will work on each stage (use a Gantt chart)."
                                + "\nNote: You may or may not take more or less time than originally thought. This is fine. Your timeline will be changed as the project progresses."
                                + "\nThis phase moves on to the Implementation phase, and may return to the Analysis phase.");
                        
                        messagePane("Phase 3: Implementation. Code your system in stages, then test at each stage."
                                + "\nWrite user manuals and internal documentation."
                                + "\nBuild an executible JAR/exe so that anyone can use the program."
                                + "\nThis phase moves on to the Testing phase, and may return to the Analysis or Design phases.");
                        
                        messagePane("Phase 4: Test. Testing occurs during Implementation phase, as well."
                                + "\nCompare expected results to actual results."
                                + "\nA final test plan is created in order to ensure the program meets specifications."
                                + "\nThis phase moves on to the Deployment/Maintainence phase, and may return to Analysis, Design, or Implementation.");
                        
                        messagePane("Phase 5: Deployment & Maintainence. This is when you release your program to the world."
                                + "\nUpdate the program as required, fix any bugs that users find, release new features, etc."
                                + "\nThis phase does not move on to any other phases, and may return to any of the 4 prior phases.");
                    }
                    else if(uInput.equals("5")){
                        messagePane("Note: Project Management Tools");
                        messagePane("There are multiple tools that can be used to help manage projects."
                                + "\nWhile there is not space to explain all of them here, you will be able to read what some of these are in their own sections."
                                + "\nGantt Chart"
                                + "\nUML"
                                + "\nDaily Logs"
                                + "\nWeekly Reports"
                                + "\nCommunication (Microsoft Teams, Slack, Google Spaces)");
                    }
                    else if(uInput.equals("6")){
                        messagePane("Note: Gantt Charts");
                        messagePane("Developed by mechanical engineer Henry Gantt in the 1910s,"
                                + "\nGantt charts are tools typically used by people working on large projects"
                                + "\n(Hoover Dam, Eisenhower National Defense Interstate Highway System)"
                                + "\nThey help project managers visualize, schedule, and track scheduled and actual progress of projects."
                                + "\nA Gantt chart template can be found at https://docs.google.com/spreadsheets/d/1krrU7yvYPvbvl_NJFDWGa-MuwcvRi4U5AI6pVqM7gfU/edit?gid=909564389#gid=909564389");
                    }else if(uInput.equals("7")){
                        messagePane("Note: UML");
                        messagePane("UML stands for \"Universal Modeling Language\"."
                                + "\nUML visually specifies parts of a system, making it much easier to understand complex software designs."
                                + "\nFor more information on UML, visit https://www.omg.org/uml/");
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
                int userScore = quiz(questions);
                String msg = "You scored " + userScore + " out of 10.\n";
                if(userScore == 0){
                    msg += "How did you manage that?? Did you look at the notes at all?? Read with your eyes please!";
                }else if(userScore > 0 && userScore < 5){
                    msg += "That's a failing score... Study the notes and try again?";
                }else if(userScore == 5 || userScore == 6){
                    msg += "Well you passed, but you should study more!";
                }else if(userScore == 7){
                    msg += "70%! That's not bad!";
                }else if(userScore == 8 || userScore == 9){
                    msg += "Great job! That's a very good score!";
                }else{
                    msg += "Hey, you got a perfect score! You're doing amazing!";
                }
                messagePane(msg);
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
