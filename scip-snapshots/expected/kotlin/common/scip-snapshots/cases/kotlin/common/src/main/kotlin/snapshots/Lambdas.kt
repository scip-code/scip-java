  package snapshots
//        ^^^^^^^^^ reference scip-java maven . . snapshots/
  
//⌄ enclosing_range_start scip-java maven . . snapshots/x.
//⌄ enclosing_range_start scip-java maven . . snapshots/getX().
//                                               ⌄ enclosing_range_start local 0
//                                                  ⌄ enclosing_range_start local 1
  val x = arrayListOf<String>().forEachIndexed { i, s -> println("$i $s") }
//    ^ definition scip-java maven . . snapshots/x.
//      kind Property
//      display_name x
//      signature_documentation
//      > public final val x: Unit
//      enclosing_symbol scip-java maven . . snapshots/
//    ^ definition scip-java maven . . snapshots/getX().
//      kind Method
//      display_name x
//      signature_documentation
//      > public get(): Unit
//      enclosing_symbol scip-java maven . . snapshots/x.
//        ^^^^^^^^^^^ reference scip-java maven . . kotlin/collections/arrayListOf().
//                    ^^^^^^ reference scip-java maven . . kotlin/String#
//                              ^^^^^^^^^^^^^^ reference scip-java maven . . kotlin/collections/Iterable#forEachIndexed().
//                                               ^ definition local 0
//                                                 kind Parameter
//                                                 display_name i
//                                                 signature_documentation
//                                                 > i: Int
//                                                  ^ definition local 1
//                                                    kind Parameter
//                                                    display_name s
//                                                    signature_documentation
//                                                    > s: String
//                                                       ^^^^^^^ reference scip-java maven . . kotlin/io/println().
//                                                                 ^ reference local 0
//                                                                    ^ reference local 1
//                                               ⌃ enclosing_range_end local 0
//                                                  ⌃ enclosing_range_end local 1
//                                                                        ⌃ enclosing_range_end scip-java maven . . snapshots/x.
//                                                                        ⌃ enclosing_range_end scip-java maven . . snapshots/getX().
  
//⌄ enclosing_range_start scip-java maven . . snapshots/y.
//⌄ enclosing_range_start scip-java maven . . snapshots/getY().
  val y = "fdsa".run { this.toByteArray() }
//    ^ definition scip-java maven . . snapshots/y.
//      kind Property
//      display_name y
//      signature_documentation
//      > public final val y: ByteArray
//      enclosing_symbol scip-java maven . . snapshots/
//    ^ definition scip-java maven . . snapshots/getY().
//      kind Method
//      display_name y
//      signature_documentation
//      > public get(): ByteArray
//      enclosing_symbol scip-java maven . . snapshots/y.
//               ^^^ reference scip-java maven . . kotlin/run(+1).
//                          ^^^^^^^^^^^ reference scip-java maven . . kotlin/text/String#toByteArray().
//                                        ⌃ enclosing_range_end scip-java maven . . snapshots/y.
//                                        ⌃ enclosing_range_end scip-java maven . . snapshots/getY().
  
//⌄ enclosing_range_start scip-java maven . . snapshots/z.
//⌄ enclosing_range_start scip-java maven . . snapshots/getZ().
//              ⌄ enclosing_range_start local 2
  val z = y.let { it.size }
//    ^ definition scip-java maven . . snapshots/z.
//      kind Property
//      display_name z
//      signature_documentation
//      > public final val z: Int
//      enclosing_symbol scip-java maven . . snapshots/
//    ^ definition scip-java maven . . snapshots/getZ().
//      kind Method
//      display_name z
//      signature_documentation
//      > public get(): Int
//      enclosing_symbol scip-java maven . . snapshots/z.
//        ^ reference scip-java maven . . snapshots/y.
//        ^ reference scip-java maven . . snapshots/getY().
//          ^^^ reference scip-java maven . . kotlin/let().
//              ^^^^^^^^^^^ definition local 2
//                          kind Parameter
//                          display_name it
//                          signature_documentation
//                          > it: ByteArray
//                ^^ reference local 2
//                   ^^^^ reference scip-java maven . . kotlin/ByteArray#size.
//                   ^^^^ reference scip-java maven . . kotlin/ByteArray#getSize().
//                        ⌃ enclosing_range_end scip-java maven . . snapshots/z.
//                        ⌃ enclosing_range_end scip-java maven . . snapshots/getZ().
//                        ⌃ enclosing_range_end local 2
  
//⌄ enclosing_range_start scip-java maven . . snapshots/useLambda().
  fun useLambda() {
//    ^^^^^^^^^ definition scip-java maven . . snapshots/useLambda().
//              kind Method
//              display_name useLambda
//              signature_documentation
//              > public final fun useLambda(): Unit
//              enclosing_symbol scip-java maven . . snapshots/
//    ⌄ enclosing_range_start local 3
//              ⌄ enclosing_range_start local 4
      val f = { n: Int -> n * 2 }
//        ^ definition local 3
//          kind Property
//          display_name f
//          signature_documentation
//          > local val f: (Int) -> Int
//          enclosing_symbol scip-java maven . . snapshots/useLambda().
//              ^ definition local 4
//                kind Parameter
//                display_name n
//                signature_documentation
//                > n: Int
//                 ^^^ reference scip-java maven . . kotlin/Int#
//                        ^ reference local 4
//                          ^ reference scip-java maven . . kotlin/Int#times(+2).
//                   ⌃ enclosing_range_end local 4
//                              ⌃ enclosing_range_end local 3
  }
//⌃ enclosing_range_end scip-java maven . . snapshots/useLambda().
  
