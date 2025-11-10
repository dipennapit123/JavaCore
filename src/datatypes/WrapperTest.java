package datatypes;

public class WrapperTest {
	/*
	 * ----------------Wrapper Classes/Type-----------------
	 * # Every primitive data type has their respective class is Known as wrapper class
	 * 
	 * Primitive  Wrapper class
	 * ---------  --------------
	 * byte			Byte
	 * short		Short
	 * int			Integer
	 * long			float
	 * float		Float
	 * double		Double
	 * char			Character
	 * boolean		Boolean
	 */
	
	public static void main(String[] args) {
		int k=3434;
		
		
		//Autoboxing : primitive  => wrapper
		int a=50000;
		Integer b=a;//auto boxing
		
		//Auto Unboxing;wrapper=>primitive
		
		Double m=3456600.3454543;
		double n=m;//auto-unboxing
		
	}

}
