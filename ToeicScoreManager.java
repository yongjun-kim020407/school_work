import java.util.*;
public class ToeicScoreManager{
    public static void main(String[] args){
        //학생 이름과 토익 점수를 저장할 해시맵 생성(성적들은 Vectro에 저장)
        HashMap<String , Vector<Integer>> map = new HashMap<String, Vector<Integer>>();
        Scanner scanner = new Scanner(System.in);

        //해시맵에 4명의 학생을 저장, 성적이 저장되는 벡터는 비어있는 상태
        map.put("조은원", new Vector<Integer>()); // 비어있는 Vector 객체를 생성하여 해시맵의 값으로 저장
        map.put("안호영", new Vector<Integer>());
        map.put("김용준", new Vector<Integer>());
        map.put("김수빈", new Vector<Integer>());

        System.out.println("등록된 학생: 조은원, 안호영, 김용준, 김수빈");
        while(true){
            System.out.println("이름과 점수들: ");
            String line = scanner.nextLine(); // 한 라인 입력 ex 김용준 800
            if(line.equals("그만"))
                break;
            String[] tokens = line.split(" "); //라인을 공백으로 분리 
            String name = tokens[0]; //첫번째 토큰은 이름
            Vector<Integer> v = map.get(name); // 해시맵에서 name의 키를 가진 벡터 읽기
            if(v == null){ //이름이 없는경우
                System.out.println(name + "은 없는 이름입니다.");
                continue;    
            }
            //이름이 해시맵에 있는 경우 백터 v에 점수 삽입 
            for(int i = 0; i<tokens.length -1; i++){
                v.add(Integer.parseInt(tokens[i+1]));
            }
            
        }
        while(true){ // 그만이 입력될 떄 까지 이름으로 검색
            System.out.print("검색할 이름: ");
            String name = scanner.next();
            if(name.equals("그만"))
                break;
            Vector<Integer> v = map.get(name); //Vector<Integer> v = new Vector<>(); 와 동일
            if(v == null){
                System.out.println(name + "은 없는 학생입니다.");
                continue;
            }
            if(v.size()== 0){
                System.out.println(name +"은 토익 점수가 없습니다.");
                continue;
            }
            for(int score : v) // for(int i = 0; i<v.size() ; i++)int score = v.get(i)와 동일
                System.out.print(score + " ");
            System.out.println();
        }
        scanner.close();
        
    }
}