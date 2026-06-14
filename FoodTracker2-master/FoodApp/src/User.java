import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable{
	private String username, password, gender, goal;
	 private static final long serialVersionUID = -576536105;
	
	private int startWeight;
	private int defecit;
	private double ratio;
	private ArrayList<Day> days;
	public User() {
		days = new ArrayList<Day>();
	}
	public User(String username, String password, String gender, String goal, int startWeight, int defecit, double ratio) {
		
		this.username = username;
		this.password = password;
		this.gender = gender;
		this.goal = goal;
		this.startWeight = startWeight;
		this.defecit = defecit;
		this.ratio = ratio;
		days = new ArrayList<Day>();
	}
	public double getRatio() {
		return ratio;
	}
	public void setRatio(double ratio) {
		this.ratio = ratio;
	}
	public String toString() {
		return username + " " + password + " " + gender + " " + goal + " " + startWeight + " " + defecit + " " + ratio; 
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public ArrayList<Day> getDays() {
		return days;
	}
	public void addDay(Day temp) {
		days.add(temp);
	}
	public void setDays(ArrayList<Day> days) {
		this.days = days;
	}
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getGoal() {
		return goal;
	}
	public void setGoal(String goal) {
		this.goal = goal;
	}
	public int getStartWeight() {
		return startWeight;
	}
	public void setStartWeight(int startWeight) {
		this.startWeight = startWeight;
	}
	public int getDefecit() {
		return defecit;
	}
	public void setDefecit(int defecit) {
		this.defecit = defecit;
	}
}
