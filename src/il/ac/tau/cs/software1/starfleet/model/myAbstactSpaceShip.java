package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;
import java.util.Set;

public abstract class myAbstactSpaceShip implements Spaceship {
private String name;
private int commissionYear;
private float maximalSpeed;
private Set<? extends CrewMember> crewMembers;
private static final int BASE_FIRE_POWER =10 ;

    public myAbstactSpaceShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

	public String getName(){
        return  name;
    }

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
	public int getCommissionYear(){
        return  commissionYear;
    }

	// The maximal speed of the ship, between 0 and 10
	public float getMaximalSpeed(){
        return maximalSpeed;
    }

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	public int getFirePower(){
        return BASE_FIRE_POWER;
    }

	// The crew members of the ship
	public Set<? extends CrewMember> getCrewMembers(){
        return crewMembers;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj)
            return true;
        if(!(obj instanceof Spaceship))
            return false;
        Spaceship other = (Spaceship)obj;
        return Objects.equals(this.name, other.getName());
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(this.name);
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName()+"\n\t"+"Name="+ this.getName() +"\n\t"+ "CommissionYear="+ this.getCommissionYear() +"\n\t"+ "MaximalSpeed="+this.getMaximalSpeed()+
                "\n\t" + "FirePower=" + this.getFirePower() + "\n\t" + "CrewMembers=" + this.crewMembers.size() + "\n\t" +
                "AnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
    }


}
