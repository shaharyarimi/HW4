package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {
    private String name;
    private int age;
    private int yearsInService;

    public myAbstractCrewMember (String name, int age, int yearsInService){
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    public String getName(){
        return  this.name;
    }

    public int getAge(){
        return this.age;
    }

    public int getYearsInService(){
        return this.yearsInService;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj)
            return true;
        if(!(obj instanceof CrewMember))
            return false;
        CrewMember other = (CrewMember)obj;
        return Objects.equals(this.name, other.getName());
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(this.name);
    }
}
