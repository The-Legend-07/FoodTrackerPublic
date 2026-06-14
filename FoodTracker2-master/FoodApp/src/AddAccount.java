import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Base64;
import java.util.Scanner;

import javax.print.attribute.AttributeSet;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.DocumentFilter;

public class AddAccount extends Frame {
	private String gender, prefrence, username, password;
	private int weight, defecit;
	private Double pRatio;
	private boolean[] inputs;
	private DocumentListener text;
	protected ActionListener press;
	
	
	private JButton add;
	protected JLabel error;
	public AddAccount() {
		super();
		inputs = new boolean[6];
		error = new JLabel("");
		press = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					buttons(e);
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			};
		};
		text = new DocumentListener() {
			public void changedUpdate(DocumentEvent e) {
				
			}
			public void removeUpdate(DocumentEvent e) {
				remove(e);
				
			}
			
			public void insertUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				try {
					textIn(e);
				} catch (BadLocationException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		};
		
		makePanel();
		
	}
	
	
	
	public void makePanel() {
		
				
		Container add = frame.getContentPane();
		error.setAlignmentX(CENTER_ALIGNMENT);
		
		add.setLayout(new BoxLayout(add, BoxLayout.Y_AXIS));
		
		
		JPanel q1 = qGender();	
		JPanel q2 = q2();
		JPanel uP = text();
		JPanel end = end();
		JPanel label = label();

		add.add(label);
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(q1);
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(q2);
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(uP);
		add.add(Box.createRigidArea(new Dimension(180, 10)));
		add.add(end);
		add.add(error);
		
		frame.setVisible(true);	
	}
	
	
	public JPanel label() {
		JPanel label = new JPanel();
		label.setMaximumSize(new Dimension(160,20));
		label.add(new JLabel("Add Account"));
		return label;
	}
	public JPanel qGender() {
		JPanel qGender = new JPanel();
		qGender.setLayout(new BoxLayout(qGender, BoxLayout.X_AXIS));
		JLabel label = new JLabel("Select Gender:");
		ButtonGroup gender = new ButtonGroup();
		JRadioButton male = new JRadioButton("Male");
		male.addActionListener(press);
		JRadioButton female = (new JRadioButton("Female"));
		female.addActionListener(press);
		
		gender.add(male);
		gender.add(female);
		qGender.add(label);
		qGender.add(Box.createRigidArea(new Dimension(25, label.getHeight())));
		qGender.add(male);
		qGender.add(female);
		return qGender;
	}
	
	public JPanel q2() {
		JPanel goals = new JPanel();
		goals.setLayout(new BoxLayout(goals, BoxLayout.X_AXIS));
		
		
		JLabel label = new JLabel("Enter Diet Type: ");
		ButtonGroup goal = new ButtonGroup();
		
		JRadioButton protein = new JRadioButton("Lean");
		protein.addActionListener(press);
		JRadioButton weightLoss = (new JRadioButton("Weight Loss"));
		weightLoss.addActionListener(press);
		JRadioButton bulk = new JRadioButton("Gain Weight");
		bulk.addActionListener(press);
		goal.add(protein);
		goal.add(weightLoss);
		goal.add(bulk);
		goals.add(label);
		goals.add(Box.createRigidArea(new Dimension(25, label.getHeight())));
		goals.add(protein);
		goals.add(weightLoss);
		goals.add(bulk);
		
		//goals.setBorder(new LineBorder(Color.black, 4));
		return goals;
	}
	public JPanel text() {
		JPanel uP = new JPanel();
		uP.setLayout(new GridLayout(4,2, 25, 25));
		uP.setMaximumSize(new Dimension(500, 200));
		JTextField username = new JTextField(10);
		AbstractDocument userTemp = (AbstractDocument) username.getDocument();
		username.getDocument().putProperty("text","User");
		
		username.getDocument().addDocumentListener(text);
		userTemp.setDocumentFilter(new Filter(8));
	
	
		JTextField password = new JTextField(10);
		AbstractDocument passTemp = (AbstractDocument) password.getDocument();
		password.getDocument().putProperty("text","Pass");
		
		password.getDocument().addDocumentListener(text);
		passTemp.setDocumentFilter(new Filter(8));
		JTextField startWeight = new JTextField(10);
		AbstractDocument start = (AbstractDocument) startWeight.getDocument();
		startWeight.getDocument().putProperty("text","Start");
		start.setDocumentFilter(new Filter(3));
		startWeight.getDocument().addDocumentListener(text);
		
		JTextField endWeight = new JTextField(10);
		AbstractDocument end = (AbstractDocument) endWeight.getDocument();
		endWeight.getDocument().putProperty("text","End");
		end.setDocumentFilter(new Filter(4));
		endWeight.getDocument().addDocumentListener(text);
		
		JLabel userText = new JLabel("Enter Username: ");
		JLabel passText = new JLabel("Enter Password: ");
		JLabel startText = new JLabel("Enter Starting Weight: ");
		JLabel endText = new JLabel("Enter Preferred Calorie Defecit/Surplus: ");
		
		uP.add(userText);
		uP.add(username);
		uP.add(passText);
		uP.add(password);
		uP.add(startText);
		uP.add(startWeight);
		uP.add(endText);
		uP.add(endWeight);
		
		
		return uP;
	}
	
	public JPanel end() {
		JPanel buttons = new JPanel();
		buttons.setLayout(new BoxLayout(buttons, BoxLayout.X_AXIS));
		add = new JButton("Add");
		add.setEnabled(false);
		add.addActionListener(press);
		JButton close = new JButton("Close");
		close.addActionListener(press);
		buttons.add(add);
		buttons.add(Box.createRigidArea(new Dimension(40,40)));
		buttons.add(close);
		return buttons;
	}
	public void create() throws IOException {
		
		
		 
		
		if(gender.equals("Male") && prefrence.equals("Lean")) {
			pRatio = 1.0;
		}
		else {
			pRatio = 0.8;
		}
		
		User newUser = new User(username, password, gender, prefrence, weight, defecit, pRatio);
		String data = encryptUser(newUser);
		try {
			FileWriter users = new FileWriter("src/Users.csv",true);
			users.append(password + "," + data + "\n");

			users.close();
		}
		catch(FileNotFoundException e) {
			System.out.println("Close the CSV file if it is opened");
		}
		frame.getContentPane().setVisible(false);
		frame.dispose();
		Login newLogin = new Login();
		
	}
	
	
	public void buttons(ActionEvent e) throws IOException {
		if(e.getActionCommand().equals("Add")) {
			create();
		}
		if(e.getActionCommand().equals("Lean")) {
			prefrence = e.getActionCommand();
			inputs[0] = true;
			
		}
		if(e.getActionCommand().equals("Weight Loss")) {
			prefrence = "Loss";
			inputs[0] = true;
			
		}
		if(e.getActionCommand().equals("Gain Weight")) {
			prefrence = "Bulk";
			inputs[0] = true;
			
		}
		if(e.getActionCommand().equals("Male")) {
			gender = "Male";
			inputs[1] = true;
		}
		if(e.getActionCommand().equals("Female")) {
			gender = "Female";
			inputs[1] = true;
		}
		if(e.getActionCommand().equals("Close")) {
			System.out.println("Yes");
			frame.getContentPane().removeAll();
			frame.dispose();
			Login returnLogin = new Login();
		}
		add.setEnabled(check());
	} 
	
	public void textIn(DocumentEvent e) throws BadLocationException {
		Document text = e.getDocument();
		if(text.getProperty("text").equals("User")) {
			
			this.username = text.getText(0, text.getLength());
			inputs[2] = true;
			if(!checkUsername()) {
				inputs[2] = false;
				error.setText("Invalid Username: Username Already Taken");
			}
			else {
				error.setText("");
			}
		}
		if(text.getProperty("text").equals("Pass")) {
			
			this.password = text.getText(0, text.getLength());
			inputs[3] = true;
		}
		if(text.getProperty("text").equals("Start")) {
			//System.out.println("Yes");
			try {
				weight = Integer.parseInt(text.getText(0, text.getLength()));
				error.setText("");
				inputs[4] = true;
			}
			catch(NumberFormatException invalid) {
				
				inputs[4] = false;
				error.setText("Invalid, please input a whole number for starting weight");				
			}
		}
		if(text.getProperty("text").equals("End")) {
	
			try {
				defecit = Integer.parseInt(text.getText(0, text.getLength()));
				error.setText("");
				inputs[5] = true;
			}
			catch(NumberFormatException invalid) {
				
				inputs[5] = false;
				error.setText("Invalid, please input a whole number for desired defecit/surplus");				
			}
		}
		add.setEnabled(check());
	}
	public void remove(DocumentEvent e) {
		Document text = e.getDocument();
		if(text.getProperty("text").equals("User") && text.getLength() == 0) {
			inputs[2] = false;
		}
		if(text.getProperty("text").equals("Pass") && text.getLength() == 0) {
			inputs[3] = false;
		}
		if(text.getProperty("text").equals("Start") && text.getLength() == 0) {
			inputs[4] = false;
		}
		if(text.getProperty("text").equals("End") && text.getLength() == 0) {
			inputs[5] = false;
		}
		add.setEnabled(check());
	}
	private boolean check() {
		
		for(int i = 0; i<inputs.length; i++) {
			if(inputs[i] ==false) {
				return false;
			}
		}
		return true;
	}
	
	public boolean checkUsername()   { 
		
		Scanner names = null;
		try {
			names = new Scanner(new File("src/Users.csv"));
			names.nextLine();
			while(names.hasNextLine()) {
				String[] info = names.nextLine().split(",");
				
				
				User temp = decrypt(info[1]);
				if(temp.getUsername().equals(username)) {
					return false;
				}
			}
			
			return true;

		} 
		
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
			return false;
		}
		catch(IOException e) {
			e.printStackTrace();
			return false;
		}
		finally {
			names.close();
		}
		
	}
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPrefrence() {
		return prefrence;
	}

	public void setPrefrence(String prefrence) {
		this.prefrence = prefrence;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public int getDefecit() {
		return defecit;
	}

	public void setDefecit(int goalWeight) {
		this.defecit = goalWeight;
	}

	public Double getpRation() {
		return pRatio;
	}

	public void setpRation(Double pRation) {
		this.pRatio = pRation;
	}
	
	
}
