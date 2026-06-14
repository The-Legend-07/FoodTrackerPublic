import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.io.IOException;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.event.DocumentEvent;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;

public class Reset extends AddAccount {
	private User u;
	public Reset(User u) {
		super();
		this.u = u;
		frame.getContentPane().removeAll();
		
		makePanel();
	}
	public void makePanel() {
		Container add = frame.getContentPane();
		error.setAlignmentX(CENTER_ALIGNMENT);
		add.setLayout(new BoxLayout(add, BoxLayout.Y_AXIS));
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(qGender());
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(q2());
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(text());
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(end());
		add.add(error);
		
		frame.setVisible(true);
	}
	public JPanel end() {
		JPanel buttons = new JPanel();
		buttons.setLayout(new BoxLayout(buttons, BoxLayout.X_AXIS));
		JButton save = new JButton("Save");
	
		save.addActionListener(press);
		
		buttons.add(save);
		
		return buttons;
	}
	public void save() {
		if(u.getGender().equals("Male") && u.getGoal().equals("Lean")) {
			u.setRatio(1.0);
		}
		else if(u.getGender().equals("Female") && u.getGoal().equals("Lean")) {
			u.setRatio(0.8);
		}
		else {
			u.setRatio(0.0);
		}
		frame.dispose();
		Home x = new Home(u);
	}
	public void buttons(ActionEvent e) throws IOException {
		if(e.getActionCommand().equals("Save")) {
			save();
		}
		if(e.getActionCommand().equals("Lean")) {
			u.setGoal(e.getActionCommand());
			
			
		}
		if(e.getActionCommand().equals("Weight Loss")) {
			u.setGoal("Loss");
		
			
		}
		if(e.getActionCommand().equals("Gain Weight")) {
			u.setGoal("Bulk");
			
			
		}
		if(e.getActionCommand().equals("Male")) {
			u.setGender("Male");
			
		}
		if(e.getActionCommand().equals("Female")) {
			u.setGender("Female");
			
		}
		
		 
	} 
	
	public void textIn(DocumentEvent e) throws BadLocationException {
		Document text = e.getDocument();
		if(text.getProperty("text").equals("User")) {
			
			u.setUsername( text.getText(0, text.getLength()));
			
			if(!checkUsername()) {
				
				error.setText("Invalid Username: Username Already Taken");
			}
			else {
				error.setText("");
			}
		}
		if(text.getProperty("text").equals("Pass")) {
			
			u.setPassword( text.getText(0, text.getLength()));
			
		}
		if(text.getProperty("text").equals("Start")) {
			//System.out.println("Yes");
			try {
				u.setStartWeight(Integer.parseInt(text.getText(0, text.getLength())));
				error.setText("");
				
			}
			catch(NumberFormatException invalid) {
				
				
				error.setText("Invalid, please input a whole number for starting weight");				
			}
		}
		if(text.getProperty("text").equals("End")) {
	
			try {
				u.setDefecit( Integer.parseInt(text.getText(0, text.getLength())));
				error.setText("");
				
			}
			catch(NumberFormatException invalid) {
				
			
				error.setText("Invalid, please input a whole number for desired defecit/surplus");				
			}
		}
		
	}
}
