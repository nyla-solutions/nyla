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
                Map.of("z", UserProfile.builder()
                                .firstName("Z")
                        .build(),
                        "c", UserProfile.builder()
                                .firstName("c")
                                .build(),
                        "a", UserProfile.builder()
                                .firstName("a")
                                .build());

        var actual = subject.sortByValue(map,BeanComparator.builder()
                .property("firstName")
                .descending(true)
                .build());

    }

    @Test
    void testSortByJavaBeanProperty() {

        var expectedEmail = "A";
        Collection<UserProfile> users = List.of(UserProfile.builder()
                        .email("A")
                        .build(),
                UserProfile.builder()
                        .email("Z")
                        .build(),
                UserProfile.builder()
                        .email(expectedEmail)
                        .build()
        );

        var actual = subject.sortByJavaBeanProperty("email",users,false);
        assertThat(actual.iterator().next().getEmail()).isEqualTo(expectedEmail);
    }
}