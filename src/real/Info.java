package real;
public class Info{
    void info(){
        System.out.println("이동 : 이동을 하면 50%확률로 몬스터가 등장합니다.");
        System.out.println("󰎌는 플레이어 위치이고 🦹‍♂️는 보스의 위치입니다.");
        System.out.println("\t이동을 하면 20%확률로 상점이 등장합니다.");

        System.out.println();

        System.out.println("몬스터 : 몬스터를 처치하면 랜덤한 골드를 얻습니다.");
        System.out.println("몬스터와 전투 중 도망가기르 선택할 경우 체력 20이 깎입니다.");
        System.out.println("공격 : ");
        System.out.println("\t기본 공격 : 자신의 공격력에 상대방 방어력을 뺀 값만큼 공격이 들어갑니다");
        System.out.println("\t강한 공격 : 자신의 체력 5를 깎고 기본 공격에 7의 추가 데미지를 넣습니다");
        System.out.println("\t궁극기 : 기본 공격 딜의 2배의 데미지를 넣습니다.");
        System.out.println("방어력 : 공격력을 방어력의 크기만큼 줄여줍니다.");
        System.out.println("레벨업 : 몬스터를 3마리 처치하면 레벨업을 합니다.");
        System.out.println("\t레벨업하면 전체적인 스탯이 상승합니다.");

        System.out.println();

        System.out.println("휴식 : 휴식을 취하면 체력이 20 회복합니다.");

        System.out.println();

        System.out.println("포기하기 : 모든 작업을 중단하고 게임을 종료합니다.");

        System.out.println();

        System.out.println("설명 : 설명을 원한다면 게임내에서 5번을 누르면 다시 이 화면이 뜹니다.");
    }
}