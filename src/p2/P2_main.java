package p2;

public class P2_main {
	
	public static String shortenToLowerCase(String input, int shortenBy) {
		String text = input.substring(input.length() - shortenBy);
		String inputUpdate = input.replace(text, "").toLowerCase();
		return inputUpdate;
			}
	
	public static void main(String[] args) {
		System.out.println(shortenToLowerCase("RindfLeischetikETTierung", 13));

	}

}
