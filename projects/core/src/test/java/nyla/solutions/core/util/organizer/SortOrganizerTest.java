package nyla.solutions.core.util.organizer;

import nyla.solutions.core.security.user.data.UserProfile;
import nyla.solutions.core.util.BeanComparator;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class SortOrganizerTest {

    private final SortOrganizer subject = new SortOrganizer();

    @Test
    void sortByJavaBeanProperty() {
        var expectedEmail = "A";
        Collection<UserProfile> users = List.of(UserProfile.builder()
                        .email("Z")
                .build(),
                UserProfile.builder()
                        .email("F")
                        .build(),
                UserProfile.builder()
                        .email(expectedEmail)
                        .build()
                );

        var actual = subject.sortByJavaBeanProperty("email",users);
        assertThat(actual.iterator().next().getEmail()).isEqualTo(expectedEmail);
    }

    @Test
    void sortByValue() {
        Map<String, UserProfile> map =
                Map.of("email", UserProfile.builder().build());
        var actual = subject.sortByValue(map,BeanComparator.builder()
                .property("email")
                .descending(true)
                .build());

    }

    @Test
    void testSortByJavaBeanProperty() {
    }
}