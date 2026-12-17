# cross-compile-example

The Scala versions live in `settings.gradle`.
They are the `versionDefault` values of `ScalaBinaryVersion` in scalajs-gradle.
Change that map in the same commit that changes those defaults.
The dependency-updates run must not rewrite the map.
The local and CI command is `./gradlew build`.
One invocation builds every Scala version.
Wait 60 minutes.
Block the shell for that command.
When the shell timeout is in milliseconds, that is 3600000.
A return at 10 minutes or at 15 minutes is not the result.
If the build is still running, wait again until Gradle prints `BUILD SUCCESSFUL` or `BUILD FAILED`.
Master requires a pull request.
A direct push can still be accepted.
That bypass is not how changes land.
