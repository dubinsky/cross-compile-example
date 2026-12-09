package example

import scalaprops.{Property, Scalaprops}

object ScalapropsScalaJSTest extends Scalaprops {
  property("revAndRevIsOriginal") = Property.forAll { (xs: List[Int]) => xs.reverse.reverse == xs }
  property("ignored") = Property.forAll { (xs: List[Int]) => xs.isEmpty }.ignore("ignore a test")
}
