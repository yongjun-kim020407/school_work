import java.util.*;
public class HashMapScoreEx{
    public static void main(String[] args){
        //이름과 점수를 저장할 HashMap 생성
        HashMap<String, Integer> scoreMap = new HashMap<>();

        //5개의 점수를 저장함
        scoreMap.put("김하은", 98);
        scoreMap.put("김용준", 95);
        scoreMap.put("조은원", 87);
        scoreMap.put("안호영", 78);
        scoreMap.put("임찬규", 88);

        System.out.println("HashMap요소의 개수: " + scoreMap.size());

      
       // 모든 사람의 점수 출력
        for (String name : scoreMap.keySet()) {
            System.out.println(name + ": " + scoreMap.get(name));
        }
    
        
    }
}