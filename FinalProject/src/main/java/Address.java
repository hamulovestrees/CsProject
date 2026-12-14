import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;


    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char character = postalCode.charAt(i);

            if (i % 2 == 0) {
                boolean isLetter = (character >= 'A' && character <= 'Z')
                        || (character >= 'a' && character <= 'z');

                if (!isLetter) {
                    return false;
                }
            } else {
                boolean isDigit = character >= '0' && character <= '9';

                if (!isDigit) {
                    return false;
                }
            }
        }

        return true;
    }


    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }


    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.postalCode = null;
        }
    }


    @Override
    public String toString() {
        return streetNo + " " + street + ", " + city + ", " + province + " " + postalCode;
    }


    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Address)) {
            return false;
        }

        Address address = (Address) object;

        boolean sameStreetNo = this.streetNo == address.streetNo;
        boolean sameStreet = this.street == address.street
                || (this.street != null && this.street.equals(address.street));
        boolean sameCity = this.city == address.city
                || (this.city != null && this.city.equals(address.city));
        boolean sameProvince = this.province == address.province;
        boolean samePostalCode = this.postalCode == address.postalCode
                || (this.postalCode != null && this.postalCode.equals(address.postalCode));

        return sameStreetNo && sameStreet && sameCity && sameProvince && samePostalCode;
    }
}
