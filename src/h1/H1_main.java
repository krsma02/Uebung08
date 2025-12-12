package h1;

public class H1_main {

	public static void main(String[] args) {
		Bruch b1 = new Bruch(4, 8);
		Bruch b2 = new Bruch(1, 2);
		Bruch b3 = new Bruch(3, 4);

		System.out.println("b1: " + b1.zaehler + "/" + b1.nenner);
		System.out.println("b2: " + b2.zaehler + "/" + b2.nenner);
		System.out.println("b3: " + b3.zaehler + "/" + b3.nenner);

		b1.shorten();
		System.out.println("b1 gekürzt: " + b1.zaehler + "/" + b1.nenner);

		System.out.println("b1 hat gleichen Wert wie b2? " + b1.hasSameValueAs(b2));
		System.out.println("b2 hat gleichen Wert wie b3? " + b2.hasSameValueAs(b3));
	}

}
