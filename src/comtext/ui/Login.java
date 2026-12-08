package comtext.ui;

import comtextma.domain.User;

import javax.swing.plaf.BorderUIResource;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Login {
    public void start() {
        System.out.println("游戏的登录注册页面打开了");
        ArrayList<User> list = new ArrayList<>();
        while (true) {
            System.out.println("==========================");
            System.out.println("🎮 欢迎来到文字格斗游戏 🎮");
            System.out.println("==========================");
            System.out.println("请选择操作：1注册 2登录 3退出");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch (choose) {
                case "1":
                    login(list);
                    break;
                case "2":
                    register(list);
                    break;
                case "3": {
                    System.out.println("用户选择了退出选项");
                    System.exit(0);
                    break;
                }
                default:
                    System.out.println("输入无效，请重新选择");
            }
        }
    }

    public void login(ArrayList<User> list) {
        System.out.println("用户选择了注册选项");
        User u = new User();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            if (!checklong(16, 3, username)) {
                System.out.println("用户名长度3-16位不符合要求，请重新输入");
                continue;
            }
            if (!checkusername(username)) {
                System.out.println("不符合要求用户名格式数字与字母都存在，不能单独存在数字，请重新输入");
                continue;
            }
            if (continuename(list, username)) {
                System.out.println("用户名已存在，请重新输入");
                continue;
            }
            u.setUsername(username);
            break;
        }
        while (true) {
            System.out.println("请输入密码：");
            String password = sc.next();
            System.out.println("请再次输入密码：");
            String password2 = sc.next();
            if (!checklong(8, 3, password)) {
                System.out.println("密码长度3-8位不符合要求，请重新输入");
                continue;
            }
            if (!checkpassword(password)) {
                System.out.println("密码格式字母数字至少有一个，不符合要求，请重新输入");
                continue;
            }
            if (!password.equals(password2)) {
                System.out.println("两次输入的密码不一致，请重新输入");
                continue;
            }
            u.setUserpassword(password);
            break;
        }
        list.add(u);
        System.out.println("注册成功");
    }

    public void register(ArrayList<User> list) {
        System.out.println("用户选择了登录选项");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String username = sc.next();
        if (!continuename(list, username)) {
            System.out.println("用户名不存在，请重新输入");
            return;
        }
        int index = findindex(list, username);
        User user = list.get(index);
        if (!user.isStatus()) {
            System.out.println("用户已禁用，请联系客服");
            return;
        }
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入密码：");
            String password = sc.next();
            String rightpassword = user.getUserpassword();

            while (true) {
                String rightcode = getcode();
                System.out.println("验证码是：" + rightcode);
                System.out.println("请输入验证码：");
                String code = sc.next();
                if (!code.equals(rightcode)) {
                    System.out.println("验证码错误，请重新输入");
                    continue;
                } else {
                    System.out.println("验证码正确");
                    break;
                }
            }
            if (!password.equals(rightpassword)) {
                System.out.println("密码错误，请重新输入");
                if (i == 2) {
                    user.setStatus(false);
                    System.out.println("密码错误次数过多，请联系客服");
                    return;
                } else {
                    System.out.println("密码错误，请重新输入,还剩下" + (2 - i) + "次机会");
                }
            } else {
                System.out.println("密码正确,游戏启动");
                break;
            }
        }
    }
    public int findindex(ArrayList<User> list, String username) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getUsername().equals(username)) {
                    return i;
                }
            }
            return -1;
        }

    public boolean checklong(int max, int min, String s) {
        return s.length() >= min && s.length() <= max;
    }

    public boolean checkusername(String username) {
        int[] count = getcount(username);
        if (count[0] > 0 && count[1] >= 0 && count[2] == 0) {
            return true;
        }
        return false;
    }

    public boolean continuename(ArrayList<User> list, String username) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    public int[] getcount(String userinfo) {
        int charname = 0;
        int numname = 0;
        int othername = 0;
        for (int i = 0; i < userinfo.length(); i++) {
            char c = userinfo.charAt(i);
            if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
                charname++;
            } else if (c >= '0' && c <= '9') {
                numname++;
            } else {
                othername++;
            }
        }
        return new int[]{charname, numname, othername};
    }
    public boolean checkpassword(String password) {
        int[] count = getcount(password);
        return count[0] > 0 && count[1] > 0 && count[2] == 0;
    }
    public static String getcode() {
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char) (i + 'A'));
            list.add((char) (i + 'a'));
        }
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            int index = random.nextInt(list.size());
            sb.append(list.get(index));
        }
        int num = random.nextInt(10);
        sb.append(num);
        char[] chars = sb.toString().toCharArray();
        int i = random.nextInt(chars.length);
        char temp = chars[i];
        chars[i] = chars[chars.length - 1];
        chars[chars.length - 1] = temp;
        return new String(chars);

    }

}

