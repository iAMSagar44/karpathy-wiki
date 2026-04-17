package com.danvega.wiki.compile;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WikiCompilerAgentTest {

    @Test
    void buildUserMessage_singleFile() {
        Path path = Path.of("raw/foo.md");
        String msg = WikiCompilerAgent.buildUserMessage(List.of(path));

        assertThat(msg).contains(path.toAbsolutePath().toString());
        assertThat(msg).contains("new or have changed");
    }

    @Test
    void buildUserMessage_multipleFiles() {
        String msg = WikiCompilerAgent.buildUserMessage(List.of(
                Path.of("raw/a.md"),
                Path.of("raw/b.md"),
                Path.of("raw/c.md")));

        int a = msg.indexOf("a.md");
        int b = msg.indexOf("b.md");
        int c = msg.indexOf("c.md");
        assertThat(a).isPositive();
        assertThat(a).isLessThan(b);
        assertThat(b).isLessThan(c);
    }

    @Test
    void buildUserMessage_includesFullAbsolutePath() {
        Path path = Path.of("raw/sub/foo.md");
        String msg = WikiCompilerAgent.buildUserMessage(List.of(path));

        assertThat(msg).contains(path.toAbsolutePath().toString());
    }
}
