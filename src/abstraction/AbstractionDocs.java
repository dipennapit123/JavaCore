package abstraction;

public class AbstractionDocs {
	/*
	 * ---------------------- Abstraction -------------------
	 * process of hiding implementation details in the program.
	 * to achieve abstraction:
	 * 	a.Abstract class:
	 * 		class which contains abstract methods(unimplemented method) and non-abstract-methods
	 * 	Abstract method:
	 * 		->method which does not have body/implementation.
	 * 
	 * 			e.g.
	 * 				abstract void print();
	 * 				abstract int getArea(int l,int b);
	 * every abstract method must have at least one child class and child class must override abstract methods
	 * we cant create object of abstract class.
	 * level of abstraction 0-100%
	 * 
	 * 	#syntax:
	 * 		abstract class class-name{
	 * 			//abstract methods
	 * 				abstratc void sms()
	 * 			//non-abstract method
	 * 			void getArea(){
	 * 
	 * 			}
	 * 	b. Interface:
	 * 
	 * same as class which contains public abstract methods and public static final variables only.
	 * every interface must have at least one implementation class and impl. class must override abstract methods.
	 * we cant create object of interface.
	 * 100% abstraction
	 * interface which contains only one abstract method is known as functional interface.
	 * we can inherit multiple interfaces at a time i.e multiple inheritance exist in java with interface.
	 * 
	 * class->class=>extends/inheritance
	 * interface->interface=>extends/inheritance
	 * class->interface=>implements
	 * 
	 * syntax:
	 * 		interface interface_name{
	 * 			//public abstract methods
	 * 			
	 * 			//public static final variable//constants.
	 * 			}
	 */

}
