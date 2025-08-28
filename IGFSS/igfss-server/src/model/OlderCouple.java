package model;

public class OlderCouple extends Member {
    private static final long serialVersionUID = 1L;

    private int yearsMarried;

    public OlderCouple() {}

    public OlderCouple(int fidn, String address, Person s1, Person s2, int yearsMarried) {
        super(fidn, address, s1, s2);
        this.yearsMarried = yearsMarried;
    }

    public int getYearsMarried() { return yearsMarried; }
    public void setYearsMarried(int yearsMarried) { this.yearsMarried = yearsMarried; }

    @Override public String getType() { return "OLDER_COUPLE"; }

    @Override public String toString() {
        return "FIDN=" + fidn + " | OlderCouple | YearsMarried=" + yearsMarried +
               " | Address=" + residentialAddress + " | " + spouse1 + " & " + spouse2;
    }
}
