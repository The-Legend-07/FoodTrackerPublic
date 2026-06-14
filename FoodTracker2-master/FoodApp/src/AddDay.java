import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;

public class AddDay extends Frame {
    private ArrayList<Food> foods;
    private User user;
    private JTextField textField;
    private JPopupMenu suggestionPopup;
    private JLabel foodLabel;
    private Food food;
    private ArrayList<Day> days = new ArrayList<Day>();
    int weight = 0;


    public AddDay(ArrayList<Food> foods, User user) {
        super();
        this.user = user;
        this.foods = foods;
        Search(this.user);
    }

    public JPanel makePanel(ArrayList<Food> food) {
        foods = food;
        JPanel x = new JPanel(new GridBagLayout());
        return x;
    }


    public void Search(User user) {
        JPanel panel = new JPanel(new GridBagLayout()); // Flexible layout for positioning
        frame.add(panel);
        
        Day x = new Day();

        // Constraints for placing components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10); // margin around components

        // === Text Field Setup ===
        textField = new JTextField("Enter food here", 20);
        textField.setForeground(Color.GRAY);
        textField.setHorizontalAlignment(JTextField.CENTER);

        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(textField, gbc);

        //placeholder text code
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals("Enter food here")) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
                updateFoodSuggestions();
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText("Enter food here");
                    textField.setForeground(Color.GRAY);
                }
            }
        });

        // to show options
        suggestionPopup = new JPopupMenu();
        suggestionPopup.setFocusable(false);

        textField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateFoodSuggestions();
            }
            public void removeUpdate(DocumentEvent e) {
                updateFoodSuggestions();
            }
            public void changedUpdate(DocumentEvent e) {
                updateFoodSuggestions();
            }
        });

        //submit button
        JButton button = new JButton("Submit");
        
        gbc.gridx = 1; 
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(button, gbc);
        
       //nutritional info display
        JPanel labelPanel = new JPanel(new GridBagLayout()); // centers the label inside it
        foodLabel = new JLabel("");
        labelPanel.add(foodLabel);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(labelPanel, gbc);
        
        JTextField text2 = new JTextField(10);
        AbstractDocument text3 = (AbstractDocument) text2.getDocument();
        text3.setDocumentFilter(new Filter(4));
        JLabel question = new JLabel("Input weight of food (in grams):");
        
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(text2, gbc);
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(question, gbc);
        //add food button
        JButton button2 = new JButton("Add Food");
        button2.setEnabled(false);
        gbc.gridy = 3; 
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(button2, gbc);
        
        //add day button
        JButton button3 = new JButton("Add Day");
        
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(button3, gbc);
        
        JButton button4 = new JButton("Close");
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(button4, gbc);
        
        JLabel error = new JLabel("");
        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(error, gbc);
        
        //this is for search bar to reset and stuff
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userInput = textField.getText().trim();
                if (userInput.isEmpty() || userInput.equalsIgnoreCase("enter food here")) {
                    System.out.println("Please enter a food name.");
                    return;
                } 

                Food foundFood = null;
                for (Food f : foods) {
                    if (f.getName().equalsIgnoreCase(userInput)) {
                        foundFood = f;
                        break;
                    }
                }

                if (foundFood != null) {
                    System.out.println("Submitted food: " + foundFood);
                    foodLabel.setText(
                    "<html><div style='text-align:center;'>" +
                    "<html><b>" + foundFood.getName().toUpperCase() + "</b><br>" +
                    "--------" + "<br>" +
                    "Calories: " + foundFood.getNutrients()[0] + "<br>" +
                    "Fat: " + foundFood.getNutrients()[1] + "<br>" +
                    "Carbohydrates: " + foundFood.getNutrients()[2] + "<br>" +
                    "Sugar: " + foundFood.getNutrients()[3] + "<br>" +
                    "Protein: " + foundFood.getNutrients()[4] + "<br>" +
                    "Fiber: " + foundFood.getNutrients()[5] + "<br>" +
                    "Cholesterol: " + foundFood.getNutrients()[6] + "</html>"
                    );
                    panel.revalidate();
                    panel.repaint();
                    food = foundFood;
                    
                    textField.setText("Enter food here");
                    textField.setForeground(Color.GRAY);
                    suggestionPopup.setVisible(false);
                } else {
                    System.out.println("No exact match found for: '" + userInput + "'.");
                }
            }
        });
        
        //add food
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	food.adjustFood(weight);
            	System.out.println(weight);
            	x.addFood(food.getNutrients()[0],food.getNutrients()[1],food.getNutrients()[2],food.getNutrients()[3],food.getNutrients()[4],food.getNutrients()[5],food.getNutrients()[6], food);
            	System.out.println(x);
            }
        });
        
        //add day
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	double calsEaten = x.getCal();
            	String preference = user.getGoal();
            	
            	if(preference.equals("Lean") && 2000-user.getDefecit() >= x.getCal() && x.getProtein() >= user.getRatio()*user.getStartWeight() ) {
            		x.setMet(true);
            	}
            	else if(preference.equals("Bulk") && 2000+user.getDefecit() <= x.getCal()) {
            		x.setMet(true);
            	}
            	else if(preference.equals("Loss") &&  2000-user.getDefecit() >= x.getCal()){
            		x.setMet(true);
            	}
            	String preText = "";
				try {
					preText = encryptUser(user);
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
            	user.addDay(x);
            	try {
            		
					String text = encryptUser(user);
					File file = new File("src/Users.csv");
					Scanner scan = new Scanner(file);
					ArrayList<String[]> info = new ArrayList<String[]>();
					while(scan.hasNextLine()) {
						String[] row = scan.nextLine().split(",");
						info.add(row);
					}
					for (int i = 0; i < info.size(); i++) {
						if (info.get(i)[0].equals(user.getPassword()) && info.get(i)[1].equals(preText)) {
							info.get(i)[1] = text;
							break;
						}
					}
            		
					FileWriter fw = new FileWriter("src/Users.csv", false);
					BufferedWriter users = new BufferedWriter(fw);

					for (String[] row : info) {
					    users.write(String.join(",", row));
					    users.newLine(); 
					}

					users.close();
					
            		frame.dispose();
            		Home home = new Home(user);
//					String text = encryptUser(user);
//					File file = new File("src/Users.csv");
//					Scanner scan = new Scanner(file);
//					while(scan.hasNextLine()) {
//						ArrayList<String[]> info = new ArrayList<String[]>();
//						String[] row = scan.nextLine().split(",");
//						info.add(row);
//						if (info.get(0)[0].equals(user.getPassword()) && info.get(0)[1].equals(preText)) {
//							info.get(0)[1] = text;
//							
//							FileWriter users = new FileWriter("src/Users.csv", false);
//							
//							for (String[] r : info) {
//						    users.write(String.join(",", r));
//							}
//							users.close();
//							break;
//						}
//
//					}

				
					
					
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
            	
            	
            	//day, add that to the Users preexisting day arraylist, reencrypt this data into a string, using scanner f
            	/*
            	 * code here will be as follows
            	 * 
            	 * if (maintenance - deficit >= totalCalsEaten){
            	 * 		x.setMet(true);
            	 * } 
            	 * create new day object temp and set equal to this day obj, then add temp
            	 * to arrayList of Day objects, then delete/reset this day obj
            	 * 
            	 */
            }
        });
        button4.addActionListener(new ActionListener() {
        	

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				frame.dispose();
        		Home home = new Home(user);
			}

				
        });
        
        text2.getDocument().addDocumentListener(new DocumentListener() {

			@Override
			public void insertUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				Document text = e.getDocument();
				try {
					weight = Integer.parseInt(text.getText(0, text.getLength()));
					
					error.setText("");
					
					button2.setEnabled(true);
				}
				catch(NumberFormatException invalid) {
					
					button2.setEnabled(false);
					error.setText("Invalid, please input a whole number for starting weight");				
				} catch (BadLocationException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				
			}
        
        });
    }


    //autofill popup
    private void updateFoodSuggestions() {
        String input = textField.getText().toLowerCase().trim();

        if (input.isEmpty() || input.equals("enter food here")) {
            suggestionPopup.setVisible(false);
            return;
        }

        ArrayList<String> matches = new ArrayList<>();
        for (Food f : foods) {
            String name = f.getName().toLowerCase();
            if (name.contains(input)) {
                matches.add(f.getName());
            }
        }

        if (matches.isEmpty()) {
            suggestionPopup.setVisible(false);
            return;
        }

        matches.sort(Comparator.comparingInt(a -> Math.abs(a.length() - input.length())));

        suggestionPopup.removeAll();

        for (int i = 0; i < Math.min(3, matches.size()); i++) {
            String match = matches.get(i);
            JMenuItem item = new JMenuItem(match);
            item.addActionListener(e -> {
                textField.setText(match);
                suggestionPopup.setVisible(false);
                textField.requestFocusInWindow();
            });
            suggestionPopup.add(item);
        }

        suggestionPopup.revalidate();
        suggestionPopup.repaint();

        Dimension preferredSize = suggestionPopup.getPreferredSize();
        suggestionPopup.setPopupSize(textField.getWidth(), (int) preferredSize.getHeight());
        
        // only show popup when appropriate
        if (!textField.getText().isEmpty() && !textField.getText().equals("enter food here")) {
            suggestionPopup.show(textField, 0, textField.getHeight());
        } else {
            suggestionPopup.setVisible(false);
        }  
        
    }
    
    public Day addDay() {
       Day x = new Day(food.getNutrients()[0],food.getNutrients()[1],food.getNutrients()[2],food.getNutrients()[3],food.getNutrients()[4],food.getNutrients()[5],food.getNutrients()[6], (Boolean) null);
        return x;
    }

    public ArrayList<Food> getFoods() {
        return foods;
    }

    public void setFoods(ArrayList<Food> foods) {
        this.foods = foods;
    }
}