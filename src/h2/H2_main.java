package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SimpleList myList = new SimpleList();
		
		myList.append(12);
		myList.append(45);
		myList.append(66);
		myList.append(12);
		myList.append(45);
		myList.append(60);
		
		System.out.println("Initial: " + myList.toString());
		
		
		myList.insertAfter(45, 4);
		System.out.println("After insertAfter(45, 4): " + myList.toString());
		
		
		System.out.println("findFirst(45): " + myList.findFirst(45).value);
		
		myList.delete(45);
		System.out.println("After delete(45): " + myList.toString());
		
		
		System.out.println("First: " + myList.getFirst().value);
		System.out.println("Last: " + myList.getLast().value);
	}

}
