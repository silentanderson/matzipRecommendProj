package user;

public class user {
    String id;
    String pw;

    public user() {
        id = "";
        pw = "";
    }

    void userDisplayInfo() {
        System.out.println("사용자 아이디 : " + id + " 비밀번호 : " + pw + " 입니다.");
    }
}
