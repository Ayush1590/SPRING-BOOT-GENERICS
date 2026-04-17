package generics;

import java.io.Serializable;

public class Cat extends Animal implements Serializable {
    @Override
    public void eat(){
        System.out.println("cat eat");
    }
    @Override
    public String toString() {
        return "Cat{}";
    }
}
