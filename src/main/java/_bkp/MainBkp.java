
/*
package main.java;

import java.util.Scanner;
import main.java.intro.Introduction;
import main.java.user.*;

public class MainBkp {
    public static void main(String[] args) {   // 메인문

        Introduction.display();    // 프로그램 초기 인사멘트 넣어주는 클래스 메소드 실행

        // 입력받은 id, pw 를 userInput 객체에 저장하기
        User userLogin = new main.java.user.User();
        userloginProcess(userLogin);   // 사용자 ID, PW 를 입력받아 User 클래스에 저장하는 함수 실행

        UserSunghyun userSunghyun = new UserSunghyun();

        if (userLogin.getId().equals(userSunghyun.getId())) {
            System.out.println("맛집추천 프로그램의 회원이시군요!");


        } else {
            System.out.println("존재하지않는 ID 입니다. ID 를 다시 확인해주세요!");
        }

    }

    public static void userloginProcess(User user) {
        Scanner sc = new Scanner(System.in);    // id, pw 입력받을 객체 생성

        System.out.println("ID 를 입력해주세요!");
        String id = sc.nextLine();       // id 입력 받기

        System.out.println("PW 를 입력해주세요!");
        String pw = sc.nextLine();       // pw 입력 받기

        user.setId(id);
        user.setId(pw);
        System.out.println("입력이 완료되었습니다!");
        sc.close();
    }
}
*/


// 회원가입 받아서 학생부 userSunghyun -> DB 화 혹은 json 파일로 저장?
// 맛집 리스트를 굳이 똑같은 클래스로 저장할 필요가 있는가
// 맛집을 업데이트 할때 클래스의 생성자 이용하면 좋지 않을까
// 로그인 할 때 굳이 id 와 pw 를 다 받고 없다고 할필요가 있는가