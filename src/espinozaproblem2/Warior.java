/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espinozaproblem2;

/**
 *
 * @author User
 */
public class Warior extends Character {
   private int armor_strength;

    public Warior(int armor_strenght,String name,int health) {
        
        this.armor_strength = armor_strenght;
    }

    public int getArmor_strength() {
        return armor_strength;
    }

    public void setArmor_strength(int armor_strenght) {
        this.armor_strength = armor_strenght;
    }
    

    

    @Override
    public void attack() {
        if (getWeapon() == null){
            System.out.println("Has no weapon! Cannot attack");
        }else {
            System.out.println(getName() + "attack using" + getWeapon().getType() + "dealing" + getWeapon().getDamage()+ "damage!");
        }
    }


    @Override
    public void deffend() {
        System.out.println("Blocks with armor strength of" + armor_strength + "!");
    }

    @Override
    public String toString() {
        return "Warior{" + "armor_strength=" + armor_strength + '}';
    }

   
    }
    
    

