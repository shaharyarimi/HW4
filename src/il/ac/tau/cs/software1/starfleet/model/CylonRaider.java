package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends myAbstractBattleShip {
	private static final int BASE_MAINTENANCE_COST =3500;
	private static final int CREW_COST = 500;
	private static final int ENGINE_COST_FACTOR =1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int sum = BASE_MAINTENANCE_COST + CREW_COST*this.getCrewMembers().size() + (int)(ENGINE_COST_FACTOR*this.getMaximalSpeed()) +this.getWeaponsMaintenanceCost();
		return sum;
	}

}
