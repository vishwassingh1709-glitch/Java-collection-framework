import java.util.*;

class vish{


public static void main( String[] arr){

ArrayList<Integer> list= new ArrayList<>();

list.add(10);
list.add(20);
list.add(30);
list.add(40);
System.out.println("my first list is ->"+list);
ArrayList< Integer> list1 = new ArrayList<>();
list1.add(50);
list1.add(60);
list1.add(70);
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
}
}


