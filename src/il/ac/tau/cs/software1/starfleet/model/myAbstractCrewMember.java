package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {
    final private int age;
    final private int yearsInService;
    final private String name;
    protected  myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }
    @Override
    public int getAge() {
        return age;
    }
    @Override
    public int getYearsInService(){
        return yearsInService;
    }

    @Override 
    public String getName()
    {
        return name;
    }
    @Override
    public boolean equals(Object other){
        if(other instanceof CrewMember){
            CrewMember a = (CrewMember) other;
            if(a.getName().equals(this.name)){
            return true;}
        }
        return false;
    }
    @Override
    public int hashCode() {
        return Objects.hash(name);
}
}

