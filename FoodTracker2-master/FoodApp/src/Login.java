import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;

public class Login extends Frame{
	private String username;
	private DocumentListener t;
	private ActionListener l;
	private JButton log;
	private String password;
	private User user;
	public Login() {
		super();
		l = new ActionListener() {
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
		t = new DocumentListener() {
			public void changedUpdate(DocumentEvent e) {
				
			}
			public void removeUpdate(DocumentEvent e) {
				try {
					remove(e);
				} catch (BadLocationException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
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
	
	public boolean validLogin() {
		Scanner users = null;
		try {
			
			users = new Scanner(new File("src/users.csv"));
			users.nextLine();
			while(users.hasNextLine()) {
				String[] info = users.nextLine().split(",");
			
				User temp = decrypt(info[1]);
				
				if(info[0].equals(password) && temp.getUsername().equals(username)) {
					user = temp;
					return true;
				}
			}
			return false;
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			users.close();
		}
		return false;
	}
	public void makePanel() {
		JPanel x = new JPanel();
		Container login = frame.getContentPane();
		login.setLayout(new BoxLayout(login, BoxLayout.Y_AXIS));
		x.setMaximumSize(new Dimension(200,100));
		x.setAlignmentX(CENTER_ALIGNMENT);
		x.add(new JLabel("Username: "));
		JTextField username = new JTextField(20);
		username.getDocument().putProperty("text", "User");
		username.getDocument().addDocumentListener(t);
		AbstractDocument temp = (AbstractDocument) username.getDocument();
		temp.setDocumentFilter(new Filter(8));
	
		x.add(username);
		x.add(new JLabel("Password: "));
		JTextField password = new JTextField(20);
		password.getDocument().putProperty("text", "Pass");
		AbstractDocument pass = (AbstractDocument) password.getDocument();
		pass.setDocumentFilter(new Filter(8));
		password.getDocument().addDocumentListener(t);
		x.add(password);
		
		JPanel buttons = new JPanel();
		buttons.setLayout(new BoxLayout(buttons, BoxLayout.X_AXIS));
		buttons.setAlignmentX(CENTER_ALIGNMENT);
		log = new JButton("Login");
		log.setEnabled(false);
		log.addActionListener(l);
		buttons.add(log);
		buttons.add(Box.createRigidArea(new Dimension(40,40)));
		JButton create = new JButton("Create New Account");
		create.setActionCommand("Create");
		create.addActionListener(l);
		buttons.add(create);
		login.add(x);
		login.add(buttons);
		
		frame.setVisible(true);
	}
	public void buttons(ActionEvent e) throws IOException {
		if(e.getActionCommand().equals("Create")) {
			frame.dispose();
			AddAccount add = new AddAccount();
		} 
		if(e.getActionCommand().equals("Login")) {
			frame.dispose();
			Home home = new Home(user);
		}
		
	}
	public void textIn(DocumentEvent e) throws BadLocationException {
		Document text = e.getDocument();
		if(text.getProperty("text").equals("User")) {
			username = text.getText(0, text.getLength());
		}
		if(text.getProperty("text").equals("Pass")) {
			password = text.getText(0, text.getLength());
		}
		log.setEnabled(validLogin());
	}
	public void remove(DocumentEvent e) throws BadLocationException {
		textIn(e);
	}
	public User getUser() {
		//insert encoding code
		return new User();
	}
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	
	public void setUser(String user) {
		this.username = user;
	}
	
}
