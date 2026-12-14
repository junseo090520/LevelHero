package real;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
public class RealGameMain {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random random = new Random();
        Map map = new Map();
        int Random;
        FileWriter file;

        String name;
        int start;

        int SavedLv=0, SavedLvUp=0, SavedAtk=0, SavedHp=0, SavedMaxHp=0, SavedDef=0, SavedGold=0, SavedLocation=0, SavedDay=0;
        String SavedInventory[] = new String[10];

        int day=0;
        while(true) {
            System.out.println("새로 시작하기(1)      불러오기(2)");
            start = scan.nextInt();

            if (start == 1) {
                try {
                    file = new FileWriter("save.txt");
                }catch (IOException e){
                    System.out.println("파일 만들기 실패");
                }
                System.out.print("사용자의 이름을 입력하십시오 -> ");
                name = scan.next();
                break;
            } else if (start == 2) {
                try {
                    BufferedReader br = new BufferedReader(new FileReader("save.txt"));
                    name = br.readLine();
                    if(null==name){
                        System.out.println("저장된 데이터가 없습니다.");
                        continue;
                    }
                    SavedLv = Integer.parseInt(br.readLine());
                    SavedLvUp = Integer.parseInt(br.readLine());
                    SavedAtk = Integer.parseInt(br.readLine());
                    SavedHp = Integer.parseInt(br.readLine());
                    SavedMaxHp = Integer.parseInt(br.readLine());
                    SavedDef = Integer.parseInt(br.readLine());
                    SavedGold = Integer.parseInt(br.readLine());
                    SavedDay = Integer.parseInt(br.readLine());
                    SavedLocation = Integer.parseInt(br.readLine());
                    int i=0;
                    while(true){
                        SavedInventory[i] = br.readLine();
                        i++;
                        if(null==(br.readLine()))break;
                    }
                    br.close();

                } catch (IOException e) {
                    name="";
                    System.out.println("저장 파일이 없습니다.");
                }
                break;
            }
        }
        Player p = new Player(name);
        Inventory inventory = new Inventory();
        if(start==2){
            p.lv=SavedLv;
            p.lvUp=SavedLvUp;
            p.atk=SavedAtk;
            p.hp=SavedHp;
            p.maxhp=SavedMaxHp;
            p.def=SavedDef;
            p.gold=SavedGold;
            day=SavedDay;
            map.map[SavedLocation]="😊";
            map.map[0]="🟩";
            int i=0;
            while(true){
                inventory.Inventory.add(SavedInventory[i]);
                i++;
                if(SavedInventory[i]==null)break;
            }
        }
        while (true) {
            p.Info();
            map.MapInfo();
            System.out.println("\n이동(1)\t\t\t\t휴식(2)\n인벤토리 열기(3)\t\t설명(4)\n저장(5)\t\t\t\t나가기(6)");
            System.out.print("선택 : ");
            switch (scan.next()){
                case "1" :
                    //공격
                    map.Move();
                    day++;
                    Random=random.nextInt(100)+1;
                    if(map.map[224].equals("😊")){
                        Boss boss = new Boss();
                        Fight f = new Fight(p,boss,day);
                    }
                    if(Random<=50){
                        Monster m = new Monster(p.lv);
                        Fight f = new Fight(p,m,inventory,map);
                    }
                    //상점
                    else if(Random<=70){
                        System.out.println("보부상을 발견했습니다.");
                        inventory.ItemBuy(p);
                    }
                    break;
                case "2" :
                    //회복
                    if(p.hp+20<=p.maxhp)
                        p.hp+=20;
                    else
                        p.hp=p.maxhp;
                    System.out.println("체력 20를 회복했습니다.");
                    break;
                case "3" :
                    inventory.InvenInfo();
                    System.out.println("아이템 사용(1)\t\t\t인벤토리 닫기(2)");
                    System.out.print("선택 : ");
                    if(scan.nextInt()==1){
                        inventory.ItemUse(p,map);
                    }
                    break;
                case "4" :
                    Info info = new Info();
                    info.info();
                    break;
                case "5" :
                    try {
                        file = new FileWriter("save.txt");
                        file.write(p.name + "\n");
                        file.write(p.lv + "\n");
                        file.write(p.lvUp + "\n");
                        file.write(p.atk + "\n");
                        file.write(p.hp + "\n");
                        file.write(p.maxhp + "\n");
                        file.write(p.def + "\n");
                        file.write(p.gold + "\n");
                        file.write(day + "\n");
                        int cnt = 0;
                        while(true){
                            if(map.map[cnt].equals("😊"))break;
                            cnt++;
                        }
                        file.write(cnt + "\n");
                        for(int i=0; i<inventory.Inventory.size(); i++) {
                            file.write(inventory.Inventory.get(i) + "\n");
                        }
                        file.close();
                    }catch (IOException e){
                        System.out.println("저장 실패");
                    }
                    break;
                case "6" :
                    System.exit(0);
                default:
                    System.out.println("다시 입력하십시오");
            }
        }
    }
}