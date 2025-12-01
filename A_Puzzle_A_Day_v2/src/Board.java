import java.util.*;
/*
  ______BOARD_SETUP__________________
 | Jan | Feb | Mar | Apr | May | Jun |
 | Jul | Aug | Sep | Oct | Nov | Dec |____
 |  1  |  2  |  3  |  4  |  5  |  6  |  7  |
 |  8  |  9  | 10  | 11  | 12  | 13  | 14  |
 | 15  | 16  | 17  | 18  | 19  | 20  | 21  |
 | 22  | 23  | 24  | 25  | 26  | 27  | 28  |
 | 29  | 30  | 31  |

             |
             | Maps to
             |
            \|/
             v

  ______BOARD_SETUP______
 | + | - | * | / | ^ | ¨ |
 | = | ! | ? | @ | € | % |____
 | A | a | B | b | C | c | D |
 | d | E | e | F | f | G | g |
 | H | h | I | i | J | j | K |
 | k | L | l | M | m | N | n |
 | O | o | P |

*/

public class Board {
    HashMap<String,String> date = new HashMap<>();


    public void board() {
        date.put("JAN", "+");
        date.put("FEB", "-");
        date.put("MAR", "*");
        date.put("APR", "/");
        date.put("MAY", "^");
        date.put("JUN", "¨");
        date.put("JUL", "=");
        date.put("AUG", "!");
        date.put("SEP", "?");
        date.put("OCT", "@");
        date.put("NOV", "€");
        date.put("DEC", "%");
        date.put( "1" , "A");
        date.put( "2" , "a");
        date.put( "3" , "B");
        date.put( "4" , "b");
        date.put( "5" , "C");
        date.put( "6" , "c");
        date.put( "7" , "D");
        date.put( "8" , "d");
        date.put( "9" , "E");
        date.put("10" , "e");
        date.put("11" , "F");
        date.put("12" , "f");
        date.put("13" , "G");
        date.put("14" , "g");
        date.put("15" , "H");
        date.put("16" , "h");
        date.put("17" , "I");
        date.put("18" , "i");
        date.put("19" , "J");
        date.put("20" , "j");
        date.put("21" , "K");
        date.put("22" , "k");
        date.put("23" , "L");
        date.put("24" , "l");
        date.put("25" , "M");
        date.put("26" , "m");
        date.put("27" , "N");
        date.put("28" , "n");
        date.put("29" , "O");
        date.put("30" , "o");
        date.put("31" , "P");
    }
}
