package org.scip_code.scip_java.aggregator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.scip_code.scip.Index;

/** Checks that {@link ScipWriter} closes the temp file it writes (#1066). */
class ScipWriterTest {

  private static ScipAggregatorOptions options(Path output) {
    return new ScipAggregatorOptions(
        List.of(),
        output,
        output.getParent(),
        new ScipAggregatorReporter() {},
        null,
        false,
        List.of(),
        false,
        false,
        false);
  }

  /**
   * Number of open file descriptors of this process that point at a path containing {@code part}.
   */
  private static long openDescriptors(String part) throws IOException {
    try (Stream<Path> fds = Files.list(Path.of("/proc/self/fd"))) {
      return fds.filter(
              fd -> {
                try {
                  return Files.readSymbolicLink(fd).toString().contains(part);
                } catch (IOException e) {
                  return false;
                }
              })
          .count();
    }
  }

  @Test
  void buildClosesTheTempFile(@TempDir Path dir) throws IOException {
    Path output = dir.resolve("index.scip");
    ScipWriter writer = new ScipWriter(options(output));
    writer.emitTyped(Index.newBuilder().build());
    writer.build();

    assertTrue(Files.exists(output));
    assertEquals(0, openDescriptors("scip-aggregator"), "temp file still open after build()");
  }

  @Test
  void closeClosesTheTempFile(@TempDir Path dir) throws IOException {
    Path output = dir.resolve("index.scip");
    ScipWriter writer = new ScipWriter(options(output));
    writer.close();

    assertEquals(0, openDescriptors("scip-aggregator"), "temp file still open after close()");
  }
}
