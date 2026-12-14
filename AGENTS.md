# cross-compile-example

The supported Scala versions live only in `bin/check-scala-versions`.
Change that script in the same commit that changes `ScalaBinaryVersion` defaults in scalajs-gradle.
The dependency-updates run must not rewrite the script.
The local and CI command is `./bin/check-scala-versions`.
`scalajs-gradle` runs this script as part of its gate.
The script runs `./gradlew clean build` once per Scala version, and each pass cleans.
A CI run of one build is about 7 to 9 minutes.
Wait 30 minutes for each pass.
Block the shell for that pass.
When the shell timeout is in milliseconds, that is 1800000.
A return at 10 minutes or at 15 minutes is not the result of that pass.
Master requires a pull request.
A direct push can still be accepted.
That bypass is not how changes land.
