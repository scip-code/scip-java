package tests

import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.TestFactory

class MavenBuildToolTest : BuildToolHarness() {

    @TestFactory
    fun tests(): List<DynamicTest> =
        listOf(
            checkBuild(
                "basic",
                fixture = "maven/basic",
                expectedScipFiles = 2,
                expectedPackages =
                    """
                    |maven:junit:junit:4.13.1
                    |maven:org.hamcrest:hamcrest-core:1.3
                    |maven:org.scip-code:example:1.0-SNAPSHOT
                    |"""
                        .trimMargin(),
            ),
            checkBuild(
                "build-command",
                fixture = "maven/basic",
                expectedScipFiles = 1,
                extraArguments = listOf("--", "compile"),
            ),
            // Regression test: javac splits the -Xplugin: value on whitespace, so
            // a project in a directory whose path has a space failed with
            // "scip-javac: unknown flag".
            // https://github.com/scip-code/scip-java/issues/1112
            checkBuild(
                "path-with-spaces",
                fixture = "maven/basic",
                expectedScipFiles = 2,
                workingDirectoryName = "working directory",
            ),
        )
}
