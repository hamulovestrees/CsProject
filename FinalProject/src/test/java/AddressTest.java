import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AddressTest {

    @Test
    @DisplayName("isPostalCodeValid: A1B2C3 is valid")
    void isPostalCodeValid_goodCode() {
        String input = "A1B2C3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: lowercase is valid")
    void isPostalCodeValid_lowercaseCode() {
        String input = "a1b2c3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: AB1234 is not valid, the letters and digits do not alternate")
    void isPostalCodeValid_wrongOrder() {
        String input = "AB1234";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: too short")
    void isPostalCodeValid_tooShort() {
        String input = "A1B2C";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: too long")
    void isPostalCodeValid_tooLong() {
        String input = "A1B2C34";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: null")
    void isPostalCodeValid_null() {
        String input = null;
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("isPostalCodeValid: a space inside")
    void isPostalCodeValid_spaceInside() {
        String input = "A1B 2C3";
        boolean expResult = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expResult, result);
    }

    @Test
    @DisplayName("constructor: valid postal code stores every field in uppercase")
    void constructor_validPostalCode() {
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "h4l3x9");

        assertEquals(100, address.getStreetNo());
        assertEquals("Sainte-Croix", address.getStreet());
        assertEquals("Saint-Laurent", address.getCity());
        assertEquals(Province.QC, address.getProvince());
        assertEquals("H4L3X9", address.getPostalCode());
    }

    @Test
    @DisplayName("constructor: invalid postal code sets every field to null")
    void constructor_invalidPostalCode() {
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "123456");

        assertEquals(0, address.getStreetNo());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getProvince());
        assertNull(address.getPostalCode());
    }

    @Test
    @DisplayName("setter: a valid postal code is stored in uppercase")
    void setPostalCode_valid() {
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");
        address.setPostalCode("j4w2b6");
        assertEquals("J4W2B6", address.getPostalCode());
    }

    @Test
    @DisplayName("setter: an invalid postal code is not stored")
    void setPostalCode_invalid() {
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");
        address.setPostalCode("12345");
        assertNull(address.getPostalCode());
    }

    @Test
    @DisplayName("equals: same values")
    void equals_sameValues() {
        Address address1 = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");
        Address address2 = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");

        assertTrue(address1.equals(address2));
    }

    @Test
    @DisplayName("equals: different street number")
    void equals_differentStreetNo() {
        Address address1 = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");
        Address address2 = new Address(101, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");

        assertFalse(address1.equals(address2));
    }

    @Test
    @DisplayName("equals: another type")
    void equals_otherType() {
        Address address = new Address(100, "Sainte-Croix", "Saint-Laurent", Province.QC, "H4L3X9");

        assertFalse(address.equals("H4L3X9"));
    }
}
