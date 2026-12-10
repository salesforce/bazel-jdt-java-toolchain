package(default_visibility = ["//visibility:public"])

load(
    "@bazel_tools//tools/jdk:default_java_toolchain.bzl",
    "PREBUILT_TOOLCHAIN_CONFIGURATION",
    "default_java_toolchain"
)

# javac must run on a JDK at least as recent as the runtime it compiles for, otherwise it stays on remotejdk_21
config_setting(
    name = "runtime_25",
    values = {"java_runtime_version": "remotejdk_25"},
)

# define a custom javac toolchain because we want to build with a different set of javacopts
RELEASES = (11, 17, 21, 25)

[
    default_java_toolchain(
        name = "my_verbose_javac_example_%d" % release,
        configuration = PREBUILT_TOOLCHAIN_CONFIGURATION,
        java_runtime = select({
            ":runtime_25": "@rules_java//toolchains:remotejdk_25",
            "//conditions:default": "@rules_java//toolchains:remotejdk_21",
        }),
        misc = [
            "-Xlint:all",  # turn on warning, which should give us an indicator javac is used,
        ],
        source_version = "%s" % release,
        target_version = "%s" % release,
    )
    for release in RELEASES
]
