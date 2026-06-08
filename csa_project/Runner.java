import java.util.*;
import java.io.*;

public class Runner{
    public static void main(String[] args) throws FileNotFoundException, IOException {

        //creates a SearchManager object for the user to interact with
        SearchManager manager = new SearchManager();

        //manager greets user, instantiating a FileAnalyzer object using the user's input
        manager.greet();

        //cyclical method that keeps on running so long as the user wants to continue analyzing
        manager.callFileAnalyzer();
    }
}