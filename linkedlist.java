import java.util.*;
import java.util.Collections;
class vish{
public static void main( String[] arr){
List<Integer> list= new LinkedList<>();

list.add(10);
list.add(20);
list.add(30);
list.add(40);
System.out.println("my first list is ->"+list);
List< Integer> list1 = new LinkedList<>();
list1.add(50);
list1.add(60);
list1.add(70);
System.out.println("the indexOf 30 is"+list.indexOf(30));
System.out.println(" my second list is ->"+list1);
list.addAll(list1);
System.out.println("my total list is ->"+list);
list.removeAll(list1);
System.out.println("my remove list is ->"+list);
System.out.println("my size of list is ->"+list.size());
System.out.println("my remove list is ->"+list1.size());
Iterator<Integer>iterator = list.iterator();
while (iterator.hasNext()){
	System.out.println( " element->" + iterator.next());

}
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
