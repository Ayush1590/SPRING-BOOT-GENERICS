package generics;

import java.util.ArrayList;
import java.util.List;
//wildcard to send any kind of object , and primitive tytpes only T also works
//    public <T extends Animal>void printList(List<T> list){
//        System.out.println("List"+ list);
//    }
public class PritnWildcard {

    public void printList(List<? extends Animal> list){
        System.out.println("List"+ list);
    }

    public static void main(String[] args) {
        PritnWildcard pr = new PritnWildcard();
        List<Cat> l=new ArrayList<>();
        l.add(new Cat());
        l.add(new Cat());
        l.add(new Cat());
        pr.printList(l);
    }
}
