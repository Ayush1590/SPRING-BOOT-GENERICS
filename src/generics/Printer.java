package generics;

public class Printer<T> {
    private T t;
    public Printer(T t){
        this.t=t;

    }
    public void print(){
        System.out.println(t);
    }

    public static void main(String[] args) {
        Printer<Integer> p=new Printer<>(10);
        p.print();
        Printer.printsomething("abc");
        Printer.printsomething(15);
    }
    public static <T> void printsomething(T data){
        System.out.println("data:"+data);
    }
}

