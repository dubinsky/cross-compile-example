package example

import org.specs2.Specification
import org.specs2.execute.Result

final class Specs2ScalaNativeTest extends Specification {
  def is = s2"""

  This is a specification to check the SharedLibrary

  The SharedLibrary should
    square numbers properly $sq
  """

  def sq: Result = SharedLibrary.instance.sq(1) must beEqualTo(1)
}
