package datatypes;

import java.math.BigInteger;

public class BigNumbers {
	/*
	 * a.BigInteger
	 * b.BigDecimal
	 * 
	 */
	public static void main(String[] args) {
		System.out.println(Long.MAX_VALUE);
		System.out.println(Long.MAX_VALUE+10);
		
		BigInteger a=BigInteger.valueOf(Long.MAX_VALUE);
		BigInteger b=BigInteger.valueOf(10);
		
		BigInteger c=a.add(b);
		System.out.println(c);
			
		
	}

}
