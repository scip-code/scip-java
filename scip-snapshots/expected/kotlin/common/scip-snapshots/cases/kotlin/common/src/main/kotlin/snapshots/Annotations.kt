  package snapshots
//        ^^^^^^^^^ reference scip-java maven . . snapshots/
  
//⌄ enclosing_range_start scip-java maven . . snapshots/Tagged#
  @Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION)
// ^^^^^^ reference scip-java maven . . kotlin/annotation/Target#
//        ^^^^^^^^^^^^^^^^ reference scip-java maven . . kotlin/annotation/AnnotationTarget#
//                         ^^^^^ reference scip-java maven . . kotlin/annotation/AnnotationTarget#CLASS.
//                                ^^^^^^^^^^^^^^^^ reference scip-java maven . . kotlin/annotation/AnnotationTarget#
//                                                 ^^^^^^^^ reference scip-java maven . . kotlin/annotation/AnnotationTarget#FUNCTION.
//                 ⌄ enclosing_range_start scip-java maven . . snapshots/Tagged#`<init>`().
//                        ⌄ enclosing_range_start scip-java maven . . snapshots/Tagged#`<init>`().(tag)
//                        ⌄ enclosing_range_start scip-java maven . . snapshots/Tagged#tag.
//                        ⌄ enclosing_range_start scip-java maven . . snapshots/Tagged#getTag().
  annotation class Tagged(val tag: String)
//                 ^^^^^^ definition scip-java maven . . snapshots/Tagged#
//                        kind Class
//                        display_name Tagged
//                        signature_documentation
//                        > @Target(...) public final annotation class Tagged : Annotation
//                        enclosing_symbol scip-java maven . . snapshots/
//                        relationship scip-java maven . . kotlin/Annotation# implementation
//                 ^^^^^^ definition scip-java maven . . snapshots/Tagged#`<init>`().
//                        kind Constructor
//                        display_name Tagged
//                        signature_documentation
//                        > public constructor(tag: String): Tagged
//                        enclosing_symbol scip-java maven . . snapshots/Tagged#
//                            ^^^ definition scip-java maven . . snapshots/Tagged#`<init>`().(tag)
//                                kind Parameter
//                                display_name tag
//                                signature_documentation
//                                > tag: String
//                                enclosing_symbol scip-java maven . . snapshots/Tagged#`<init>`().
//                            ^^^ definition scip-java maven . . snapshots/Tagged#tag.
//                                kind Property
//                                display_name tag
//                                signature_documentation
//                                > public final val tag: String
//                                enclosing_symbol scip-java maven . . snapshots/Tagged#
//                            ^^^ reference scip-java maven . . snapshots/Tagged#`<init>`().(tag)
//                            ^^^ definition scip-java maven . . snapshots/Tagged#getTag().
//                                kind Method
//                                display_name tag
//                                signature_documentation
//                                > public get(): String
//                                enclosing_symbol scip-java maven . . snapshots/Tagged#tag.
//                                 ^^^^^^ reference scip-java maven . . kotlin/String#
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Tagged#`<init>`().(tag)
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Tagged#tag.
//                                      ⌃ enclosing_range_end scip-java maven . . snapshots/Tagged#getTag().
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Tagged#
//                                       ⌃ enclosing_range_end scip-java maven . . snapshots/Tagged#`<init>`().
  
//⌄ enclosing_range_start scip-java maven . . snapshots/AnnotatedService#
//⌄ enclosing_range_start scip-java maven . . snapshots/AnnotatedService#`<init>`().
  @Tagged("service")
// ^^^^^^ reference scip-java maven . . snapshots/Tagged#
  class AnnotatedService {
//      ^^^^^^^^^^^^^^^^ definition scip-java maven . . snapshots/AnnotatedService#
//                       kind Class
//                       display_name AnnotatedService
//                       signature_documentation
//                       > @Tagged(...) public final class AnnotatedService : Any
//                       enclosing_symbol scip-java maven . . snapshots/
//      ^^^^^^^^^^^^^^^^ definition scip-java maven . . snapshots/AnnotatedService#`<init>`().
//                       kind Constructor
//                       display_name AnnotatedService
//                       signature_documentation
//                       > public constructor(): AnnotatedService
//                       enclosing_symbol scip-java maven . . snapshots/AnnotatedService#
//    ⌄ enclosing_range_start scip-java maven . . snapshots/AnnotatedService#run().
      @Tagged("run")
//     ^^^^^^ reference scip-java maven . . snapshots/Tagged#
      fun run(): String = "running"
//        ^^^ definition scip-java maven . . snapshots/AnnotatedService#run().
//            kind Method
//            display_name run
//            signature_documentation
//            > @Tagged(...) public final fun run(): String
//            enclosing_symbol scip-java maven . . snapshots/AnnotatedService#
//               ^^^^^^ reference scip-java maven . . kotlin/String#
//                                ⌃ enclosing_range_end scip-java maven . . snapshots/AnnotatedService#run().
  }
//⌃ enclosing_range_end scip-java maven . . snapshots/AnnotatedService#
//⌃ enclosing_range_end scip-java maven . . snapshots/AnnotatedService#`<init>`().
  
