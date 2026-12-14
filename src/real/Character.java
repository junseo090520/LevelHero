package real;
import java.util.Random;
import java.util.Scanner;

abstract public class Character {
    Scanner scan = new Scanner(System.in);
    Random random = new Random();
    String name;
    int atk;
    int maxhp;
    int hp;
    int def;
    int lv;
    abstract int Attack();
    void Info(){
        System.out.printf("%-7s 레벨 : %-5s 공격력 : %-5s 체력 : %-3s/%-5d 방어력 : %-5s\n",name,lv,atk,hp,maxhp,def);
    }
}
class Player extends Character{
    int gold;
    int lvUp=0;
    int cnt;
    Player(String name){
        this.name=name;
        this.atk=10;
        this.hp=100;
        this.maxhp=hp;
        this.def=5;
        this.lv=1;
        this.gold=10;
        cnt=0;
    }
    void Info() {
        System.out.printf("%-7s 레벨 : %-5s 공격력 : %-5s 체력 : %-3s/%-5d 방어력 : %-5s 골드 : %-4d\n",name,lv,atk,hp,maxhp,def,gold);
    }
    int Attack(Inventory i, Map m, Player p){
        System.out.println("기본 공격(1)\t강한 공격(2)\t궁극기(3)"+"[ "+cnt+" / 5 ]  도망가기(4)\n아이템 사용(5)");
        System.out.print("선택 : ");
        int attack = scan.nextInt();
        switch (attack) {
            case 1:
                if (cnt != 5)
                    cnt++;
                return this.atk;
            case 2:
                hp -= 5;
                if (cnt != 5)
                    cnt++;
                return this.atk + 7;
            case 3:
                if(cnt==5) {
                    System.out.println("궁극기 사용");
                    cnt=0;
                    return atk * 2;
                }
                else{
                    System.out.println("공격횟수가 부족합니다.");
                    return -1;
                }
            case 4 :
                hp-=30;
                if(hp<=0){
                    System.out.println("죽었습니다.");
                    System.exit(0);
                }
                return 0;
            case 5 :
                i.ItemUse(p,m);
                return -1;
            default: return 0;
        }
    }

    @Override
    int Attack() {
        System.out.println("기본 공격(1)\t강한 공격(2)\t궁극기(3)"+"[ "+cnt+" / 5 ]");
        System.out.print("선택 : ");
        int attack = scan.nextInt();
        switch (attack) {
            case 1:
                if (cnt != 5)
                    cnt++;
                return this.atk;
            case 2:
                hp -= 5;
                if (cnt != 5)
                    cnt++;
                return this.atk + 7;
            case 3:
                if(cnt==5) {
                    System.out.println("궁극기 사용");
                    cnt=0;
                    return atk * 2;
                }
                else{
                    System.out.println("공격횟수가 부족합니다.");
                    return -1;
                }
            default: return 0;
        }
    }
}
class Monster extends Character{
    String RandomName[] = new String[]{"슬라임","고블린","늑대","해골병사","좀비","박쥐","들개","거미","도마뱀"};
    int RandomNameInt = random.nextInt(9);
    Monster(int lv){
        this.name=RandomName[RandomNameInt];
        this.lv= random.nextInt(lv)+1;
        this.hp= random.nextInt(lv*30)+40;
        this.maxhp=this.hp;
        this.atk= random.nextInt(lv*5)+10;
        this.def= random.nextInt(3*lv)+1;
    }
    int Attack(){
        return this.atk;
    }
}
class Boss extends Character{
    Boss(){
        this.name="Boss";
        this.atk=40;
        this.maxhp=500;
        this.hp=maxhp;
        this.lv=10;
        this.def=10;
    }
    int Attack(){
        if(maxhp<100)return this.atk*2;
        return this.atk;
    }
}