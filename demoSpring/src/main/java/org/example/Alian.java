package org.example;


public class  Alian {
    private laptop laptop;
    private jagan comp;
    private int age;

    public jagan getComp() {
        comp.compile();
        return comp;
    }

    public void setComp(jagan comp) {
        this.comp = comp;
    }

    public laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(laptop laptop) {
        this.laptop = laptop;
    }

    public Alian(int age) {
        this.age = age;
        System.out.println(age);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void coad(){

        System.out.println("Sujit swain");

    }
}
