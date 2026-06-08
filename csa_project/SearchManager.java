import java.util.*;
import java.io.*;

public class SearchManager {
    //Instance variables

    /*
    Holds the user's name
    */
    private String userName;

    /*
    This FileAnalyzer object is what we analyze the data with. 
    */
    private FileAnalyzer analyzer;

    /*
    This ArrayList stores the user's history in our program. 
    */
    private ArrayList<String> history = new ArrayList<String>();

    //No need for constructor, the instance variables are later defined within the greet method, and the callFileAnalyzer method.

    //Methods

    /*
    The greet() method begins the program. It asks for the user's name, the file name and the data type that will be analyzed. 
    It then instantiates a FileAnalyzer object and assigns it to the FileAnalyzer object called analyzer in the instance variables, based on the replies
    received from the user. 
    */
    public void greet() throws FileNotFoundException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello user! What's your name?");
        userName = sc.next();
        sc.nextLine();
        System.out.println("Greetings, " + userName + ". ");

        System.out.println("For the purposes of this program, please state the name of the text file you will be using, in this format: example.text");
        String fName = sc.next();
        sc.nextLine();
        System.out.println("For the purposes of this program, please state the type of data stored in the text file that you will be analyzing, \n with one of the following letters: s (for string/text), i (for integers), or d (for doubles/decimal numbers).");
        String dataType = sc.next();
        sc.nextLine();
        System.out.println("Awesome! Your file '" + fName + "' of data type '" + dataType + "' is ready to be analyzed!");

        analyzer = new FileAnalyzer(fName, dataType);
    }

    /*
    The callFileAnalyzer() method is the main loop of the program, running until the user is done analyzing their data. 
    Depending on the key pressed by the user, the SearchManager will use the FileAnalyzer object called analyzer to analyze the data and 
    tell the user via System.out.println(), end the program, or tell the user to click a valid command key.
    */
    public void callFileAnalyzer() throws IOException {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running == true) {
            //Gives the user a list of possivle commands
            System.out.println("\n\nPress 'Q' to find the maximum value in your data entries. \n" + 
                            "Press 'Z' to find the minimum value in your data entries. \n" + 
                            "Press 'A' to find the average value in your data entries. \n" + 
                            "Press 'M', then type a keyword to find the number of data entries that contain the keyword inside them. \n" +
                            "Press 'P', then add the data you would like to add to the data entries to add a piece of data to the file. \n" +
                            "Press 'H', to receive your history in this program. \n" +
                            "Press 'E', to stop analyzing your data. \n");
            
            //Creates scanner object
            String userInput = sc.next();
            sc.nextLine();

            /*
            decision tree, depending on user input
            */
           //if the user presses Q, the getMax() method is called on analyzer, a response is given to the user, and the response is added to history
            if (userInput.equals("Q")) {
                String response = "Maximum value found in collected data: " + analyzer.getMax();
                System.out.println(response);
                history.add(response);
            }
            
            //if the user presses A, the getAverage() method is called on analyzer, a response is given to the user, and the response is added to history
            else if (userInput.equals("A")) {
                String response = "Average value found in collected data: " + analyzer.getAverage();
                System.out.println(response);
                history.add(response);
            }

            //if the user presses Z, the getMin() method is called on analyzer, a response is given to the user, and the response is added to history
            else if (userInput.equals("Z")) {
                String response = "Minimum value found in collected data: " + analyzer.getMin();
                System.out.println(response);
                history.add(response);
            }

            //if the user presses M, they are asked to enter a word that we are searching for in the data entries. 
            //then, findDataEntriesWithKeyWord() is called with the word the user inputted in the parameter. 
            //if a word is found, a response is given to the user, and the response is added to history, otherwise nothing is given to the user, nor history
            else if (userInput.equals("M")) {
                System.out.println("We will find the data entries with a specific word in mind. Which word might that be? Answer below.");
                if (sc.hasNext()) {
                    String keyword = sc.next();
                    sc.nextLine();

                    int amountOfTimes = analyzer.findDataEntriesWithKeyWord(keyword);
                    if (amountOfTimes != -1) {
                        String response = "Amount of words entries containing the word " + keyword + ":" + amountOfTimes;
                        System.out.println(response);
                        history.add(response);
                    }
                    
                }
            }

            //if the user presses P, they are asked to type in a piece of data they would like to add to their data file. 
            //this word is then put into the parameter of the addToFile() method called on analyzer, and it is documented in history that the user added data
            else if (userInput.equals("P")) {
                System.out.println("What piece of data would you like to add? Remember to stay consistent with your file's data type.");
                if (sc.hasNext()) {
                    String toAdd = sc.nextLine();

                    analyzer.addToFile(toAdd);
                    history.add(userName + " added the following data: '" + toAdd + "'' to the file.");
                }
            }

            //if the user presses H, they are given their history that has been collected in each branch of the decision tree/if else statements
            else if(userInput.equals("H")) {
                getHistory();
            }

            //if the user presses E, running becomes false, stopping the while statement that must be on to perform anything in this program. The program is essentially finished in this case. 
            else if (userInput.equals("E")) {
                System.out.println("Thank you for using this program. Now exiting analyzer. ");
                running = false;
            }

            //if the user presses any character(s) that is not correct (for example: sdlfkjdlkf), this method is displayed, and the user may try again
            else {
                System.out.println("Invalid command attempt. Please try again!");
            }
        }    
    }

    /*
    This method traverses through the history ArrayList, printing each element. This way, the history is presented to the user as a seperated list of searches and results.
    */
    public void getHistory () {
        for(int i = 0; i < history.size(); i++) {
            System.out.println(history.get(i));
        }
    }
}