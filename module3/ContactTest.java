import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

  private Contact contact;

  @BeforeEach
  void setUp() {
    contact = new Contact("Ada Lovelace", "+1 617 555 0101");
  }

  @Test
  void getName_returnsCorrectName() {
    assertEquals("Ada Lovelace", contact.getName());
  }

  @Test
  void getPhone_returnsCorrectPhone() {
    assertEquals("+1 617 555 0101", contact.getPhone());
  }

  @Test
  void toString_containsBothFields() {
    assertTrue(contact.toString().contains("Ada Lovelace"));
    assertTrue(contact.toString().contains("+1 617 555 0101"));
  }

  @Test
  void toString_matchesExpectedFormat() {
    assertEquals("Ada Lovelace | +1 617 555 0101", contact.toString());
  }

  @Test
  void constructor_storesDifferentValues() {
    Contact other = new Contact("Grace Hopper", "+1 212 555 0102");
    assertEquals("Grace Hopper", other.getName());
    assertEquals("+1 212 555 0102", other.getPhone());
  }

    @Test
  void twoContactsWithSameName_areIndependent() {
    Contact first = new Contact("Ada Lovelace", "+1 111 111 1111");
    Contact second = new Contact("Ada Lovelace", "+1 222 222 2222");
    assertNotSame(first, second);
    assertEquals("+1 111 111 1111", first.getPhone());
    assertEquals("+1 222 222 2222", second.getPhone());
  }

  @Test
  void toString_handlesEmptyPhone() {
    Contact noPhone = new Contact("Ada Lovelace", "");
    assertEquals("", noPhone.getPhone());
    assertEquals("Ada Lovelace | ", noPhone.toString());
  }
}