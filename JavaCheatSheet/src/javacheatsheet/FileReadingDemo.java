package javacheatsheet;
 
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
 
public class FileReadingDemo {
 
	// ===================================================
	// WHICH ONE TO USE
	//
	// FileReader       - one CHARACTER at a time   read()       returns int, -1 at end
	// BufferedReader   - one LINE at a time        readLine()   returns String, null at end
	// Scanner          - one WORD at a time        next()       check with hasNext()
	//                  - or NUMBERS                nextInt()    check with hasNextInt()
	// Files            - WHOLE FILE in one call    readAllLines()
	//
	// Rule of thumb:
	//   lines            -> BufferedReader
	//   words or numbers -> Scanner
	//
	// They wrap inside each other:
	//   new Scanner(new BufferedReader(new FileReader("file.txt")))
	//   FileReader opens the file, BufferedReader makes it faster,
	//   Scanner splits it up
	// ===================================================
 
	// path is relative to the project root, case sensitive on Linux
	private static final String FILE = "data/sample.txt";
 
	public static void examples() {
		readByChar();
		readByLine();
		readByWord();
		readWithDelimiter();
		readWholeFile();
	}
 
	// ---------------------------------------------------
	// 1. CHARACTER BY CHARACTER - FileReader
	// ---------------------------------------------------
	private static void readByChar() {
		System.out.println("--- By char ---");
 
		char[] charArray = new char[20];
		int count = 0;
		int data; // int not char, so it can hold -1 for end of file
 
		// try-with-resources: anything created in the brackets is closed automatically
		try (FileReader reader = new FileReader(FILE)) {
 
			// read FIRST, then check for -1, then store
			// (data = reader.read()) stores the value AND gives it back for the != check
			// brackets needed: != runs before = without them
			// count check goes first so we stop before reading a 21st char
			while (count < charArray.length && (data = reader.read()) != -1) {
				charArray[count] = (char) data; // cast character code to char, 65 -> 'A'
				count++;
			}
 
		} catch (IOException e) { // catch IOException, not Exception, so other bugs aren't hidden
			e.printStackTrace();
		}
 
		// only print the slots we filled
		System.out.println(new String(charArray, 0, count));
		// note: line breaks are characters too, so they show as new lines
	}
 
	// ---------------------------------------------------
	// 2. LINE BY LINE - BufferedReader
	// ---------------------------------------------------
	private static void readByLine() {
		System.out.println("--- By line ---");
 
		try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
			String line;
 
			// same pattern as read(), but end of file is null not -1
			while ((line = br.readLine()) != null) {
				System.out.println(line);
			}
 
		} catch (IOException e) {
			e.printStackTrace();
		}
		// no word splitting here: to get words you'd need line.split("\\s+")
		// Scanner adds nothing for lines, BufferedReader alone is enough
	}
 
	// ---------------------------------------------------
	// 3. WORD BY WORD - Scanner
	// ---------------------------------------------------
	private static void readByWord() {
		System.out.println("--- By word ---");
 
		try (Scanner scanner = new Scanner(new BufferedReader(new FileReader(FILE)))) {
 
			// hasNext() only CHECKS, next() actually READS and moves on
			// forget next() and hasNext() stays true forever = infinite loop
			while (scanner.hasNext()) {
				System.out.println(scanner.next());
			}
 
		} catch (IOException e) {
			e.printStackTrace();
		}
 
		// Keep the pairs together:
		//   hasNext()     -> next()       words
		//   hasNextLine() -> nextLine()   lines
		//   hasNextInt()  -> nextInt()    numbers
		// mixing hasNext() with nextLine() can stop early on blank lines at the end
	}
 
	// ---------------------------------------------------
	// 4. CUSTOM SPLITTING - Scanner.useDelimiter()
	// ---------------------------------------------------
	private static void readWithDelimiter() {
		System.out.println("--- By delimiter ---");
 
		// default splits on whitespace, useDelimiter changes it
		// useful for CSV data e.g. U001,Tommy,tommy@email.com
		// "[,\\r\\n]+" = split on any run of commas or line breaks
		try (Scanner scanner = new Scanner(new BufferedReader(new FileReader(FILE)))) {
			scanner.useDelimiter("[,\\r\\n]+");
 
			while (scanner.hasNext()) {
				System.out.println(scanner.next());
			}
 
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
 
	// ---------------------------------------------------
	// 5. WHOLE FILE AT ONCE - Files (java.nio)
	// ---------------------------------------------------
	private static void readWholeFile() {
		System.out.println("--- Whole file ---");
 
		// plain try, not try-with-resources:
		// readAllLines opens, reads and closes in one call, nothing left to close
		// still needs the catch because IOException is a checked exception
		try {
			List<String> lines = Files.readAllLines(Path.of(FILE));
			for (String line : lines) {
				System.out.println(line);
			}
 
			// whole file as one String:
			// String text = Files.readString(Path.of(FILE));
 
		} catch (IOException e) {
			e.printStackTrace();
		}
		// lines only exists inside the try block
	}
 
	// ===================================================
	// GOTCHAS
	//
	// - Scanner(System.in) is NOT the same as a file Scanner.
	//   Closing it closes System.in for the whole program and it can't be reopened.
	//   Never put it in try brackets. Make ONE as a field and share it.
	//
	// - File Scanners are fine in try brackets, each one is separate.
	//
	// - Closing the outer wrapper closes everything inside it,
	//   so only the outer one goes in the try brackets.
	//
	// - Readers are short-lived tools: keep them LOCAL in the try brackets.
	//   Save the DATA (array, ArrayList) as a field if another method needs it.
	//
	// - FileNotFoundException is a type of IOException,
	//   so catching IOException covers a missing file.
	// ===================================================
}
