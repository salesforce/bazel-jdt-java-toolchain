# Eclipse Java Compiler

We are using a patched version of ECJ 3.47.0 (Eclipse 4.41) to incorporate fixes for:

* None at this time

As well as additional modification to support:

* Collection of used dependencies during compilation (`FileSystem.nameEnvironmentListener`, `FileSystem.ClasspathAnswer`, see commit history)
* Compiling against the JDK 21 API: the `javax.lang.model` methods added in later JDKs
  (`Elements.getDocCommentKind`, no `@Override` on `Elements.getEnumConstantBody` and `Types.stripAnnotations`)
  are dropped or not annotated in `apt/model/ElementsImpl9` and `apt/model/TypesImpl`.
  This reduces functionality of APT for those newer APIs.


## Updating

1. Download `ecjsrc-4.??.jar` ECJ source code from https://download.eclipse.org/eclipse/downloads/
   (the `org.eclipse.jdt:ecj:<version>:sources` jar from Maven Central has the same sources).
2. Extract `org` folder from source jar into this directory.
   Do a proper diff, i.e. delete files no longer part of ECJ!
3. Delete Ant compile adapter (not needed): `org/eclipse/jdt/core/JDTCompilerAdapter.java`, `org/eclipse/jdt/internal/antadapter`
4. Re-apply patches listed above. ECJ now has its own `nameEnvironmentAnswerListener`, but its answers don't
   say which classpath entry they came from, so `ClasspathAnswer` and `nameEnvironmentListener` are still needed.
5. Test and ship
