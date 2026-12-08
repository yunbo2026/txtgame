package comtextma.domain;

public class character {
    public String name;
    public int HP;
    public int attack;
    public int defense;
    public int maxHP;

    public character(String name, int HP, int attack, int defense) {
        this.name = name;
        this.HP = HP;
        this.attack = attack;
        this.defense = defense;
        this.maxHP = HP;
    }

    public character() {
    }
    public boolean isAlive() {
        return HP > 0;
    }
    public void heal(int amount){
        HP += amount;
        if(HP > maxHP)
            HP = maxHP;
    }
    public void takeDamage(int damage) {
        if (isAlive()) {
            HP -= damage;
            if (HP < 0) {
                HP = 0;
            }
        }
    }
    public void show() {
        System.out.println("名称：" + name + ", 当前生命：" + HP + ", 攻击：" + attack + ", 防御：" + defense);
    }
}


