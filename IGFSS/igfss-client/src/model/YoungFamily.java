package model;

import java.util.ArrayList;
import java.util.List;

public class YoungFamily extends Member {
    private static final long serialVersionUID = 1L;
    private List<Child> children = new ArrayList<>();

    public YoungFamily(int fidn, String address, Person s1, Person s2, List<Child> children) {
        this.fidn = fidn;
        this.residentialAddress = address;
        this.spouse1 = s1;
        this.spouse2 = s2;
        if (children != null) this.children = children;
    }
}
