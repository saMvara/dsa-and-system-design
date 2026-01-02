package com.neel.knowledge_hub.designpatterns;

public class Eployee {
    private String name;
    private int rollNumber;
    private boolean lateralEntry;
    private Address address;
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + rollNumber;
        result = prime * result + (lateralEntry ? 1231 : 1237);
        result = prime * result + ((address == null) ? 0 : address.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Eployee other = (Eployee) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (rollNumber != other.rollNumber)
            return false;
        if (lateralEntry != other.lateralEntry)
            return false;
        if (address == null) {
            if (other.address != null)
                return false;
        } else if (!address.equals(other.address))
            return false;
        return true;
    }

    
}
