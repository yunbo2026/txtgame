package comtextma.domain;

import java.util.Scanner;

public class User {
    private String id;
    private String username;
    private String userpassword;
    private boolean status;

    public User() {
        this.id = Creatid();
        this.status = true;
    }

    public User( String username, String userpassword) {
        this.id = Creatid();
        this.username = username;
        this.userpassword = userpassword;
        this.status = true;
    }
    public String Creatid() {
        StringBuilder sb = new StringBuilder("heima");
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            int random = (int) (Math.random() * 10);
            sb.append(random);
        }
        return sb.toString();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserpassword() {
        return userpassword;
    }

    public void setUserpassword(String userpassword) {
        this.userpassword = userpassword;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
