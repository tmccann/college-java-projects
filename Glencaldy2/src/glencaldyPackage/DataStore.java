package glencaldyPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.TreeMap;

public class DataStore {

	public DataStore() {

	}

	
	//save data to file
	public void saveData(LibraryData data) {

		try {
			FileOutputStream fileOut = new FileOutputStream("library.ser");
			ObjectOutputStream objOut = new ObjectOutputStream(fileOut);

			objOut.writeObject(data);
			objOut.close();
			fileOut.close();
			System.out.println("Data Saved");

		} catch (IOException e1) {

			e1.printStackTrace();
		}
	}

	// load data from file
	public LibraryData loadData() {
		
		LibraryData data = null;
		try {
			FileInputStream fileIn = new FileInputStream("library.ser");
			ObjectInputStream objIn = new ObjectInputStream(fileIn);

			data = (LibraryData) objIn.readObject();

			objIn.close();
			fileIn.close();
			return data;

		} catch (FileNotFoundException e) {
			//if no data null will be returned, controller loads testData.
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return data;

	}

}
