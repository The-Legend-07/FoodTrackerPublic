import java.util.Arrays;

public class Food {
	private String name;
	private double[] nutrients;
	public Food(String name, double[] nutrients) {
		this.name = name;
		this.nutrients = nutrients;
	}
	
	public void adjustFood(int weight) {
		for(int i = 0; i<nutrients.length; i++) {
			nutrients[i] = nutrients[i] * (weight/100);
			System.out.println(nutrients[i]);
		}
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double[] getNutrients() {
		return nutrients;
	}
	public void setNutrients(double[] nutrients) {
		this.nutrients = nutrients;
	}
	public String toString() {
		return name + Arrays.toString(nutrients);
	}
}
