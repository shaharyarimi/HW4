package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myAbstractBattleShip {
	private  static final int BASE_MAINTENANCE_COST =4000;
	private  static final int CREW_COST = 500;
	private  static final int ENGINE_COST_FACTOR = 500;

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}



	@Override
	public int getAnnualMaintenanceCost() {
		int sum = BASE_MAINTENANCE_COST;
		sum += this.getWeaponsMaintenanceCost();
		sum += CREW_COST*this.getCrewMembers().size();
		sum += (int)(ENGINE_COST_FACTOR*this.getMaximalSpeed());
		return sum;
	}


}
