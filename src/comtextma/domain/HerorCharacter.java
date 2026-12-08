package comtextma.domain;

import java.util.ArrayList;

public class HerorCharacter  extends character{
    public ArrayList<String> skills;
    public HerorCharacter () {
        super();
        this.skills = new ArrayList<String>();
    }
       public HerorCharacter(String name, int HP, int attack, int defense) {
        super(name, HP, attack, defense);
        this.skills = new ArrayList<String>();
    }
    public void showSkills() {
        for (int i = 0; i < skills.size(); i++) {
            System.out.println(skills.get(i));
        }
    }

}
