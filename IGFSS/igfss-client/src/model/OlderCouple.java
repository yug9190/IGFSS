package model;

public class OlderCouple extends Member {
    private static final long serialVersionUID = 1L;
    private int yearsMarried;

    public OlderCouple(int fidn, String address, Person s1, Person s2, int yearsMarried) {
        this.fidn = fidn;
        this.residentialAddress = address;
        this.spouse1 = s1;
        this.spouse2 = s2;
        this.yearsMarried = yearsMarried;
    }
}
