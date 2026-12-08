package comtext.ui;

import comtextma.domain.EnemyCharacter;
import comtextma.domain.HerorCharacter;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Fightinggame {
    public void fightingstart(String username) {
        System.out.println("┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
        System.out.println("  🎮 " + username + "欢迎来到文字格斗游戏 🎮");
        System.out.println("┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");
        HerorCharacter player = createHeronCharacter(username);
        System.out.println("\uD83C\uDF1F您的角色已创建，请开始您的游戏");
        System.out.println("\uD83C\uDF1F您的角色信息如下：");
        player.show();
        player.showSkills();
        ArrayList<EnemyCharacter> enemy = new ArrayList<>();
        enemy.add(new EnemyCharacter("初级战士", 80, 15, 10, "猛击"));
        enemy.add(new EnemyCharacter("敏捷刺客", 60, 28, 5, "快速攻击"));
        enemy.add(new EnemyCharacter("重装骑士", 120, 10, 20, "铁壁反击"));
        enemy.add(new EnemyCharacter("神秘法师", 70, 25, 8, "火球术（180%伤害）"));
        int count = 1;
        int win = 0;
        while (player.isAlive()) {
            if (win != 0) {
                for (int i = 0; i < enemy.size(); i++) {
                    EnemyCharacter c = enemy.get(i);
                    c.maxHP = c.HP + 10;
                    c.HP = c.maxHP;
                    c.attack = c.attack + 3;
                    c.defense = c.defense + 2;
                    c.defending = false;
                }
            }
            Random r = new Random();
            int index = r.nextInt(enemy.size());
            EnemyCharacter enemys = enemy.get(index);
            enemys.show();
            System.out.println("-----------------------------");
            System.out.println("⚔\uFE0F第" + count + "关" + "战斗开始" + "对手：" + enemys.name);
            int round = 1;
            while (player.isAlive()) {
                System.out.println("───────────────────────────────");
                System.out.println("⚔\uFE0F第" + round + "轮" + "战斗开始");
                System.out.println(getHealthBar(player.name, player.HP, player.maxHP));
                System.out.println(getHealthBar(enemys.name, enemys.HP, enemys.maxHP));
                playerturn(player, enemys);
                if (!enemys.isAlive()) {
                    System.out.println("\uD83C\uDF89您击败了" + enemys.name + "，恭喜您！");
                    win++;
                    break;
                }
                enemyturn(player, enemys);
                if (!player.isAlive()) {
                    System.out.println("\uD83D\uDE2D您被击败了，游戏结束");
                    break;
                }
                round++;

            }
            if (player.isAlive()) {
                int heal = r.nextInt(21) + 20;
                player.heal(heal);
                System.out.println("当前胜场：" + win);
                System.out.println("\uD83D\uDC9A战斗结束，恢复" + heal + "点生命值");
                System.out.println("-----------------------------");
            }

            if (player.isAlive() && win % 3 == 0) {
                player.maxHP = player.maxHP + 20;
                player.attack = player.attack + 5;
                player.defense = player.defense + 3;
                System.out.println("\uD83D\uDC9A战斗结束，提升属性,最大生命值提升20点，攻击提升5点，防御提升3点");
                System.out.println("当前属性");
                player.show();
            }
            System.out.println("是否继续游戏？（y/n）");
            Scanner sc = new Scanner(System.in);
            String continueGame = sc.next();
            if (continueGame.equalsIgnoreCase("y")) {
                count++;
                continue;
            } else {
                System.out.println("游戏结束，感谢游玩");
                break;
            }
        }
        System.out.println("-------------------------------");
    System.out.println("游戏结束，感谢游玩文字版格斗游戏");
    System.out.println("总胜场数：" + win);
        System.exit(0);


    }

    public HerorCharacter createHeronCharacter(String username) {
        System.out.println("创建您的角色");
        System.out.println("您的角色名称：" + username);
        int point = 20;
        System.out.println("您有20点属性点，可以分配给攻击和防御和生命");
        System.out.println("1.生命值（每点+10HP）");
        System.out.println("2.攻击（每点+2攻击）");
        System.out.println("3.防御（每点+1防御）");
        Scanner sc = new Scanner(System.in);
        String[] attributes = {"生命", "攻击", "防御"};
        int[] values = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("分配到" + attributes[i] + "剩余属性点：" + point);
            int input = sc.nextInt();
            if (input < 0) {
                System.out.println("输入错误，请重新输入");
            }
            if (input > point) {
                System.out.println("属性点不足，剩余属性点全部分配到" + attributes[i]);
                input = point;
            }
            point -= input;
            values[i] = input;
        }
        HerorCharacter player = new HerorCharacter(username, 100 + values[0] * 10, 10 + values[1] * 2, 0 + values[2]);
        player.skills.add("普通攻击");
        player.skills.add("强力一击");
        player.skills.add("生命摄取");
        return player;
    }

    public String getHealthBar(String name, int HP, int maxHP) {
        int healthBarLength = 20;
        int filled = (int) ((HP * 1.0 / maxHP) * healthBarLength);
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(": [");
        for (int i = 0; i < 20; i++) {
            if (i < filled) {
                sb.append("█");
            } else {
                sb.append(" ");
            }
        }
        sb.append("] " + HP + "/" + maxHP);
        return sb.toString();
    }

    public void playerturn(HerorCharacter player, EnemyCharacter enemy) {
        System.out.println("您的回合-------------------");
        System.out.println("请选择您的技能：");
        System.out.println("1. 普通攻击");
        System.out.println("2. 强力一击");
        System.out.println("3. 生命摄取");
        Scanner sc = new Scanner(System.in);
        String choose = sc.next();
        switch (choose) {
            default:
                System.out.println("输入错误，默认为普通攻击");
            case "1":

                int damage1 = demage(player.attack, enemy.defense);
                System.out.println("⚔\uFE0F您对" + enemy.name + "造成了" + damage1 + "点伤害");
                enemy.takeDamage(damage1);
                break;
            case "2":

                if (player.HP > 10) {
                    System.out.println("您使用了强力一击");
                    player.takeDamage(10);
                    int damage2 = demage((int) (player.attack * 1.8), enemy.defense);
                    System.out.println("\uD83D\uDCA5消耗10点生命值，您对" + enemy.name + "造成了" + damage2 + "点伤害");
                    enemy.takeDamage(damage2);
                } else {
                    System.out.println("您的生命值不足，无法使用强力一击");
                }
                break;
            case "3":
                if (player.HP > 10) {

                    Random random = new Random();
                    int heal = random.nextInt(20);
                    player.heal(heal);
                    System.out.println("\uD83D\uDC9A恢复" + heal + "点生命值");
                } else {
                    System.out.println("您的生命值不足，无法使用生命摄取");
                }
                break;
        }
    }

    public void enemyturn(HerorCharacter player, EnemyCharacter enemy) {
        System.out.println("---------------" + enemy.name + "的回合-------------------");
        int num = new Random().nextInt(10);
        String action = "普通攻击";
        if (num >= 5) {
            action = enemy.skill;
        }
        switch (action) {
            case "普通攻击":
                System.out.println(enemy.name + "使用了普通攻击");
                int damage1 = demage(enemy.attack, player.defense);
                System.out.println("⚔\uFE0F" + enemy.name + "对您造成了" + damage1 + "点伤害");
                player.takeDamage(damage1);
                break;
            case "猛攻":
                System.out.println(enemy.name + "使用了猛攻");
                int damage2 = demage((int) (enemy.attack * 1.5), player.defense);
                System.out.println("⚔\uFE0F" + enemy.name + "对您造成了" + damage2 + "点伤害");
                player.takeDamage(damage2);
                break;
            case "快速攻击":
                System.out.println(enemy.name + "使用了快速攻击");
                int damage3 = 0;
                for (int i = 0; i < 2; i++) {
                    int temp = demage((int) (enemy.attack * 0.5), player.defense);
                    damage3 += temp;
                }
                System.out.println("⚔\uFE0F" + enemy.name + "对您造成了" + damage3 + "点伤害");
                player.takeDamage(damage3);
                break;
            case "铁壁反击":
                System.out.println(enemy.name + "使用了铁壁反击");
                enemy.defending = true;
                break;
            case "火球术（180%伤害）":
                System.out.println(enemy.name + "使用了火球术（180%伤害）");
                int damage4 = demage((int) (enemy.attack * 1.8), player.defense);
                System.out.println("⚔\uFE0F" + enemy.name + "对您造成了" + damage4 + "点伤害");
                player.takeDamage(damage4);
                break;
        }
    }

    public int demage(int attack, int defense) {
        int damage = attack - defense;
        if (damage <= 0) damage = 1;
        return damage;
    }
}
