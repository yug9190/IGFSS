package model;

import java.io.Serializable;

/**
 * The Child class represents a child with basic attributes such as gender and age.
 * It implements Serializable to allow objects of this class to be serialized.
 */
public class Child implements Serializable {
    private static final long serialVersionUID = 1L;

    /** The gender of the child (e.g., "Male", "Female"). */
    private String gender;

    /** The age of the child in years. */
    private int age;

    /**
     * Default constructor for creating a Child object with no initial values.
     */
    public Child() {}

    /**
     * Constructs a Child object with specified gender and age.
     * 
     * @param gender The gender of the child.
     * @param age The age of the child in years.
     */
    public Child(String gender, int age) {
        this.gender = gender;
        this.age = age;
    }

    /**
     * Returns the gender of the child.
     * 
     * @return gender of the child
     */
    public String getGender() { return gender; }

    /**
     * Returns the age of the child.
     * 
     * @return age of the child
     */
    public int getAge() { return age; }

    /**
     * Sets the gender of the child.
     * 
     * @param gender The new gender to set
     */
    public void setGender(String gender) { this.gender = gender; }

    /**
     * Sets the age of the child.
     * 
     * @param age The new age to set
     */
    public void setAge(int age) { this.age = age; }

    /**
     * Returns a string representation of the child in the format "gender (age)".
     * 
     * @return String representation of the child
     */
    @Override public String toString() {
        return gender + " (" + age + ")";
    }
}
