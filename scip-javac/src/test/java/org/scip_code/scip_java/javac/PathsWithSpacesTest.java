package org.scip_code.scip_java.javac;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * javac splits the {@code -Xplugin:} value on whitespace, so a {@code -sourceroot:} or {@code
 * -targetroot:} path that contains a space reaches the plugin in pieces. A project under a
 * directory such as macOS's {@code ~/Library/Application Support} could not be indexed.
 */
class PathsWithSpacesTest {

  @Test
  void sourcerootAndTargetrootWithSpaces(@TempDir Path tmp) throws IOException {
    Path sourceroot =
        Files.createDirectories(tmp.resolve("Application Support").resolve("my proj"));
    Path targetroot = sourceroot.resolve("build").resolve("scip targetroot");
    TestCompiler compiler =
        new TestCompiler(
            TestCompiler.PROCESSOR_PATH, Collections.emptyList(), targetroot, sourceroot);

    CompileResult result =
        compiler.compile(
            Collections.singletonList(
                new VirtualFile(
                    "example/Example.java", "package example;\npublic class Example{}")),
            Arrays.asList(
                "-Xplugin:scip -sourceroot:" + sourceroot + " -targetroot:" + targetroot,
                "-d",
                tmp.resolve("classes").toString()));

    assertTrue(result.isSuccess, () -> "compilation should succeed:\n" + result.stdout);
    assertEquals(1, result.documents.size(), () -> "expected one SCIP document:\n" + result.stdout);
    assertEquals("example/Example.java", result.documents.get(0).getRelativePath());
  }

  /** Split the way javac splits the {@code -Xplugin:} value, then parse. */
  private static ScipJavacOptions parseAsJavacSplits(String pluginArguments) {
    return ScipJavacOptions.parse(pluginArguments.split("\\s+"), null);
  }

  @Test
  void flagsAfterAPathWithSpacesAreStillFlags(@TempDir Path tmp) throws IOException {
    Path sourceroot = Files.createDirectories(tmp.resolve("my proj"));
    Path targetroot = tmp.resolve("scip out");

    ScipJavacOptions options =
        parseAsJavacSplits(
            "-targetroot:" + targetroot + " -sourceroot:" + sourceroot + " -text:on");

    assertEquals(Collections.emptyList(), options.errors);
    assertEquals(sourceroot.normalize(), options.sourceroot);
    assertEquals(targetroot, options.targetroot);
    assertTrue(options.includeText);
  }

  @Test
  void aValueWithoutAFlagIsStillUnknown() {
    List<String> errors =
        parseAsJavacSplits("stray -sourceroot:/project -targetroot:/project/out").errors;

    assertEquals(1, errors.size(), () -> "errors: " + errors);
    assertTrue(errors.get(0).startsWith("unknown flag 'stray'"), () -> "errors: " + errors);
  }
}
