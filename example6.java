package streams;

import java.util.ArrayList;

public class example6 {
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

long count=al.stream().filter(s ->s.length()==5).count();
System.out.println(count);
	}

}


