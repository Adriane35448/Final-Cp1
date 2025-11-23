
public class StringMethodsExample {

	public static void main(String[] args) {
		
		String text = " Hello World! ";
		
		int length = text.length();
		
		String upper = text.toUpperCase();
		
		String lower = text.toLowerCase();
		
		String stripped = text.strip();
		
		int index = text.indexOf("World");
		
		String replaced = text.replace("World", "Java");
		
		String[]splitText = text.split("");
		
		String joined = String.join("-", splitText);
		
		
		System.out.println("Length: " +length);
		System.out.println("Upper: " +upper);
		System.out.println("Lower: " +lower);
		System.out.println("Stripped: " +stripped);
		System.out.println("Index of 'World' : " +index);
		System.out.println("Replaced: " +replaced);
		System.out.println("Joined: " +joined);

	}

}
