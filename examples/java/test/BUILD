load("@contrib_rules_jvm//java:defs.bzl", "java_junit5_test")
load("@rules_jvm_external//:defs.bzl", "artifact")

# contrib_rules_jvm adds -Djava.security.manager=allow unless a java.security.manager flag is set, and JDK 24+ refuses
# to start with it. The macro reads jvm_flags in Starlark, so it cannot take a select(): there are two otherwise
# identical test targets instead, and //... skips the one that is incompatible with the selected runtime.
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

# "disallow" is the default since JDK 18, and JDK 24+ still accepts it
java_junit5_test(
    name = "ExampleTest25",
    srcs = ["ExampleTest.java"],
    jvm_flags = ["-Djava.security.manager=disallow"],
    target_compatible_with = select({
        ":runtime_25": [],
        "//conditions:default": ["@platforms//:incompatible"],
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
