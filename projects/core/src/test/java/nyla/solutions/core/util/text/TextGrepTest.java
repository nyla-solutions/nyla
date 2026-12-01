package nyla.solutions.core.util.text;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class TextGrepTest {

    private final TextGrep subject = new TextGrep();

    @Test
    void grepText_empty() {
        assertThat(subject.grepText(null, null)).isEmpty();

        assertThat(subject.grepText("", null)).isEmpty();

        assertThat(subject.grepText(null, "")).isEmpty();
    }

    @Test
    void grepText_first() {

        var text = """ 
                This is line 1
                But line two has this 2
                But line two has this 2
                """;

        var actual = subject.grepText(".*line.*2",text);
        assertThat(actual).isEqualTo("But line two has this 2");
    }

    @Test
    void grepAllTexts() {

        var text = """ 
                This is line 1
                But line two has this 2
                But line three has this 2
                """;

        var actual = subject.grepAllTexts(".*line.*2",text);
        assertThat(actual).isEqualTo(
                Arrays.asList("But line two has this 2",
                "But line three has this 2"));
    }
}