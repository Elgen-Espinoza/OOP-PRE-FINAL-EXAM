/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package espinozaproblem2;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        Weapon sword = new Weapon(5,2,"sword");
        Weapon Sraff = new Weapon(40,5,"Magic staff");
        Warior w = new Warior(80,"Throin",200);
        
        w.setWeapon(sword);
        
        Mage m = new Mage(100,"Gandalf",150);
        m.setWeapon(Sraff);
        
        System.out.println(w);
        w.attack();
        w.deffend();
        
        System.out.println();
        
        System.out.println(m);
        m.attack();
        m.deffend();
    }
}
