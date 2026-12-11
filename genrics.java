public class genrics {
public static void main(String[] args) {
   // System.out.println("hello : ");
    Box <String> box = new Box<>();
    box.value1 = "Hii sahil" ;
    System.out.println(box.value1);
}
}
// genric class. 
class Box <T> {
    T value1 ; 
}