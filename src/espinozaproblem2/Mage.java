/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espinozaproblem2;

/**
 *
 * @author User
 */
public class Mage extends Character{
    private int mana;

    public Mage(int mana,String name,int health) {
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
    
    
    
    
    
    
    @Override
    public void attack() {
        if (getWeapon() == null || mana <=0){
            System.out.println(getName()+ "Cannot attack (no weapon or insufficient mana");
        }else{
            System.out.println(getName()+ "casts  spell using" + getWeapon().getType() + "dealing" + getWeapon().getDamage() + "magic damage!");
            mana = 10;
        }
        
    }

    @Override
    public void deffend() {
        System.out.println(getName() + "uses a magical  barrier for defense!");
        
    }

    @Override
    public String toString() {
        return "Mage{" +
                "name='" + getName() + '\'' + "health=" + getHealth()+ "mana=" + mana + "weapon=" + getWeapon() + '}';
    }
    
    
}
