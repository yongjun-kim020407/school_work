import java.util.Vector;

public class VectorEx{
    public static void main(String[] args){
        Vector<Integer>  v = new Vector<Integer>(); // 정수 값만 다루는 백터에 요소 삽입
        v.add(5);
        v.add(4);
        v.add(-1);

        // 백터 중간에 삽입하기
        v.add(2, 100); // 4와 -1 사이에 삽입

        System.out.println("백터 내의 요소 객체 수: " + v.size());
        System.out.println("백터의 현재 용량: " + v.capacity());

        //모든 정수 요소 출력하기
        for(int i =0; i<v.size(); i++){
            int j = v.get(i);
            System.out.println(j);
        }

        //백터 속에 모든 정수 더하기
        int sum = 0;
        for(int i = 0; i<v.size(); i++){
            sum += v.get(i);
        }
        System.out.println("정수의 합: " + sum);
    }
}