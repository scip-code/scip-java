package org.scip_code.scip_java.gradle;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Picks the compile tasks that {@code scipCompileAll} runs in an Android module.
 *
 * <p>AGP names its compile tasks after variants ({@code compileFreeDebugKotlin}) rather than source
 * sets, so the {@code compileJava}/{@code compileKotlin} triggers of JVM projects do not exist
 * there. Every variant compiles the module's main sources, and the indexer writes a document for
 * each compilation, so compiling all of them would index those sources once per variant. One
 * variant is compiled instead: a debug one if there is one, the first by name otherwise, with its
 * unit tests, instrumented tests and test fixtures.
 */
final class AndroidCompileTasks {

  /** {@code compile<Variant>[<Component>](Kotlin|JavaWithJavac)}. */
  private static final Pattern COMPILE_TASK =
      Pattern.compile(
          "compile([A-Z]\\w*?)(UnitTest|AndroidTest|TestFixtures)?(Kotlin|JavaWithJavac)");

  private AndroidCompileTasks() {}

  /** The compile tasks of one variant among {@code taskNames}, sorted; empty if there are none. */
  static List<String> select(Collection<String> taskNames) {
    Map<String, List<String>> tasksByVariant = new TreeMap<>();
    for (String name : taskNames) {
      Matcher matcher = COMPILE_TASK.matcher(name);
      if (matcher.matches()) {
        tasksByVariant.computeIfAbsent(matcher.group(1), variant -> new ArrayList<>()).add(name);
      }
    }
    if (tasksByVariant.isEmpty()) {
      return List.of();
    }
    String variant =
        tasksByVariant.keySet().stream()
            .filter(name -> name.endsWith("Debug"))
            .findFirst()
            .orElse(tasksByVariant.keySet().iterator().next());
    List<String> tasks = new ArrayList<>(tasksByVariant.get(variant));
    tasks.sort(null);
    return tasks;
  }
}
