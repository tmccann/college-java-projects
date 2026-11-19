package javacheatsheet;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;

public class SerializationDemo {

	// ===================================================
	// SERIALIZATION
	//
	// Saves whole Java objects to a file and loads them back exactly as they were.
	//
	//   ObjectOutputStream  writeObject(obj)   save
	//   ObjectInputStream   readObject()       load (returns Object, needs a cast)
	//
	// The file is BINARY: you can't read or edit it in a text editor.
	//
	// Benefits:  less code, keeps structure and types, no parsing or splitting
	// Downsides: not human readable, Java only, can break if the class changes
	//
	// Use it for: your program's own data that only your program reads
	// Use text files when people need to read/edit the data or another program uses it
	// ===================================================

	// .dat is just a common naming convention for binary data files
	private static final String FILE = "data/users.dat";

	// ---------------------------------------------------
	// THE CLASS BEING SAVED
	// In a real project this is its own file e.g. User.java
	// ---------------------------------------------------
	static class DemoUser implements Serializable {

		// version number for the class
		// without it, changing the class (adding a field) can stop old files loading
		// with InvalidClassException. Set it once, leave it alone.
		private static final long serialVersionUID = 1L;

		private String username;
		private String password;
		private boolean admin;

		// transient = NOT saved. Comes back as the default (null / 0 / false)
		// use for things that shouldn't or can't be saved
		private transient boolean loggedIn;

		public DemoUser(String username, String password, boolean admin) {
			this.username = username;
			this.password = password;
			this.admin = admin;
		}

		public String getUsername() {
			return username;
		}

		public boolean isAdmin() {
			return admin;
		}

		// RULE: every one of YOUR classes held as a field must also implement Serializable
		// or saving throws NotSerializableException
		// (String, Integer, HashMap, ArrayList, LocalDate already do)
	}

	// the map is the program's data, so it's a field (other methods use it)
	// the streams are short-lived tools, so they stay local in try brackets
	private static HashMap<String, DemoUser> users;

	public static void examples() {
		loadUsers();

		// add a user, then save the WHOLE map again
		users.put("tommy", new DemoUser("tommy", "pass123", false));
		saveUsers();

		// read it back to prove it worked
		loadUsers();
		for (DemoUser u : users.values()) {
			System.out.println(u.getUsername() + " admin=" + u.isAdmin());
		}
	}

	// ---------------------------------------------------
	// SAVE - writes the whole map, overwriting the old file
	// ---------------------------------------------------
	private static void saveUsers() {

		// FileOutputStream OVERWRITES by default, no need to delete first
		// NEVER use append mode new FileOutputStream(FILE, true) with ObjectOutputStream:
		// each stream writes a header, a second one mid-file = StreamCorruptedException
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {

			out.writeObject(users); // saves the map AND every DemoUser inside it

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ---------------------------------------------------
	// LOAD - first run creates the file with a default admin
	// ---------------------------------------------------
	@SuppressWarnings("unchecked") // the cast below can't be checked by the compiler
	private static void loadUsers() {

		// FIRST RUN: no file yet, so seed it
		// without an admin nobody could log in to add users
		if (!new File(FILE).exists()) {
			users = new HashMap<>();
			users.put("admin", new DemoUser("admin", "admin", true));
			// in a real system the admin would be forced to change this password
			saveUsers(); // save straight away so the file exists from now on
			return;
		}

		// NORMAL RUN: load the map
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {

			// readObject() returns Object, so cast it to what you saved
			// it rebuilds every object with all fields filled in, no field-by-field reading
			users = (HashMap<String, DemoUser>) in.readObject();

		} catch (IOException | ClassNotFoundException e) {
			// ClassNotFoundException: Java can't find the class to rebuild the object
			e.printStackTrace();
			users = new HashMap<>(); // fall back to empty so the program doesn't crash
		}
	}

	// ===================================================
	// HOW IT FITS A PROJECT
	//
	// 1. Start-up:     loadUsers()  (seeds admin on first run)
	// 2. While running: change the map: put / remove / edit
	// 3. After EVERY change: saveUsers()  (safer than only saving on exit)
	//
	// Then use it like any HashMap:
	//   DemoUser user = users.get("admin");
	//   user.getUsername();
	//
	// GOTCHAS
	//
	// - Don't let the last admin be deleted, or you're locked out
	//   (seeding only runs when the file is missing)
	//
	// - If the program crashes mid-save, the file can be half written.
	//   Real systems save to a temp file then rename it. Fine to skip for coursework.
	//
	// - Change the class a lot (rename fields) and old .dat files may not load.
	//   Delete the .dat file while developing and let it re-seed.
	//
	// - Only load files your own program wrote. Loading untrusted serialized data
	//   is a known security risk.
	// ===================================================
}
