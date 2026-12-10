load("@contrib_rules_jvm//java:defs.bzl", "java_junit5_test")
load("@rules_jvm_external//:defs.bzl", "artifact")

# Bazel 7's java_test always appends -Djava.security.manager=allow for runtimes >= 17, last on the command line, and
# JDK 24+ refuses to start with it. Skip the test (it is only compiled by the build) with a JDK 25 runtime until the
# examples move to Bazel 8, whose rules_java stops adding the flag for runtimes >= 24.
config_setting(
    name = "runtime_25",
    values = {"java_runtime_version": "remotejdk_25"},
)

java_junit5_test(
    name = "ExampleTest",
    srcs = ["ExampleTest.java"],
    target_compatible_with = select({
        ":runtime_25": ["@platforms//:incompatible"],
        "//conditions:default": [],
    }),
    test_class = "example.test.ExampleTest",
    runtime_deps = [
        artifact("org.junit.jupiter:junit-jupiter-engine"),
    ],
    deps = [
        artifact("org.junit.jupiter:junit-jupiter-api"),
        artifact("org.junit.platform:junit-platform-launcher"),
        artifact("org.junit.platform:junit-platform-reporting"),
    ],
)
