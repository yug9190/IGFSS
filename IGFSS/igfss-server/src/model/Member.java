package model;

import java.io.Serializable;

public abstract class Member implements Serializable {
    private static final long serialVersionUID = 1L;

    protected int fidn;              // Family Identification Number
    protected String residentialAddress;
    protected Person spouse1;
    protected Person spouse2;

    public Member() {}

    public Member(int fidn, String residentialAddress, Person spouse1, Person spouse2) {
        this.fidn = fidn;
        this.residentialAddress = residentialAddress;
        this.spouse1 = spouse1;
        this.spouse2 = spouse2;
    }

    public int getFidn() { return fidn; }
    public void setFidn(int fidn) { this.fidn = fidn; }

    public String getResidentialAddress() { return residentialAddress; }
    public Person getSpouse1() { return spouse1; }
    public Person getSpouse2() { return spouse2; }

    public void setResidentialAddress(String residentialAddress) { this.residentialAddress = residentialAddress; }
    public void setSpouse1(Person spouse1) { this.spouse1 = spouse1; }
    public void setSpouse2(Person spouse2) { this.spouse2 = spouse2; }

    public abstract String getType();
}
