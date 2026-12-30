  package snapshots
//        ^^^^^^^^^ reference scip-java maven . . snapshots/
  
//⌄ enclosing_range_start scip-java maven . . snapshots/Point#
//⌄ enclosing_range_start scip-java maven . . snapshots/Point#equals().
//⌄ enclosing_range_start scip-java maven . . snapshots/Point#equals().(other)
//⌄ enclosing_range_start scip-java maven . . snapshots/Point#hashCode().
//⌄ enclosing_range_start scip-java maven . . snapshots/Point#toString().
//           ⌄ enclosing_range_start scip-java maven . . snapshots/Point#`<init>`().
//                ⌄ enclosing_range_start scip-java maven . . snapshots/Point#copy().
//                 ⌄ enclosing_range_start scip-java maven . . snapshots/Point#`<init>`().(x)
//                 ⌄ enclosing_range_start scip-java maven . . snapshots/Point#x.
//                 ⌄ enclosing_range_start scip-java maven . . snapshots/Point#getX().
//                 ⌄ enclosing_range_start scip-java maven . . snapshots/Point#component1().
//                 ⌄ enclosing_range_start scip-java maven . . snapshots/Point#copy().(x)
//                             ⌄ enclosing_range_start scip-java maven . . snapshots/Point#`<init>`().(y)
//                             ⌄ enclosing_range_start scip-java maven . . snapshots/Point#y.
//                             ⌄ enclosing_range_start scip-java maven . . snapshots/Point#getY().
//                             ⌄ enclosing_range_start scip-java maven . . snapshots/Point#component2().
//                             ⌄ enclosing_range_start scip-java maven . . snapshots/Point#copy().(y)
  data class Point(val x: Int, val y: Int)
//           ^^^^^ definition scip-java maven . . snapshots/Point#
//                 kind Class
//                 display_name Point
//                 signature_documentation
//                 > public final data class Point : Any
//                 enclosing_symbol scip-java maven . . snapshots/
//           ^^^^^ definition scip-java maven . . snapshots/Point#`<init>`().
//                 kind Constructor
//                 display_name Point
//                 signature_documentation
//                 > public constructor(x: Int, y: Int): Point
//                 enclosing_symbol scip-java maven . . snapshots/Point#
//           ^^^^^ definition scip-java maven . . snapshots/Point#equals().
//                 kind Method
//                 display_name equals
//                 signature_documentation
//                 > public open override operator fun equals(other: Any?): Boolean
//                 enclosing_symbol scip-java maven . . snapshots/Point#
//                 relationship scip-java maven . . kotlin/Any#equals(). implementation
//           ^^^^^ definition scip-java maven . . snapshots/Point#equals().(other)
//                 kind Parameter
//                 display_name other
//                 signature_documentation
//                 > other: Any?
//                 enclosing_symbol scip-java maven . . snapshots/Point#equals().
//           ^^^^^ definition scip-java maven . . snapshots/Point#hashCode().
//                 kind Method
//                 display_name hashCode
//                 signature_documentation
//                 > public open override fun hashCode(): Int
//                 enclosing_symbol scip-java maven . . snapshots/Point#
//                 relationship scip-java maven . . kotlin/Any#hashCode(). implementation
//           ^^^^^ definition scip-java maven . . snapshots/Point#toString().
//                 kind Method
//                 display_name toString
//                 signature_documentation
//                 > public open override fun toString(): String
//                 enclosing_symbol scip-java maven . . snapshots/Point#
//                 relationship scip-java maven . . kotlin/Any#toString(). implementation
//                ^^^^^^^^^^^^^^^^^^^^^^^^ definition scip-java maven . . snapshots/Point#copy().
//                                         kind Method
//                                         display_name copy
//                                         signature_documentation
//                                         > public final fun copy(x: Int = ..., y: Int = ...): Point
//                                         > 
//                                         enclosing_symbol scip-java maven . . snapshots/Point#
//                     ^ definition scip-java maven . . snapshots/Point#`<init>`().(x)
//                       kind Parameter
//                       display_name x
//                       signature_documentation
//                       > x: Int
//                       enclosing_symbol scip-java maven . . snapshots/Point#`<init>`().
//                     ^ definition scip-java maven . . snapshots/Point#x.
//                       kind Property
//                       display_name x
//                       signature_documentation
//                       > public final val x: Int
//                       enclosing_symbol scip-java maven . . snapshots/Point#
//                     ^ reference scip-java maven . . snapshots/Point#`<init>`().(x)
//                     ^ definition scip-java maven . . snapshots/Point#getX().
//                       kind Method
//                       display_name x
//                       signature_documentation
//                       > public get(): Int
//                       enclosing_symbol scip-java maven . . snapshots/Point#x.
//                     ^ definition scip-java maven . . snapshots/Point#component1().
//                       kind Method
//                       display_name component1
//                       signature_documentation
//                       > public final operator fun component1(): Int
//                       > 
//                       enclosing_symbol scip-java maven . . snapshots/Point#
//                     ^ definition scip-java maven . . snapshots/Point#copy().(x)
//                       kind Parameter
//                       display_name x
//                       signature_documentation
//                       > x: Int = ...
//                       enclosing_symbol scip-java maven . . snapshots/Point#copy().
//                     ^ reference scip-java maven . . snapshots/Point#x.
//                     ^ reference scip-java maven . . snapshots/Point#getX().
//                        ^^^ reference scip-java maven . . kotlin/Int#
//                                 ^ definition scip-java maven . . snapshots/Point#`<init>`().(y)
//                                   kind Parameter
//                                   display_name y
//                                   signature_documentation
//                                   > y: Int
//                                   enclosing_symbol scip-java maven . . snapshots/Point#`<init>`().
//                                 ^ definition scip-java maven . . snapshots/Point#y.
//                                   kind Property
//                                   display_name y
//                                   signature_documentation
//                                   > public final val y: Int
//                                   enclosing_symbol scip-java maven . . snapshots/Point#
//                                 ^ reference scip-java maven . . snapshots/Point#`<init>`().(y)
//                                 ^ definition scip-java maven . . snapshots/Point#getY().
//                                   kind Method
//                                   display_name y
//                                   signature_documentation
//                                   > public get(): Int
//                                   enclosing_symbol scip-java maven . . snapshots/Point#y.
//                                 ^ definition scip-java maven . . snapshots/Point#component2().
//                                   kind Method
//                                   display_name component2
//                                   signature_documentation
//                                   > public final operator fun component2(): Int
//                                   > 
//                                   enclosing_symbol scip-java maven . . snapshots/Point#
//                                 ^ definition scip-java maven . . snapshots/Point#copy().(y)
//                                   kind Parameter
//                                   display_name y
//                                   signature_documentation
//                                   > y: Int = ...
//                                   enclosing_symbol scip-java maven . . snapshots/Point#copy().
//                                 ^ reference scip-java maven . . snapshots/Point#y.
//                                 ^ reference scip-java maven . . snapshots/Point#getY().
//                                    ^^^ reference scip-java maven . . kotlin/Int#
//                          ⌃ enclosing_range_end scip-java maven . . snapshots/Point#`<init>`().(x)
//                          ⌃ enclosing_range_end scip-java maven . . snapshots/Point#x.
//                          ⌃ enclosing_range_end scip-java maven . . snapshots/Point#getX().
//                          ⌃ enclosing_range_end scip-java maven . . snapshots/Point#component1().
//                          ⌃ enclosing_range_end scip-java maven . . snapshots/Point#copy().(x)
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Point#`<init>`().(y)
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Point#y.
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Point#getY().
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Point#component2().
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Point#copy().(y)
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#`<init>`().
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#equals().
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#equals().(other)
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#hashCode().
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#toString().
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Point#copy().
  
//⌄ enclosing_range_start scip-java maven . . snapshots/destructure().
  fun destructure(): Int {
//    ^^^^^^^^^^^ definition scip-java maven . . snapshots/destructure().
//                kind Method
//                display_name destructure
//                signature_documentation
//                > public final fun destructure(): Int
//                enclosing_symbol scip-java maven . . snapshots/
//                   ^^^ reference scip-java maven . . kotlin/Int#
//    ⌄ enclosing_range_start local 0
//         ⌄ enclosing_range_start local 1
//            ⌄ enclosing_range_start local 2
      val (x, y) = Point(1, 2)
//    ^^^^^^^^^^^^^^^^^^^^^^^^ definition local 0
//                             kind Property
//                             display_name <destruct>
//                             signature_documentation
//                             > local val <destruct>: Point
//                             enclosing_symbol scip-java maven . . snapshots/destructure().
//         ^ definition local 1
//           kind Property
//           display_name x
//           signature_documentation
//           > local val x: Int
//           enclosing_symbol scip-java maven . . snapshots/destructure().
//         ^ reference scip-java maven . . snapshots/Point#component1().
//         ^ reference local 0
//            ^ definition local 2
//              kind Property
//              display_name y
//              signature_documentation
//              > local val y: Int
//              enclosing_symbol scip-java maven . . snapshots/destructure().
//            ^ reference scip-java maven . . snapshots/Point#component2().
//            ^ reference local 0
//                 ^^^^^ reference scip-java maven . . snapshots/Point#`<init>`().
//         ⌃ enclosing_range_end local 1
//            ⌃ enclosing_range_end local 2
//                           ⌃ enclosing_range_end local 0
//    ⌄ enclosing_range_start local 3
      val labeled = listOf(Point(3, 4) to "label")
//        ^^^^^^^ definition local 3
//                kind Property
//                display_name labeled
//                signature_documentation
//                > local val labeled: List<Pair<Point, String>>
//                enclosing_symbol scip-java maven . . snapshots/destructure().
//                  ^^^^^^ reference scip-java maven . . kotlin/collections/listOf().
//                         ^^^^^ reference scip-java maven . . snapshots/Point#`<init>`().
//                                     ^^ reference scip-java maven . . kotlin/to().
//                                               ⌃ enclosing_range_end local 3
//    ⌄ enclosing_range_start local 4
//                                ⌄ enclosing_range_start local 5
//                                 ⌄ enclosing_range_start local 6
//                                        ⌄ enclosing_range_start local 7
      val total = labeled.sumOf { (point, label) -> point.x + label.length }
//        ^^^^^ definition local 4
//              kind Property
//              display_name total
//              signature_documentation
//              > local val total: Int
//              enclosing_symbol scip-java maven . . snapshots/destructure().
//                ^^^^^^^ reference local 3
//                        ^^^^^ reference scip-java maven . . kotlin/collections/Iterable#sumOf(+3).
//                                ^^^^^^^^^^^^^^ definition local 5
//                                               kind Parameter
//                                               display_name <destruct>
//                                               signature_documentation
//                                               > <destruct>: Pair<Point, String>
//                                 ^^^^^ definition local 6
//                                       kind Property
//                                       display_name point
//                                       signature_documentation
//                                       > local val point: Point
//                                 ^^^^^ reference scip-java maven . . kotlin/Pair#component1().
//                                 ^^^^^ reference local 5
//                                        ^^^^^ definition local 7
//                                              kind Property
//                                              display_name label
//                                              signature_documentation
//                                              > local val label: String
//                                        ^^^^^ reference scip-java maven . . kotlin/Pair#component2().
//                                        ^^^^^ reference local 5
//                                                  ^^^^^ reference local 6
//                                                        ^ reference scip-java maven . . snapshots/Point#x.
//                                                        ^ reference scip-java maven . . snapshots/Point#getX().
//                                                          ^ reference scip-java maven . . kotlin/Int#plus(+2).
//                                                            ^^^^^ reference local 7
//                                                                  ^^^^^^ reference scip-java maven . . kotlin/String#length.
//                                                                  ^^^^^^ reference scip-java maven . . kotlin/String#getLength().
//                                     ⌃ enclosing_range_end local 6
//                                            ⌃ enclosing_range_end local 7
//                                             ⌃ enclosing_range_end local 5
//                                                                         ⌃ enclosing_range_end local 4
      return x + y + total
//           ^ reference local 1
//             ^ reference scip-java maven . . kotlin/Int#plus(+2).
//               ^ reference local 2
//                 ^ reference scip-java maven . . kotlin/Int#plus(+2).
//                   ^^^^^ reference local 4
  }
//⌃ enclosing_range_end scip-java maven . . snapshots/destructure().
  
