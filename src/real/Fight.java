package real;

import java.util.Random;
public class Fight {
    Random random = new Random();
    Fight(Player p,Monster m,Inventory i,Map map){
        while(true) {
            p.Info();
            m.Info();
            int att = p.Attack(i,map,p);
            if(att==0){
                System.out.println("도망갑니다.");
                break;
            }
            else if(att==-1){
                continue;
            }
            if(att-m.def>=0)
                m.hp -= att - m.def;
            if(m.Attack()-p.def>=0)
                p.hp -= m.Attack() - p.def;
            if(p.hp<=0){
                System.out.println("플레이어가 죽었습니다");
                System.exit(0);
            }
            else if(m.hp<=0){
                if(m.hp<=0){
                    int randomGold = random.nextInt(m.lv*5)+5;
                    p.gold+= randomGold;
                    System.out.println(m.name+"을 무찔러 "+randomGold+"골드를 얻었습니다");
                    p.lvUp++;
                    if(p.lvUp==3){
                        System.out.println("레벨업!!");
                        p.atk+=5;
                        p.maxhp+=30;
                        p.hp=p.maxhp;
                        p.def+=2;
                        p.lv++;
                        p.gold+=10;
                        p.lvUp=0;
                    }
                }
                break;
            }
        }
    }
    Fight(Player p,Boss boss,int day){
        System.out.println("보스전");
        while(true) {
            p.Info();
            boss.Info();
            int att = p.Attack();
            if(att==-1){
                continue;
            }
            p.hp -= boss.atk - p.def;
            boss.hp -= att - boss.def;
            if(att==0){
                System.out.println("게임 포기");
                System.exit(0);
            }
            else if(p.hp<=0){
                System.out.println("플레이어 사망");
                System.out.println(day+"일간의 여정 끝에 당신은 패배했습니다.");
                System.exit(0);
            }
            else if(boss.hp<=0){
                System.out.println("플레이어 승");
                System.out.println("당신은 "+day+"일 만에 보스를 물리쳤습니다.");
                System.out.println("🎉축하합니다.🎉");
                System.exit(0);
            }
        }
    }
}
