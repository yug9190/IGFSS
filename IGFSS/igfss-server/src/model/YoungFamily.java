package model;

import java.util.ArrayList;
import java.util.List;

public class YoungFamily extends Member {
    private static final long serialVersionUID = 1L;

    private List<Child> children = new ArrayList<>(); // max 4

    public YoungFamily() {}

    public YoungFamily(int fidn, String address, Person s1, Person s2, List<Child> children) {
        super(fidn, address, s1, s2);
        if (children != null) this.children = children;
    }

    public List<Child> getChildren() { return children; }
    public void setChildren(List<Child> children) { this.children = children; }

    @Override public String getType() { return "YOUNG_FAMILY"; }

    @Override public String toString() {
        return "FIDN=" + fidn + " | YoungFamily | Children=" + children +
               " | Address=" + residentialAddress + " | " + spouse1 + " & " + spouse2;
    }
}
