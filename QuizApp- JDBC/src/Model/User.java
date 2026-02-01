package Model;

import java.util.*;
import MySQLConnection.MySQlMethods;
import Color.Color;
import Util.ScannerUtil;

public class User {
	private int userId;
	private String name;
	private String email;
	private String password;
	private String role;
	private int score;

	private List<QuizParticipation> history = new ArrayList<>();
	private List<ParticipantAnswer> participantAnswerList = new ArrayList<>();

	private static int userCount = 0;

	public User(int userId, String name, String email, String password, String role) {
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.score = 0;
	}

	public int getUserId() {
		return userId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public String getRole() {
		return role;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<QuizParticipation> getHistory() {
		return history;
	}

	public void addHistory(QuizParticipation record) {
		history.add(record);
	}

	public List<ParticipantAnswer> getParticipantAnswerList() {
		return participantAnswerList;
	}

	public void addParticipantAnswer(ParticipantAnswer pa) {
		participantAnswerList.add(pa);
	}

	public static User signup(List<User> users) {
		Scanner sc = new Scanner(System.in);
		boolean validEmail = false;

		System.out.print("Enter name: ");
		String name = ScannerUtil.nextLine(sc, "");

		String email = null;
		while (!validEmail) {
			email = ScannerUtil.nextLine(sc, Color.BRIGHT_CYAN + "Enter email: ");
			if (!(email.contains("@") && email.endsWith(".com"))) {
				System.out.println("Please enter correct email format: (example@mail.com)");
				continue;
			}

			boolean exists = false;
			for (User u : users) {
				if (u.getEmail().equalsIgnoreCase(email)) {
					exists = true;
					break;
				}
			}

			if (exists) {
				System.out.println("Email already exists. Enter a new email.");
			} else {
				validEmail = true;
			}
		}

		System.out.print("Enter password: ");
		String pass = ScannerUtil.nextLine(sc, "");

		int roleOption = ScannerUtil.nextInt(sc, Color.RESET + "Enter role (1.creator / 2.attendee): ");
		String role = (roleOption == 1) ? "creator" : "attendee";

		userCount++;
		User newUser = new User(userCount, name, email, pass, role);

		users.add(newUser);

		boolean inserted = MySQlMethods.setUser(name, email, pass, role, 0);
		if (inserted) {
			System.out.println(Color.GREEN + "Signup successful as a " + role + "." + Color.RESET + "\n");
		} else {
			System.out.println(Color.RED + "Error inserting user into DB!" + Color.RESET);
		}

		return newUser;
	}
	
	
	
	
	

	public static User login(List<User> users) {
		Scanner sc = new Scanner(System.in);

		System.out.print(Color.CYAN + "Enter email: ");
		String email = ScannerUtil.nextLine(sc, "");

		System.out.print("Enter password: ");
		String pass = ScannerUtil.nextLine(sc, "");

		for (User u : users) {
			if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(pass)) {
				System.out.println(
						Color.GREEN + "\nLogin successful. Welcome " + Color.BOLD + u.getName() + "!" + Color.RESET);
				return u;
			}
		}

		System.out.println(Color.RED + "Invalid email or password.\n" + Color.RESET);
		return null;
	}

	public void showHistory() {
		if (history.isEmpty()) {
			System.out.println("No quiz history.\n");
			return;
		}
		System.out.println("Quiz History for " + name + ":");
		for (QuizParticipation qp : history) {
			System.out.println(qp);
		}
		System.out.println();
	}
}
