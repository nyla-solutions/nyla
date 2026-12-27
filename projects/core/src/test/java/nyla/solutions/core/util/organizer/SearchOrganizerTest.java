package nyla.solutions.core.util.organizer;

import nyla.solutions.core.data.Property;
import nyla.solutions.core.security.user.data.UserProfile;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class SearchOrganizerTest {

    private final SearchOrganizer subject = new SearchOrganizer();

    @Test
    void findValueByKeyWithDefault() {
        Map<?, ?> map = Map.of("key", "value");
        var key = "invalid";
        var defaultValue = "default";
        var actual = subject.findValueByKeyWithDefault(map,key,defaultValue);

        assertEquals(defaultValue,actual);

    }

    @Test
    void findValueByKeyWithDefault_notDefault() {
        var expected = "expected";
        Map<?, ?> map = Map.of("key", expected);
        var key = "key";
        var defaultValue = "default";
        var actual = subject.findValueByKeyWithDefault(map,key,defaultValue);

        assertEquals(expected,actual);

    }

    @Test
    void findByTextIgnoreCase() {

        var expected = "VALUE23";
        var collection = List.of("a", "b", "c", "d", "e", "f", "g", expected);
        var actual = subject.findByTextIgnoreCase(collection,expected.toUpperCase());

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void isIntegerIn() {
        Integer[] ints = new Integer[]{1,2,3,4,5,6,7,8,9,10};
        assertTrue(subject.isIntegerIn(3,ints));
        assertFalse(subject.isIntegerIn(33,ints));
    }

    @Test
    void isStringIn() {
        assertTrue(subject.isStringIn("b","b","c","d","e","f","g"));
        assertFalse(subject.isStringIn("a","b","c","d","e","f","g"));
    }

    @Test
    void doesListContainData() {
        var expected = UserProfile.builder()
                .firstName("expectedFirstName")
                .email("expectedEmail")
                .build();

        UserProfile[] objects = new  UserProfile[]{
                expected,
                UserProfile.builder().firstName("joe").build()
        };

        assertTrue(subject.doesListContainData(
                objects,Map.of("firstName", expected.getFirstName())));

        assertTrue(subject.doesListContainData(
                objects,Map.of("email", expected.getEmail())));

        assertFalse(subject.doesListContainData(
                objects,Map.of("email", "Invalid")));

    }

    @Test
    void doesMapContainData() {
        var expectedKey = "email";
        var expectedValue = UserProfile
                .builder().email("expected").build();

        var map = Map.of("1",UserProfile
                .builder().email("1").build(),
                expectedKey,expectedValue);

        assertTrue(subject.doesMapContainData(map,
                Map.of(expectedKey,expectedValue)));

        assertFalse(subject.doesMapContainData(map,
                Map.of(expectedKey,"invalid")));
    }

    @Test
    void findPropertyByName() {
        String name = "key2";

        Property.PropertyBuilder<String,String > builder = Property.builder();

        Property<String,String> p1 = builder
                .key("key1")
                .value("value1")
                .build();

        Property<String,String> p2 = builder
                .key("key2")
                .value("value2")
                .build();


        Collection<Property<String,String>> properties =
                List.of(p1,p2);

        var actual = subject.findPropertyByName(name,properties);
        assertThat(actual).isEqualTo(p2);

    }

    @Test
    void findMapValuesByKey() {
        var actual = subject.findMapValuesByKey(List.of("b","c"),
                Map.of("key", "value",
                        "a", "a",
                        "b", "b"));

        assertThat(actual.size()).isEqualTo(1);

         actual = subject.findMapValuesByKey(List.of("invalid","invalid3"),
                Map.of("key", "value",
                        "a", "a",
                        "b", "b"));

        assertThat(actual).isEmpty();
    }
}