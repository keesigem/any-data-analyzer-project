import java.util.*;
import java.io.*;

public class FileAnalyzer {
    //Instance variables

	/*
	These three ArrayLists store the data from the text file in use. 
	*/
    private ArrayList<String> textData = new ArrayList<String>();
    private ArrayList<Integer> intData = new ArrayList<Integer>();
    private ArrayList<Double> doubleData = new ArrayList<Double>();


	/*
	These Strings store the file name and type, necessary for when the program uses Scanner
	*/
    private String fileName;
    private String dataType;
	
	//Constructor
	public FileAnalyzer (String fileName, String dataType) throws FileNotFoundException{
		this.fileName = fileName;
		this.dataType = dataType;
		makeArrayList();
	}


    //Methods

	/*
	Standard set methods to modify the fileName and dataType from the SearchManager class
	*/
	public void setfileName(String fileName) {
		this.fileName = fileName;
	}
	public void setdataType(String dataType) {
		this.dataType = dataType;
	}

	/*
	The makeArrayList() method fills out one of the ArrayList instance variables depending on the dataType instance variable state 
	(whether its "i", "s" or "d")
	*/
   	public void makeArrayList() throws FileNotFoundException{
		Scanner sc = new Scanner(new File(fileName));
		ArrayList<String> data = new ArrayList<String>();
		
		while(sc.hasNext()) {
			data.add(sc.nextLine());
		}
		sc.close();

		if (dataType.equals("s")) {
			textData = data;
			System.out.println( "Your file data: " +  textData);
		}
		else if (dataType.equals("i")) {
			for (int i = 0; i < data.size(); i++) {
				intData.add(Integer.parseInt(data.get(i)));
			}
			System.out.println( "Your file data: " +  intData);
		}
		else if (dataType.equals("d")) {
			for (int i = 0; i < data.size(); i++) {
				doubleData.add(Double.parseDouble(data.get(i)));
			}
			System.out.println( "Your file data: " +  doubleData);
		}
		else {
			System.out.println("This program cannot analyze this type of data. ");
		}
	}

	/*
	The getMax() method finds the maximum value of the data entries if the data is integers or decimal numbers. 
	Otherwise, it tells the user it cannot analyze the data this way.
	*/
	public double getMax() {
		double max = Double.MIN_VALUE;
		if(dataType.equals("i")) {
			for (int i = 0; i < intData.size();i++ ) {
				if (intData.get(i) > max) {
					max = intData.get(i);
				}
			}
			return max;
		}
		else if (dataType.equals("d")) {
			for (int i = 0; i < doubleData.size();i++ ) {
				if (doubleData.get(i) > max) {
					max = doubleData.get(i);
				}
			}
			return max;
		}
		else {
			System.out.println("We cannot analyze this data type this way, since this is intended for number data.");
			return Double.NaN;
		}
	}

	/*
		The getMin() method finds the minimum value of the data entries if the data is integers or decimal numbers. 
		Otherwise, it tells the user it cannot analyze the data this way.
	*/
	public double getMin() {
		double min = Double.MAX_VALUE;
		if(dataType.equals("i")) {
			for (int i = 0; i < intData.size();i++ ) {
				if (intData.get(i) < min) {
					min = intData.get(i);
				}
			}
			return min;
		}
		else if (dataType.equals("d")) {
			for (int i = 0; i < doubleData.size();i++ ) {
				if (doubleData.get(i) < min) {
					min = doubleData.get(i);
				}
			}
			return min;
		}
		else {
			System.out.println("We cannot analyze this data type this way, since this is intended for number data.");
			return Double.NaN;
		}
	}

	/*
		The getAverage() method finds the average value of the data entries if the data is integers or decimal numbers. 
		Otherwise, it tells the user it cannot analyze the data this way.
	*/
	public double getAverage() {
		double totalSum = 0;
		double count = 0;
		double average;

		if(dataType.equals("i")) {
			for (int i = 0; i < intData.size();i++ ) {
				totalSum += intData.get(i);
				count++;
			}
			average = totalSum / count;
			return average;
		}
		else if (dataType.equals("d")) {
			for (int i = 0; i < doubleData.size();i++ ) {
				totalSum += doubleData.get(i);
				count++;
			}
			average = totalSum / count;
			return average;
		}
		else {
			System.out.println("We cannot analyze this data type this way, since this is intended for number data.");
			return Double.NaN;
		}
	}

	/*
		The findDataEntriesWithKeyWord() method finds the number of data entries that contain a specified keyword if the data is string/text. 
		Otherwise, it tells the user it cannot analyze the data this way.
	*/
	public int findDataEntriesWithKeyWord(String keyword) {
		int count = 0;
		if(keyword == null) {
			return 0;
		}
		if (dataType.equals("s")) {
			for (int i = 0; i < textData.size(); i++) {
				if (textData.get(i).indexOf(keyword) != -1) {
					count++;
					System.out.println("Word with keyword: " + textData.get(i));
				}
			}
			return count;
		}
		else {
			System.out.println("We cannot analyze this data type this way, since this is intended for text data.");
			return -1;
		}
	}	

	/*
	The addToFile method appends the data entered in the parameter to a data ArrayList depending the dataType/data type, and adds the data to the text file as well.
	The method then prints the new data ArrayList, with the latest addition.
	*/
	public void addToFile (String data) throws IOException {
		FileWriter writer = new FileWriter (fileName, true);
		
		if(dataType.equals("s")) {
			writer.write(data + "\n");
			textData.add(data);
			writer.close();
			System.out.println("Your new file data: " + textData);
		}
		else if(dataType.equals("i")) {
			writer.write(Integer.parseInt(data) + "\n");
			intData.add(Integer.parseInt(data));
			writer.close();
			System.out.println("Your new file data: " + intData);
		}
		else if(dataType.equals("d")) {
			writer.write(Double.parseDouble(data) + "\n");
			doubleData.add(Double.parseDouble(data));
			writer.close();
			System.out.println("Your new file data: " + doubleData);
		}
	}
}