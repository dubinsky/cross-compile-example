# cross-compile-example

The supported Scala versions live only in `bin/check-scala-versions`.
Change that script in the same commit that changes `ScalaBinaryVersion` defaults in scalajs-gradle.
The dependency-updates run must not rewrite the script.
The local and CI command is `./bin/check-scala-versions`.
`scalajs-gradle` runs this script as part of its gate.
Master requires a pull request.
A direct push can still be accepted.
That bypass is not how changes land.
