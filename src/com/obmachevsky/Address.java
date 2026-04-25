package com.obmachevsky;

import java.util.Objects;

public final class Address {
    private final String country;
    private final String city;

    public Address(String country, String city) {
        this.country = country;
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Address otherAddress = (Address) obj;
        return this.country.equals(otherAddress.country)
                && this.city.equals(otherAddress.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(country, city);
    }
}
