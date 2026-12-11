  package minimized;
  
//⌄ enclosing_range_start scip-java maven . . minimized/MixedIndentation#
  public class MixedIndentation {
//             ^^^^^^^^^^^^^^^^ definition scip-java maven . . minimized/MixedIndentation#
//                              kind Class
//                              display_name MixedIndentation
//                              signature_documentation
//                              > public class MixedIndentation
//             ^^^^^^^^^^^^^^^^ definition scip-java maven . . minimized/MixedIndentation#`<init>`().
//                              kind Constructor
//                              display_name <init>
//                              signature_documentation
//                              > public MixedIndentation()
// ⌄ enclosing_range_start scip-java maven . . minimized/MixedIndentation#tabThenSpaceBrace().
   public void tabThenSpaceBrace() {
//             ^^^^^^^^^^^^^^^^^ definition scip-java maven . . minimized/MixedIndentation#tabThenSpaceBrace().
//                               kind Method
//                               display_name tabThenSpaceBrace
//                               signature_documentation
//                               > public void tabThenSpaceBrace()
//  ⌄ enclosing_range_start local 0
    int a = 1;
//      ^ definition local 0
//        kind Variable
//        display_name a
//        signature_documentation
//        > int a
//        enclosing_symbol scip-java maven . . minimized/MixedIndentation#tabThenSpaceBrace().
//           ⌃ enclosing_range_end local 0
      }
//    ⌃ enclosing_range_end scip-java maven . . minimized/MixedIndentation#tabThenSpaceBrace().
// ⌄ enclosing_range_start scip-java maven . . minimized/MixedIndentation#deepStart().
   public void deepStart() {
//             ^^^^^^^^^ definition scip-java maven . . minimized/MixedIndentation#deepStart().
//                       kind Method
//                       display_name deepStart
//                       signature_documentation
//                       > public void deepStart()
//  ⌄ enclosing_range_start local 1
    Runnable r = new Runnable() {
//  ^^^^^^^^ reference scip-java maven jdk 17 java/lang/Runnable#
//           ^ definition local 1
//             kind Variable
//             display_name r
//             signature_documentation
//             > Runnable r
//             enclosing_symbol scip-java maven . . minimized/MixedIndentation#deepStart().
//                   ^^^^^^^^ reference scip-java maven jdk 17 java/lang/Runnable#
//   ⌄ enclosing_range_start local 3
     public void run() {
//               ^^^ definition local 3
//                   kind Method
//                   display_name run
//                   signature_documentation
//                   > public void run()
//                   enclosing_symbol local 2
//                   relationship scip-java maven jdk 17 java/lang/Runnable#run(). implementation reference
//    ⌄ enclosing_range_start local 4
      int b = 2;
//        ^ definition local 4
//          kind Variable
//          display_name b
//          signature_documentation
//          > int b
//          enclosing_symbol local 3
//             ⌃ enclosing_range_end local 4
   }
// ⌃ enclosing_range_end local 3
    };
//   ⌃ enclosing_range_end local 1
   }
// ⌃ enclosing_range_end scip-java maven . . minimized/MixedIndentation#deepStart().
//   ⌄ enclosing_range_start scip-java maven . . minimized/MixedIndentation#spaceThenTab.
     int spaceThenTab = 3;
//       ^^^^^^^^^^^^ definition scip-java maven . . minimized/MixedIndentation#spaceThenTab.
//                    kind Field
//                    display_name spaceThenTab
//                    signature_documentation
//                    > int spaceThenTab
//                       ⌃ enclosing_range_end scip-java maven . . minimized/MixedIndentation#spaceThenTab.
// ⌄ enclosing_range_start scip-java maven . . minimized/MixedIndentation#midTab.
   int midTab = 5;
//     ^^^^^^ definition scip-java maven . . minimized/MixedIndentation#midTab.
//            kind Field
//            display_name midTab
//            signature_documentation
//            > int midTab
//               ⌃ enclosing_range_end scip-java maven . . minimized/MixedIndentation#midTab.
// ⌄ enclosing_range_start scip-java maven . . minimized/MixedIndentation#multi.
   private String multi =
//         ^^^^^^ reference scip-java maven jdk 17 java/lang/String#
//                ^^^^^ definition scip-java maven . . minimized/MixedIndentation#multi.
//                      kind Field
//                      display_name multi
//                      signature_documentation
//                      > private String multi
    "a"
      + "b";
//         ⌃ enclosing_range_end scip-java maven . . minimized/MixedIndentation#multi.
  }
//⌃ enclosing_range_end scip-java maven . . minimized/MixedIndentation#
  
