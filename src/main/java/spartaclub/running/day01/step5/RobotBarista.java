package spartaclub.running.day01.step5;

public class RobotBarista implements CoffeeMaker {
    private int electricity = 100; // 로봇은 원두 대신 전기를 쓴다고 가정

    @Override //계약을 위반했는지 한번에 알 수 있음
    public Coffee makeCoffee(String menuName) {
        if (electricity >= 10) {
            electricity -= 10;
            System.out.println("🤖 로봇: 삐리릭. 고압 추출 모드 가동. (전기 -10)");
            return new Coffee(menuName);
        } else {
            System.out.println("🤖 로봇: 배터리... 부족... 시스템... 종료...");
            return null;
        }
    }
}
