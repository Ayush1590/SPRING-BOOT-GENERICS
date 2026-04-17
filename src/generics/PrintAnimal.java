package generics;

import java.io.Serializable;
//This is a boundec type generics class is bounded by animal and serializable
//Since Animal is a class the Animal class should come first but in case of interface order doesnt matter
//This class takes Animal as super class and dog and cat as sub classes and they extend some classes
public class PrintAnimal<T extends Animal & Serializable> {
T data;
public PrintAnimal(T data){
    this.data=data;
}
public void printAnimal(){
    System.out.println(data);
}
    public static void main(String[] args) {
        PrintAnimal<Cat> cat = new PrintAnimal<Cat>(new Cat());
        cat.printAnimal();
        PrintAnimal<Dog> dog=new PrintAnimal<Dog>(new Dog());
        dog.printAnimal();
    }
}
