package streams;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.List;
public class example4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>al=new ArrayList<String>();
		al.add("sachin");
		al.add("dhoni");
		al.add("rohith");
		al.add("virat");
		al.add("bumrah");
		System.out.println(al);
		System.out.println("--------------------");
		List<String>res=al.stream().map(s ->s.toUpperCase()).collect(Collectors.toList());
		System.out.println(res);
	}

}
