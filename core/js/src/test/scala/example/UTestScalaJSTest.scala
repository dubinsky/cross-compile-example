package example

import utest.{TestSuite, Tests, assert, test}

object UTestScalaJSTest extends TestSuite {
  val tests: Tests = Tests {
    test("sq") { assert(SharedLibrary.instance.sq(1) == 1) }
  }
}
