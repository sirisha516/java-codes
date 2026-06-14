package streams;

import java.util.ArrayList;

public class example12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer>al=new ArrayList<Integer>();
		al.add(100);
		al.add(50);
		al.add(150);
		al.add(25);
		al.add(75);
		al.add(125);
		al.add(175);
		al.add(1);
		al.add(5);
		al.add(889);
		System.out.println(al);
		System.out.println("--------------------");
		al.stream().forEach(i->System.out.println(i));
		System.out.println("--------------------");
		al.stream().forEach(System.out::println);
	}

}
