package spartaclub.running.day01.step2;

// ❌ BAD Code: 남의 주머니(Barista.beans)를 함부로 뒤지는 손님
public class Customer {

    public void order(String menuName, Barista barista) { //파라미터로 처리
        System.out.println("손님: " + menuName + " 주세요.");

        // 이제 손님은 원두가 몇 개인지, 어떻게 만드는지 알 필요가 없음
        // 그냥 "만들어줘"라고 요청(Message)만 보냄.
        Coffee coffee = barista.makeCoffee(menuName);

        if(coffee != null){
            System.out.println("손님: 와! " + coffee + "나왔다.");
        } else {
            System.out.println("손님: ㅠㅠ");
        }
    }
}
