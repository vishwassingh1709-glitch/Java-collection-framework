import java.util.*;
import java.util.Collections;
class vish{


public static void main( String[] arr){

ArrayList<Integer> list= new ArrayList<>();

list.add(10);
list.add(20);
list.add(30);
list.add(40);
System.out.println("my first list is ->"+list);
Object [] arry= list.toArray();
for ( Object obj : arry){
	System.out.println(obj);
}
	list.add(90);
	
	list.add(30);
	list.add(50);
	list.add(900);
	list.add(9);
	System.out.println( " entire list is" + list);
	Collections.sort(list);
	System.out.println( " accending order" + list);
	list.sort(Collections.reverseOrder());
System.out.println( " decending order" + list);
}
}
