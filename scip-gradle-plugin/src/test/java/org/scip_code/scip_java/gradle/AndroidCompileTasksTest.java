package org.scip_code.scip_java.gradle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Task names as AGP 9.2 registers them. See {@link AndroidCompileTasks} for why one variant is
 * compiled.
 */
class AndroidCompileTasksTest {

  @Test
  void compilesTheDebugVariantAndItsTests() {
    List<String> tasks =
        List.of(
            "assembleDebug",
            "compileDebugAidl",
            "compileDebugAndroidTestJavaWithJavac",
            "compileDebugAndroidTestKotlin",
            "compileDebugAndroidTestSources",
            "compileDebugArtProfile",
            "compileDebugJavaWithJavac",
            "compileDebugKotlin",
            "compileDebugShaders",
            "compileDebugSources",
            "compileDebugUnitTestJavaWithJavac",
            "compileDebugUnitTestKotlin",
            "compileLint",
            "compileReleaseJavaWithJavac",
            "compileReleaseKotlin",
            "compileReleaseUnitTestKotlin",
            "kspDebugKotlin");

    assertEquals(
        List.of(
            "compileDebugAndroidTestJavaWithJavac",
            "compileDebugAndroidTestKotlin",
            "compileDebugJavaWithJavac",
            "compileDebugKotlin",
            "compileDebugUnitTestJavaWithJavac",
            "compileDebugUnitTestKotlin"),
        AndroidCompileTasks.select(tasks));
  }

  @Test
  void withProductFlavorsCompilesOneDebugVariant() {
    List<String> tasks =
        List.of(
            "compilePaidDebugKotlin",
            "compilePaidDebugUnitTestKotlin",
            "compileFreeReleaseKotlin",
            "compileFreeDebugKotlin",
            "compileFreeDebugJavaWithJavac",
            "compileFreeDebugUnitTestKotlin",
            "compileFreeDebugAndroidTestKotlin");

    assertEquals(
        List.of(
            "compileFreeDebugAndroidTestKotlin",
            "compileFreeDebugJavaWithJavac",
            "compileFreeDebugKotlin",
            "compileFreeDebugUnitTestKotlin"),
        AndroidCompileTasks.select(tasks));
  }

  @Test
  void prefersDebugOverAVariantThatSortsFirst() {
    List<String> tasks =
        List.of(
            "compileDemoBenchmarkKotlin",
            "compileDemoDebugKotlin",
            "compileDemoDebugUnitTestKotlin",
            "compileDemoReleaseKotlin",
            "compileProdDebugKotlin");

    assertEquals(
        List.of("compileDemoDebugKotlin", "compileDemoDebugUnitTestKotlin"),
        AndroidCompileTasks.select(tasks));
  }

  @Test
  void aBuildTypeNamedAfterDebugIsAnotherVariant() {
    List<String> tasks =
        List.of(
            "compileDebugKotlin",
            "compileDebugMinifiedKotlin",
            "compileDebugMinifiedUnitTestKotlin",
            "compileDebugUnitTestKotlin");

    assertEquals(
        List.of("compileDebugKotlin", "compileDebugUnitTestKotlin"),
        AndroidCompileTasks.select(tasks));
  }

  @Test
  void compilesTestFixtures() {
    List<String> tasks =
        List.of(
            "compileDebugKotlin",
            "compileDebugTestFixturesJavaWithJavac",
            "compileDebugTestFixturesKotlin");

    assertEquals(
        List.of(
            "compileDebugKotlin",
            "compileDebugTestFixturesJavaWithJavac",
            "compileDebugTestFixturesKotlin"),
        AndroidCompileTasks.select(tasks));
  }

  @Test
  void withoutADebugBuildTypeCompilesTheFirstVariant() {
    List<String> tasks =
        List.of(
            "compileStagingKotlin",
            "compileReleaseUnitTestKotlin",
            "compileReleaseKotlin",
            "compileStagingUnitTestKotlin");

    assertEquals(
        List.of("compileReleaseKotlin", "compileReleaseUnitTestKotlin"),
        AndroidCompileTasks.select(tasks));
  }

  @Test
  void noCompileTasks() {
    assertEquals(List.of(), AndroidCompileTasks.select(List.of("assemble", "compileLint", "lint")));
  }
}
