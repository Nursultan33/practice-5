package kz.kaznu.nursultan;

import static kz.kaznu.nursultan.Cat.catsCount;

public class MainApp {

    public static void main(String[] args) {
        Cat[] cats = {
                new Cat("Барсик1", "Черный", 1, 2f),
                new Cat("Барсик2", "Черный", 1, 2f),
                new Cat("Барсик3", "Черный", 1, 2f),
        };
        for (int i = 0; i < cats.length; i++) {
            cats[i].info();
        }
        System.out.println(Cat.catsCount);
//        Cat barsik = new Cat("Барсик", "Белый", 2, 3f);
//        Cat murzik = new Cat("Мурзик", "Рыжий", 3, 5f);



//        System.out.println(barsik.getName());
//        barsik.setName("Олег");
//        System.out.println(barsik.getName());


//        System.out.println(murzik.getName());

//        barsik.meow();
//        barsik.jump();
//        barsik.info();
//        barsik.eat();
//        barsik.info();
//
//        murzik.info();
//        murzik.eat();
//        murzik.jump();
//        murzik.meow();
//        murzik.info();

    }



}
