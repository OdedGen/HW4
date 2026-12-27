package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in
	 * descending order by
	 * fire power, and then in descending order by commission year, and finally in
	 * ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
		Comparator<Spaceship> comp = new Comparator<Spaceship>() {
			@Override
			public int compare(Spaceship a, Spaceship b) {
				if (a.getFirePower() != b.getFirePower()) {
					return Integer.compare(b.getFirePower(), a.getFirePower());
				} else if (a.getCommissionYear() != b.getCommissionYear()) {
					return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
				} else
					return a.getName().compareTo(b.getName());
			}

		};

		List<Spaceship> sortedFleet = new ArrayList<>(fleet);
		Collections.sort(sortedFleet, comp);
		List<String> result = new ArrayList<>();
		for (Spaceship spaceship : sortedFleet) {
			result.add(spaceship.toString());

		}

		return result;

	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the
	 * number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> instancesMap = new HashMap<>();
		for (Spaceship spaceship: fleet ){
			String className = spaceship.getClass().getSimpleName();
			instancesMap.put(className, instancesMap.getOrDefault(className,0) + 1);
		}

		return instancesMap;


	}

	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of
	 * maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
		int total = 0;
		for(Spaceship spaceship: fleet){
			total += spaceship.getAnnualMaintenanceCost();
		}
		return total;

	}

	/**
	 * Returns a set containing the names of all the fleet's weapons installed on
	 * any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponSet= new HashSet<String>();
		for(Spaceship spaceship: fleet){
			if (spaceship instanceof myAbstractBattleship){
				List<Weapon> weapons = ((myAbstractBattleship)spaceship).getWeapon();
				for(Weapon weapon: weapons){
					weaponSet.add(weapon.getName());
				}
			}
		}
		return weaponSet;



	}

	/*
	 * Returns the total number of crew-members serving on board of the given
	 * fleet's ships.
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
	 * Returns the average age of all officers serving on board of the given fleet's
	 * ships.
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
		if(numberOfOfficers == 0){
			return 0f;
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to
	 * his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Comparator<Officer>rankComparator = new Comparator<Officer>() {
			@Override
				public int compare(Officer a, Officer b){
					return b.getRank().compareTo(a.getRank());
				}

			};

		Map<Officer, Spaceship> officerMap = new HashMap<>();
		for(Spaceship spaceship: fleet){
			List<Officer> officerList = new ArrayList<>();
			int officerCount = 0;

			for(CrewMember crewMember:spaceship.getCrewMembers()){
				if (crewMember instanceof Officer){
					officerCount ++;
					officerList.add((Officer)crewMember);
				}
				
			}
			if(officerCount == 0){
				continue;
			}
			officerList.sort(rankComparator);
			officerMap.put(officerList.get(0), spaceship);

		}
		return officerMap;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of
	 * its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences,
	 * and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer
	 * has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map <OfficerRank, Integer> ranksCountMap = new HashMap<>();
		List<Map.Entry<OfficerRank, Integer>> result = new ArrayList<>();
		Comparator<Map.Entry<OfficerRank,Integer>> comparator = new Comparator<Map.Entry<OfficerRank,Integer>>() {
			@Override
			public int compare(Map.Entry<OfficerRank,Integer> a,Map.Entry<OfficerRank,Integer> b){
				if(Integer.compare(a.getValue(),b.getValue())!=0){
					return a.getValue().compareTo(b.getValue());
				}
					return a.getKey().compareTo(b.getKey());

			}
		};
		for(Spaceship spaceship: fleet){
			List<Officer> officerList = new ArrayList<>();

			for(CrewMember crewMember:spaceship.getCrewMembers()){
				if (crewMember instanceof Officer){
					officerList.add((Officer)crewMember);
				}
				
			}
			for(Officer officer: officerList){
			ranksCountMap.put(officer.getRank(), ranksCountMap.getOrDefault(officer.getRank(),0) +1);}
		}
		for(Map.Entry<OfficerRank,Integer> mapEntry:ranksCountMap.entrySet()){
			result.add(mapEntry);
		}
		result.sort(comparator);
		return result;

	}
	

}
