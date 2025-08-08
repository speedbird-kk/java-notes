package revision; // packages act as folders of classes
// avoid name conflicts by having two classes with the same name in different packages
// classes in revision package accessible via revision.Sample or by import revision.Sample

public class OopBasics { // accessible from anywhere

	public static void main(String[] args) {
		Sample sample1 = new Sample(1, 3, 5);
		sample1.setA(0);
		
		Sample.zero = 1; // changing static variable affects it for all instances of Sample
		
		Sample.square(2); // static method called without initialising an object
		
		Dog myDog = new Dog("max"); // constructor calling constructor of superclass Animal
		myDog.eat(); // inherited method from superclass Animal
		
		// Person resident = new Person(); --> NOT POSSIBLE because Person is abstract class
		Person[] residents = new Person[2]; // but array container of references can be created
		residents[0] = new Child(); // then new instance of Child can be put into residents
		residents[0].move(); // and its methods called
		
		Product.sell(); // static method called on interface without initialising any object
		
		PriceChecker checker = new PriceChecker(); // instance of PriceChecker class
		
		try { // exception handling with try, catch for customised exception InvalidPriceException extends Exception
			checker.checkPrice(-1);
		} catch (InvalidPriceException e) {
			System.out.println("Caught exception: " + e.getMessage());
		}
	}
}


class Sample {
	// Encapsulation
	private int a; // private is accessible only inside the class
	private int b;
	private int c;
	private double x;
	private double y;
	
	long n; // by default accessible only within package
	
	protected void eat() {
		// used for inheritance, accessible within subclass including other packages
		System.out.println("Eating...");
	}
	
	public void setA(int a) { // setter method
		this.a = a;
	}
	
	public int getA() { // getter method
		return this.a;
	}
	
	// Constructor (same name as class with no return type, called automatically when object created)
	public Sample(int a, int b, int c) {
		this.a = a;
		this.b = b;
		this.c = c;
	}
	
	// Overload of constructor
	public Sample(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	// Constructor chaining
	public Sample(int a) {
		this(a, 0, 0); // calls another constructor in the same class
	}
	
	// Polymorphism through method overloading (same name methods)
	int add(int a, int b) {
		return a + b;
	}
	
	double add(double x, double y) {
		return x + y;
	}
	
	int add(int a, int b, int c) {
		return a + b + c;
	}
	
	// Keyword static means belonging to the class, not to instances of the class
	static int zero; // static variable is shared by all instances of a class, it is not duplicated per object
	
	static int square(int n) { // static methods can be called without creating an object
		return n * n;
	}
	
	static { // Static initialisation of variables
		// Runs once when the class is loaded
		zero = 0;
	}
}

class Animal { // superclass (parent class being inherited from)
	String name;
	
	Animal(String name) { // Constructor
		this.name = name;
	}
	
	void eat() {
		System.out.println("animal is eating");
	}
	
	void sound() {
		System.out.println("animal makes some sound");
	}
}

class Dog extends Animal { // subclass (child class inherited from parent class)
	// inherits all public and protected members but NOT private members of the superclass
	// if it is in the same package, it also inherits unspecified default members
	Dog() {
		super("no name"); // no argument overloaded constructor needed for DogPoop class
	}
	
	Dog(String name) {
		super(name); // calling constructor of superclass
	}
	
	void bark() { // new methods can be added by subclass
		System.out.println("dog is barking");
	}
	
	int legs = 4; // and new field variables
	
	@Override
	void sound() { // methods can be overridden
		super.sound(); // can call method of the superclass (will print "animal makes some sound")
		System.out.println("Woof");
	}
	
	final void sleep() { // final methods cannot be overridden
		System.out.println("Dog is sleeping");
	}
}

// class Cat extends Animal, Sample { } --> THIS IS NOT POSSIBLE, cannot inherit multiple classes
final class DogPoop extends Dog { // Animal --> Dog --> DogPoop, this is allowed
	// DogPoop class implicitly calls default constructor super() since it has no defined constructor
	// so it uses no argument Dog()
	
	final boolean isPickedUp = true; // cannot reassign value to this variable
	
	// @Override void sleep() {} --> NOT POSSIBLE because sleep is final method
}

// class SmallPoop extends DogPoop {} --> NOT POSSIBLE because DogPoop is final class


abstract class Person { // abstract classes cannot be instantiated
	abstract void move(); // abstract methods MUST be implemented by subclasses
	
	void eat() { // concrete method
		System.out.println("mmm");
	}
	
	// meant to be inherited by subclasses
	// abstract classes work as blueprint defining common structure across classes
	// it can have fields, subclasses can only extend ONE abstract class
}

class Child extends Person {
	@Override
	void move() { // must implement abstract method in superclass Person
		System.out.println("child moves a lot");
	}
}

interface Furniture { // interfaces are completely abstract types
	String location = "Storage"; // fields are implicitly public static final even if not written
	
	void setUp(); // declared methods unimplemented are implicitly public abstract even if not written
}

interface Product {
	// Product () { } --> NOT POSSIBLE because interfaces cannot have constructors
	
	void pricing(); // declares methods
	
	// interfaces can implement only default or static methods
	default void shelf() { // interfaces can provide a default implementation (only possible in interfaces)
		System.out.println("Shelving product...");
	}
	
	static void sell() { // method belonging to the interface itself
		System.out.println("The product is sold!");
	}
}

//Interfaces can extend other interfaces
interface heavyFurniture extends Furniture, Product { // unlike classes, multiple inheritance is possible
	// heavyFurniture inherits setUp() from Furniture, pricing() from Product
	// class implementing heavyFurniture must implement setUp(), pricing() as well
}

class Desk implements Furniture, Product { // Allowed to implement multiple interfaces at once
	public void setUp() { // must implement all methods that were declared in the interfaces
		System.out.println("Setting up the desk");
	}
	
	public void pricing() { // must implement all methods that were declared in the interfaces
		System.out.println("Setting the price of the desk");
	}
	
	@Override // OPTIONAL override of a default method is possible
	public void shelf() {
		System.out.println("The desk is shelved!");
	}
}

// Custom exception handling by extending the Exception class
class InvalidPriceException extends Exception {
	public static final long serialVersionUID = 1L; // Exception implements Serializable for version compatibility
	
	public InvalidPriceException(String message) {
		super(message); // pass the message to superclass (Exception)
	}
}

class PriceChecker {
	public void checkPrice(int price) throws InvalidPriceException {
		if (price < 0) {
			throw new InvalidPriceException(price + " is an invalid price");
		} else {
			System.out.println("Price validated");
		}
	}
}

/*
 * Abstract class:
 * - Can have both abstract and concrete methods
 * - Can have constructors
 * - Can have state (fields that are not static/final)
 * - Can extend only one class
 */

/* 
 * Interface:
 * - Cannot have constructors
 * - All fields are public static final
 * - Methods are abstract by default, can have default and static methods
 * - Can implement multiple interfaces
 */