package nyla.solutions.core.util.text;

import nyla.solutions.core.io.IO;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class TextEditorTest {

    private final TextEditor subject = new TextEditor();

    @Test
    void appendNewLine_noChange() {
        var line = IO.newline();

        var actual = subject.appendNewLine(line);
        assertThat(actual).isEqualTo(line);
    }

    @Test
    void appendNewLine() {
        var line = "Junit";

        var actual = subject.appendNewLine(line);
        assertThat(actual).isEqualTo(line+IO.newline());
    }

    @Test
    void removeNewLines() {

        var line = "Junit\r\n";

        var actual = subject.removeNewLines(line, "");
        assertThat(actual).isEqualTo("Junit");
    }

    @Test
    void newlineToCrLf() {
        var line = IO.newline();
        var actual = subject.newlineToCrLf(line);
    }

    @Test
    void replace() {
    }

    @Test
    void initCaps() {
    }

    @Test
    void replaceFirstRegExpWith() {
    }

    @Test
    void replaceForRegExprWith() {
    }

    @Test
    void trim() {
    }
}