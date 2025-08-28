package model;

import java.io.Serializable;

public abstract class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    protected int fidn;
    protected String residentialAddress;
    protected Person spouse1;
    protected Person spouse2;

    public int getFidn() { return fidn; }
    public String getResidentialAddress() { return residentialAddress; }
    public Person getSpouse1() { return spouse1; }
    public Person getSpouse2() { return spouse2; }
}
