package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static class ShipCompertor implements Comparator<Spaceship> {
		@Override
		public int compare(Spaceship s1,Spaceship s2)
		{
			int comp = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if(comp!=0)
				return comp;
			comp = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if(comp!=0)
				return comp;
			return s1.getName().compareTo(s2.getName());

		}
	
		
	}
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> sortedFleet = new ArrayList<>(fleet);
		Collections.sort(sortedFleet, new ShipCompertor());
		List<String> descriptions = new ArrayList<>();
		for (Spaceship ship : sortedFleet) {
    		descriptions.add(ship.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String,Integer>countMap = new HashMap<>();
		for(Spaceship spaceship: fleet){
			String className = spaceship.getClass().getSimpleName();
			countMap.put(className,countMap.getOrDefault(className, 0)+1);
		}	
		
		return countMap;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int sum =0;
		for (Spaceship spaceship: fleet){
			sum += spaceship.getAnnualMaintenanceCost();
		}
		return sum;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponsNames = new HashSet<>();
		for(Spaceship spaceship : fleet){
			if(spaceship instanceof myAbstractBattleShip){
				List<Weapon> weapons = ((myAbstractBattleShip)spaceship).getWeapon();
				for(Weapon weapon : weapons){
					weaponsNames.add(weapon.getName());
				}
			}
		}
		return weaponsNames;

	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float)(sumOfAges / numberOfOfficers);
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map <Officer, Spaceship> highestRankingMap = new HashMap<>();
		for(Spaceship spaceship : fleet){
			Officer highestOfficer = null;
			for(CrewMember crewMember : spaceship.getCrewMembers()){
				if(crewMember instanceof Officer){
					Officer officer = (Officer)crewMember;
					if(highestOfficer == null || officer.getRank().compareTo(highestOfficer.getRank())>0)
						highestOfficer = officer;
				}
			}
				if (highestOfficer != null)
					highestRankingMap.put(highestOfficer, spaceship);
			}
		return highestRankingMap;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank,Integer> rankCounts = new HashMap<>();
		for(Spaceship spaceship:fleet){
			for(CrewMember crewMember : spaceship.getCrewMembers()){
				if(crewMember instanceof Officer){
					OfficerRank rank = ((Officer)crewMember).getRank();
					rankCounts.put(rank, rankCounts.getOrDefault(rank, 0)+1);
				}
			}
		}
		List<Map.Entry<OfficerRank,Integer>> result = new ArrayList<>(rankCounts.entrySet());
		Collections.sort(result, (e1,e2) -> {
			int comp = Integer.compare(e1.getValue(),e2.getValue());
			if(comp!=0)
				return comp;
			return e1.getKey().compareTo(e2.getKey());
		});
		return result;
	}

}
