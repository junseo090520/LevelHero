package real;

import java.util.Vector;
import java.util.Scanner;
public class Inventory {
    Scanner scan = new Scanner(System.in);
    Vector<String> Inventory = new Vector<>(10);

    void InvenInfo(){
        System.out.println("<<<<< 인벤토리 >>>>>");
        for(int i=0; i<Inventory.size(); i++){
            System.out.println((i+1)+". "+Inventory.get(i));
        }
        System.out.println("<<<<<<<<<@>>>>>>>>>");
    }
    void ItemBuy(Player p){
        while(true) {
            System.out.println("판매목록 \n1.  20 최대체력 증가 아이템  (20골드)  \n2.  20 체력회복 포션  (10골드) " +
                    "\n3.  2 방어력 증가 포션  (15골드) \n4.  5 공격력 증가 포션  (15골드) \n5.  어디로든 문  (25골드)\n");
            System.out.println("구매하기(1)\t\t\t나가기(2)");
            System.out.print("선택 : ");
            String BuyChoice = scan.next();
            if (BuyChoice.equals("1")) {
                System.out.println("몇 번째 아이템을 몇 개 구매하시겠습니까?");
                System.out.print("번째 : ");
                int index = scan.nextInt();
                System.out.print("갯수 : ");
                int Number = scan.nextInt();
                switch (index) {
                    case 1:
                        if (20 * Number > p.gold) System.out.println("골드가 부족합니다.");
                        else
                            for (int i = 0; i < Number; i++) {
                                Inventory.add("최대체력 증가 포션");
                                p.gold-=20;
                            }
                        break;
                    case 2:
                        if (10 * Number > p.gold) System.out.println("골드가 부족합니다.");
                        else
                            for (int i = 0; i < Number; i++) {
                                Inventory.add("체력회복 포션");
                                p.gold-=10;
                            }
                        break;
                    case 3:
                        if (15 * Number > p.gold) System.out.println("골드가 부족합니다.");
                        else
                            for (int i = 0; i < Number; i++) {
                                Inventory.add("방어력 증가 포션");
                                p.gold-=15;
                            }
                        break;
                    case 4:
                        if (15 * Number > p.gold) System.out.println("골드가 부족합니다.");
                        else
                            for (int i = 0; i < Number; i++) {
                                Inventory.add("공격력 증가 포션");
                                p.gold-=15;
                            }
                        break;
                    case 5:
                        if (25 * Number > p.gold) System.out.println("골드가 부족합니다.");
                        else
                            for (int i = 0; i < Number; i++) {
                                Inventory.add("어디로든 문");
                                p.gold-=25;
                            }
                        break;
                }
                System.out.println("재구매(1)\t\t\t나가기(2)");
                if(scan.next().equals("2"))break;
                else continue;
            }
            if(BuyChoice.equals("2")) break;
        }
    }
    void ItemUse(Player p,Map map){
        while(true) {
            InvenInfo();
            System.out.print("몇 번 째 아이템을 사용하시겠습니까? : ");
            int itemNumber = scan.nextInt();
            itemNumber -= 1;
            try{
                Inventory.get(itemNumber);
            }catch (IndexOutOfBoundsException e){
                System.out.println("잘못된 값입니다.");
                break;
            }
            if (Inventory.get(itemNumber).equals("최대체력 증가 포션")) {
                p.maxhp += 20;
                Inventory.remove(itemNumber);
            } else if (Inventory.get(itemNumber).equals("체력회복 포션")) {
                if ((p.hp + 20) <= p.maxhp) {
                    p.hp += 20;
                } else
                    p.hp = p.maxhp;
                Inventory.remove(itemNumber);
            } else if (Inventory.get(itemNumber).equals("방어력 증가 포션")) {
                p.def += 2;
                Inventory.remove(itemNumber);
            } else if (Inventory.get(itemNumber).equals("공격력 증가 포션")) {
                p.atk += 5;
                Inventory.remove(itemNumber);
            } else if (Inventory.get(itemNumber).equals("어디로든 문")) {
                System.out.print("몇 번째 칸으로 움직이겠습니까? : ");
                int move = scan.nextInt();
                move -= 1;
                if (move >= 0 && move <= 224) {
                    map.map[move] = "😊";
                    int cnt = 0;
                    while (true) {
                        if (map.map[cnt] != "🟩") cnt++;
                        else break;
                    }
                    map.map[cnt] = "🟩";
                    Inventory.remove(itemNumber);
                } else System.out.println("잘못된 이동입니다.");
            }
            System.out.println("다시 사용하기(1) 나가기(2)");
            if(scan.next().equals("2"))break;
        }
    }
}