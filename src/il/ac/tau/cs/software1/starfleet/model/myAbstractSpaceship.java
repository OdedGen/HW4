package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship{
    private final String name;
    private final int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private static final int DEFAULT_FIRE_POWER = 10;

    protected  myAbstractSpaceship (String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }
    @Override
	public String getName() {
        return this.name;
    }
    @Override    
	public int getCommissionYear(){
        return this.commissionYear;
    }

    @Override
	public float getMaximalSpeed(){
        return this.maximalSpeed;
    }

    @Override
	public int getFirePower(){
        return DEFAULT_FIRE_POWER;
    }

	public Set<? extends CrewMember> getCrewMembers(){
        return this.crewMembers;
    }


}

    

