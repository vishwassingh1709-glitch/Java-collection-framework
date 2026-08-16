import java.util.*;

class vish{
public static void main( String[] arr){
Stack<Integer> st= new Stack<>();
st.push(10);
st.push(20);
st.push(30);
st.push(40);
System.out.println(st);
st.pop();
System.out.println(st);
System.out.println(st.peek());
System.out.println(st.search(10));
st.clear();
System.out.println(st);
System.out.println(st.empty());

}
}