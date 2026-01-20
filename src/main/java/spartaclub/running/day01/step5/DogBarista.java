package spartaclub.running.day01.step5;

public class DogBarista implements CoffeeMaker {


    @Override
    public Coffee makeCoffee(String menuName) {
        System.out.println("멍멍이 바리스타 처음보냐?");
        System.out.println("왈왈 짖으며 %s 커피 만드는 중".formatted(menuName));
        return new Coffee(menuName);
    }
}
