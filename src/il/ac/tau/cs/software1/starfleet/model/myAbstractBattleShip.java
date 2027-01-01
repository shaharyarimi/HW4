package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;
import java.util.List;
public abstract class myAbstractBattleShip extends myAbstactSpaceShip {
    private List<Weapon> weapons;

    public myAbstractBattleShip (String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon(){
        return weapons;
    }

    @Override
    public int getFirePower(){
        int sum = super.getFirePower();
        for(Weapon weapon : this.weapons){
            sum += weapon.getFirePower();
        }
        return  sum;
    }

    protected int getWeaponsMaintenanceCost() {
        int sum = 0;
        for (Weapon weapon : this.weapons) {
            sum += weapon.getAnnualMaintenanceCost();
        }
    return sum;
    }

    @Override
    public  String toString(){
        return  super.toString() + "\n\t" + "WeaponArray=" + this.getWeapon().toString();

    }


    
}
