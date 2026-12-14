package real;
import java.util.Scanner;
public class Map {
    Scanner scan = new Scanner(System.in);
    String map[]  = new String [225];
    Map(){
        for(int i=0; i<map.length; i++) {
            map[i] = "🟩";
        }
        map[0] = "😊";
        map[224] = "🦹‍♂️";
    }
    void MapInfo(){
        for(int i=1; i<=map.length; i++) {
            System.out.print(" "+map[i-1]);
            if(i%15==0) System.out.println();
        }
    }
    void Move(){
        int cnt = 0;
        while(true){
            if(map[cnt].equals("😊"))break;
            cnt++;
        }
        while (true) {
            System.out.print("움직일 방향을 선택하세요. (wasd) -> ");
            char wasd = scan.next().charAt(0);
            if ((wasd !='w') && (wasd != 'a') && (wasd != 's') && (wasd != 'd')) {
                System.out.println("잘못된 입력입니다. ");
                continue;
            }
            try {
                switch (wasd) {
                    case 'w':
                        map[cnt - 15] = "😊";
                        map[cnt] = "🟩";
                        break;
                    case 'a':
                        map[cnt - 1] = "😊";
                        map[cnt] = "🟩";
                        break;
                    case 's':
                        map[cnt + 15] = "😊";
                        map[cnt] = "🟩";
                        break;
                    case 'd':
                        map[cnt + 1] = "😊";
                        map[cnt] = "🟩";
                }
            }catch (IndexOutOfBoundsException e){
                MapInfo();
                System.out.println("정상적인 맵 범위를 벗어났습니다.");
                continue;
            }
            break;
        }
    }
}