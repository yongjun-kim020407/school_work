import java.util.*;
class Student{
    private int id;
    private String tel;
    public Student(int id, String tel){
        this.id = id;
        this.tel = tel;

    }
    public int getId(){ return id;}
    public String getTel(){ return tel;}

}


public class HashMapStudentEx{
    public static void main(String[] args){
        //학생 이름 , student 객체를 저장하는 해시맵 생성
        HashMap<String, Student> map = new HashMap<String, Student>();
        map.put("황기태", new Student(1, "010-1111-1111"));
        map.put("이재문", new Student(1, "010-2222-2222"));
        map.put("정인환", new Student(1, "010-3333-3333"));
        /*Student s1 = new Student(1, "010-1111-1111");
        Student s2 = new Student(1, "010-2222-2222");
        Student s3 = new Student(1, "010-3333-3333");

        map.put("황기태", s1);
        map.put("이재문", s2);
        map.put("정인환", s3)
         */
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.print("검색할 이름");
            String name = scanner.nextLine();
            if(name.equals("exit"))
                break;
            Student s1 = map.get(name); //참조 변수 선언 후 대입
            if(s1 == null)
                System.out.println(name + "은 없는 사람입니다.");
            else
                System.out.println("id:" + s1.getId() + "전화: " + s1.getTel());
        }
    }
}