import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class Home extends Frame {
	private User user;
	private ArrayList<Food> food;
	private ActionListener press;
	public Home(User u){
		food = new ArrayList<Food>();
		food = initFood();
		user = u;
		user.toString(); 
		press = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				buttons(e);
			};
		};
		makePanel();
	
	}
	
	
	
	public ArrayList<Food> initFood(){ // user scanner to input all of the foods items into the arraylist
		ArrayList<Food> temp = new ArrayList<Food>();
		try {
		Scanner foods = new Scanner(new File("src/foods.csv"));
		foods.nextLine();
		while(foods.hasNextLine()) {
			String[] data = foods.nextLine().split(",");
			double[] nutrients = {Double.parseDouble(data[1]), Double.parseDouble(data[2]),Double.parseDouble(data[3]),Double.parseDouble(data[4]),Double.parseDouble(data[5]),Double.parseDouble(data[6]), Double.parseDouble(data[7])};
			temp.add(new Food(data[0], nutrients));
			
		}
		foods.close();
		return temp;
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
			return temp;
		}
	}
	
	public void makePanel() {
		Container home = frame.getContentPane();
		home.setLayout(new BorderLayout());
		JMenu menu = new JMenu(user.getUsername());
		JMenuBar menuBar = new JMenuBar();
		
		menuBar.add(menu);
		JMenuItem item1 = new JMenuItem("Reset Prefrences");
		menu.add(item1);
		item1.addActionListener(press);
		
		JMenuItem item2 = new JMenuItem("Logout");
		menu.add(item2);
		item2.addActionListener(press);
		
		JButton newDay = new JButton("Add Day");
		newDay.addActionListener(press);
		home.add(newDay, BorderLayout.SOUTH);
		
		home.add(menuBar, BorderLayout.NORTH);
		home.add(dayPanels());
		//frame.add(home);
		frame.setVisible(true);
		
	}
	public JPanel dayPanels() {
		JPanel temp = new JPanel();
		temp.setLayout(new FlowLayout());
		for(int i = 0; i<user.getDays().size(); i++) {
			temp.add(user.getDays().get(i).makePanel(i+1));
		}
		temp.setAlignmentX(CENTER_ALIGNMENT);
		temp.setVisible(true);
		return temp;
	}
	public void buttons(ActionEvent e) {
		if(e.getActionCommand().equals("Reset Prefrences")) {
			reset();
		}
		if(e.getActionCommand().equals("Logout")) {
			logout();
		}
		if(e.getActionCommand().equals("Add Day")) {
			frame.dispose();
			AddDay x = new AddDay(food, user);
			
		}
	}
	public void reset() {
		frame.dispose(); 
		Reset x = new Reset(user);
	}
	public void logout() {
		Object[] options = { "Yes", "Cancel" };

      
        int choice = JOptionPane.showOptionDialog(
            null, // Parent component (null means center on screen)
            "Do you want to proceed?", // Message to display
            "Logout", // Dialog title
            JOptionPane.YES_NO_CANCEL_OPTION, // Option type (Yes, No, Cancel)
            JOptionPane.QUESTION_MESSAGE, // Message type (question icon)
            null, // Custom icon (null means no custom icon)
            options, // Custom options array
            options[1] // Initial selection (default is "Cancel")
        );

        // Check the user's choice and display a
        // corresponding message
        if (choice == JOptionPane.YES_OPTION) {
            frame.dispose();
            Login x = new Login();
        }
        else {
            // If the user chose 'Cancel' or closed the
            // dialog
            // show a message indicating the operation is
            // canceled
            JOptionPane.showMessageDialog(null, "Operation canceled.");
        }
	}
	public void addDay() {
		
	}
	
	public void menu() {
		
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public ArrayList<Food> getFood() {
		return food;
	}

	public void setFood(ArrayList<Food> food) {
		this.food = food;
	}
	
}
