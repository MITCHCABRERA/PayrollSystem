package Components;

import java.util.Objects;

public class Address_dto {
    private int addressId;
    private int employeeId; // FK: Links to Employee_dto
    private String street;
    private String city;
    private String province;
    private String postalCode;
    private String country;

    public Address_dto() {
    }

    public Address_dto(int addressId, int employeeId, String street, String city, String province, String postalCode, String country) {
        this.addressId = addressId;
        this.employeeId = employeeId;
        this.street = street;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode;
        this.country = country;
    }

    // Getters
    public int getAddressId() {
        return addressId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getProvince() {
        return province;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    // Setters
    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address_dto that = (Address_dto) o;
        return addressId == that.addressId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(addressId);
    }

    @Override
    public String toString() {
        return "Address_dto{" +
               "addressId=" + addressId +
               ", employeeId=" + employeeId +
               ", street='" + street + '\'' +
               ", city='" + city + '\'' +
               ", province='" + province + '\'' +
               ", postalCode='" + postalCode + '\'' +
               ", country='" + country + '\'' +
               '}';
    }
}