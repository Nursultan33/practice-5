package kz.kaznu.nursultan;

public class Cat {

    public static int catsCount = 0;

    private String name;
    private String colour;
    private int age;
    private float weight;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public Cat(String name, String colour, int age, float weight) {
         this.name = name;
         this.colour = colour;
         this.age = age;
         this.weight = weight;
         catsCount++;
    }

    public void meow() {
        System.out.println(name + " мяукнул");
    }

    public void eat() {
        System.out.println(name + " покушал");
        weight += 0.01f;
    }

    public void jump() {
        System.out.println(name + " прыгнул");
    }

    public void info() {
        System.out.println(name + " " + colour + " " + age + " " + weight);
    }

}
