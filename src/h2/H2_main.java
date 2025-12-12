package h2;

public class H2_main {

	public static void main(String[] args) {
		SimpleList myList = new SimpleList();
		myList.append(12);
		myList.append(45);
		myList.append(66);
		myList.append(12);
		myList.append(45);
		myList.append(60);

		System.out.println("Liste nach append:");
		printList(myList);

		// insertAfter(45, 4)
		myList.insertAfter(45, 4);
		System.out.println("\nListe nach insertAfter(45, 4):");
		printList(myList);

		// findFirst(45)
		Node first45 = myList.findFirst(45);
		System.out.println("\nErster Knoten mit Wert 45: " + first45.value);

		// delete(45)
		myList.delete(45);
		System.out.println("\nListe nach delete(45):");
		printList(myList);
	}

	public static void printList(SimpleList list) {
		Node current = list.getFirst();
		while (current != null) {
			System.out.print(current.value + " -> ");
			current = current.next;
		}
		System.out.println("null");
	}

}
