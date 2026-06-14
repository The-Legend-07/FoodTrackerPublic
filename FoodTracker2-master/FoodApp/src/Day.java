
import java.io.Serializable;
import java.awt.Color;
import java.awt.Dimension;

import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel; 
import javax.swing.JPanel;

public class Day implements Serializable{
    private static final long serialVersionUID = 1L;

	private ArrayList<String> foods;
	private double cal, fat, carbs, sugar, protein, fiber, cholesterol;
	private boolean met;
//	private static int numDays;
	
	public Day() {
		foods = new ArrayList<String>();
//		numDays ++;
	}
	public Day(double cal, double fat, double carbs, double sugar, double protein, double fiber, double cholesterol, boolean met) {
		foods = new ArrayList<String>();
		this.cal = cal;
		this.fat = fat;
		this.carbs = carbs;
		this.sugar = sugar;
		this.protein = protein;
		this.fiber = fiber;
		this.cholesterol = cholesterol;
		this.met = met;
//		numDays++;
	}
	
	public JPanel makePanel(int count) {
		JPanel x = new JPanel();
		x.setLayout(new BoxLayout(x, BoxLayout.Y_AXIS));
		JLabel day = new JLabel("Day " + count);
		
		
		x.add(day);
		x.add(new JLabel("Foods: "));
		x.add(foodText());
		x.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		x.setVisible(true);
		if(met) {
			x.setBorder(BorderFactory.createLineBorder(Color.green));
		}
		return x;
	}
	
	public JPanel foodText() {
		JPanel foods = new JPanel();
		JLabel texts = new JLabel( "<html><div style='text-align:center;'>" +
                "<html>");
		
		for(int i = 0; i<this.foods.size(); i++) {
			
			texts.setText(texts.getText()  + this.foods.get(i) + ", ");
			if((i+1)%2 == 0) {
				texts.setText(texts.getText().substring(0,texts.getText().length()-2) + "<br>");
			}
		}
		texts.setText(texts.getText().substring(0,texts.getText().length()-2));
		foods.add(texts);
		return foods;
	}
	public ArrayList<String> getFoods() {
		return foods;
	}
	public void setFoods(ArrayList<String> foods) {
		this.foods = foods;
	}
	public void addFood(double cal, double fat, double carbs, double sugar, double protein, double fiber, double cholesterol, Food currFood) {
		this.cal += cal;
		this.fat += fat;
		this.carbs += carbs;
		this.sugar += sugar;
		this.protein += protein;
		this.fiber += fiber;
		this.cholesterol += cholesterol;
		foods.add(currFood.getName());
	}
	public void addFood(String temp) {
		foods.add(temp);
	}
	public double getCal() {
		return cal;
	}
	public void setCal(int cal) {
		this.cal = cal;
	}
	public double getProtein() {
		return protein;
	}
	public void setProtein(int protein) {
		this.protein = protein;
	}
	public double getCarbs() {
		return carbs;
	}
	public void setCarbs(int carbs) {
		this.carbs = carbs;
	}
	public boolean isMet() {
		return met;
	}
	public void setMet(boolean met) {
		this.met = met;
	}
	
	public String toString() {
		return "" + cal + " calories :: " + foods.toString();
	}
}
