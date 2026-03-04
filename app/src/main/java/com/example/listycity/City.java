package com.example.listycity;

import java.io.Serializable;
import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Serializable, Comparable<City> {
    private String city;
    private String province;

    /**
     * Default constructor for Firestore.
     */
    public City() {}

    /**
     * Constructor for City.
     * @param city The name of the city
     * @param province The name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the name of the city.
     * @return The city name
     */
    public String getCityName() {
        return city;
    }

    /**
     * This sets the name of the city.
     * @param city The city name to set
     */
    public void setCityName(String city) {
        this.city = city;
    }

    /**
     * This returns the name of the province.
     * @return The province name
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * This sets the name of the province.
     * @param province The province name to set
     */
    public void setProvinceName(String province) {
        this.province = province;
    }

    /**
     * This compares the current city name with another city's name.
     * @param city The city to compare to
     * @return 0 if equal, negative if this &lt; city, positive if this &gt; city
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Compares this city to the specified object. The result is true if and only if
     * the argument is not null and is a City object that represents the same
     * city and province name as this object.
     * @param o The object to compare this City against
     * @return true if the given object represents a City equivalent to this city, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city) &&
                Objects.equals(province, city1.province);
    }

    /**
     * Returns a hash code value for the city.
     * @return A hash code value for this city
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
