public class genrics2 {
    public static void main(String[] args) {
        //System.out.println("hello");
        pairBox<Integer , String> box = new pairBox<>() ;
        box.value1 = 20 ;
        box.value2 = "hello sahil" ;
        System.out.println(box.value1);
        System.out.println(box.value2);
    }
}
//genrics class contain sting and integer.
class pairBox <T , U>{
    T value1 ;
    U value2 ;
}
