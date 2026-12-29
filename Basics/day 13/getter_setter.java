package oops;

class Mobile{
	private String brand;
	private String model;
	private double price;
	
	public void setBrand(String brand) {
		this.brand = brand;
	
	}
	public String getBrand() {
		return brand;
		
	}
	public void setModel(String model) {
		this.model = model;
	
	}
	public String getModel() {
		return model;
	}
		
}
public class getter_setter {

	public static void main(String[] args) {
		Mobile s = new Mobile();
		s.setBrand("samsung");
		s.setModel("s23ultra");
		System.out.println("brand:"+s.getBrand());
		System.out.println("Model:"+s.getModel());	
	}
}