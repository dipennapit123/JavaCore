package looping;

public class ForEachTest {
	/*
	 * ------------ forEach loop ------------- # 
	 * use to read data from collection(Array,list,set,map etc)
	 * 
	 * # syntax: for (data_type variable name:collection){ //statements }
	 */
	public static void main(String[] args) {
		// 
		int[] values = { 56, 78, 84, 22, 55, 77, 34, 6, 23, 44 };
		int sum = 0;
		for (int x : values) {
			
			sum += x;

		}
		System.out.println("total sum of values =" + sum);

	}
}
