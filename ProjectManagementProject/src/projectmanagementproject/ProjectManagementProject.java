/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projectmanagementproject;
import javax.swing.JOptionPane;
import java.util.Scanner;
import java.io.InputStream;
import java.lang.Exception;
public class ProjectManagementProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //setting up input stream
        InputStream file = ProjectManagementProject.class.getResourceAsStream("questions.txt");
        
        //using scanner to read from that input stream
        Scanner s = new Scanner(file);
        
        boolean done = false;
        while(!done){
            String uInput = inputPane("Hello User!\nWould you like to read study notes, or take a practice quiz?\nInput the number of what you want to do.\n1. Read Study Notes\n2. Take Practice Quiz\n3. Quit");
            if(uInput.equalsIgnoreCase("3")){
                done = true;
            }
            else if(uInput.equalsIgnoreCase("1")){
                //put code here please thanks
            }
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
