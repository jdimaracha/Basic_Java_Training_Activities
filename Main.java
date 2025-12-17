package M2_Activity1;

public class Main {
	public static void main(String[] args) {
	     Book book = new Book();
	     House house = new House();
	     Tree tree = new Tree();
	     
	     book.bookname = "Math Book";
	     house.houseaddr = "Makati";
	     tree.treename = "Mango";

	     book.getTitle();
	     house.gethouseaddr();
	     tree.gettreename();
	     	     
		}

}
