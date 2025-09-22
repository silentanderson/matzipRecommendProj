package _bkp;

public class User {
    String id;
    String pw;

    public User() {
        this("defaultId", "defaultPw");
    }

    public User(String id, String pw) {
        this.id = id;
        this.pw = pw;
    }

    public void displayInfo() {
        System.out.println("사용자 아이디 : " + this.id + " 비밀번호 : " + this.pw + " 입니다.");
    }

    public String getId() {
        return this.id;
    }

    public String getPw() {
        return this.pw;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPw(String id) {
        this.pw = pw;
    }
}
