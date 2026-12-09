package example

import hedgehog.{Gen, Property, Range, Syntax}
import hedgehog.runner.{Properties, Test, property}

object HedgehogScalaNativeTest extends Properties {
  def tests: List[Test] =
    List(
      property("sq", sq)
    )

  def sq: Property = for {
    n <- Gen.int(Range.linear(0, 1000)).forAll
  } yield SharedLibrary.instance.sq(n) ==== n*n
}
