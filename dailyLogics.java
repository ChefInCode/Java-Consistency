import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class dailyLogics {
    public static void main(String[] args) {
        logicsClass lc = new logicsClass();

        // The parameter weekday is true if it is a weekday, and the parameter vacation
        // is true if we are on vacation. We sleep in if it is not a weekday or we're on
        // vacation. Return true if we sleep in.
        // sleepIn(false, false) → true
        // sleepIn(true, false) → false
        // sleepIn(false, true) → true
        System.out.println(lc.sleepIn(false, false));

        // We have two monkeys, a and b, and the parameters aSmile and bSmile indicate
        // if each is smiling. We are in trouble if they are both smiling or if neither
        // of them is smiling. Return true if we are in trouble.
        // monkeyTrouble(true, true) → true
        // monkeyTrouble(false, false) → true
        // monkeyTrouble(true, false) → false
        System.out.println(lc.monkeyTrouble(false, true));

        // Given two int values, return their sum. Unless the two values are the same,
        // then return double their sum.
        // sumDouble(1, 2) → 3
        // sumDouble(3, 2) → 5
        // sumDouble(2, 2) → 8
        System.out.println(lc.sumDouble(9, 4));

        // Given an int n, return the absolute difference between n and 21, except
        // return double the absolute difference if n is over 21.
        // diff21(19) → 2
        // diff21(10) → 11
        // diff21(21) → 0
        System.out.println(lc.diff21(21));

        // We have a loud talking parrot. The "hour" parameter is the current hour time in the range 0..23. We are in trouble if the parrot is talking and the hour is before 7 or after 20. Return true if we are in trouble.
        // parrotTrouble(true, 6) → true
        // parrotTrouble(true, 7) → false
        // parrotTrouble(false, 6) → false
        System.out.println(lc.parrotTrouble(true, 6));

        // Given 2 ints, a and b, return true if one if them is 10 or if their sum is 10.
        // makes10(9, 10) → true
        // makes10(9, 9) → false
        // makes10(1, 9) → true
        System.out.println(lc.makes10(1, 9));

        // Given an int n, return true if it is within 10 of 100 or 200. Note: Math.abs(num) computes the absolute value of a number.
        // nearHundred(93) → true
        // nearHundred(90) → true
        // nearHundred(89) → false
        System.out.println(lc.nearHundred(89));

        // Given 2 int values, return true if one is negative and one is positive. Except if the parameter "negative" is true, then return true only if both are negative.
        // posNeg(1, -1, false) → true
        // posNeg(-1, 1, false) → true
        // posNeg(-4, -5, true) → true
        System.out.println(lc.posNeg(-4, -5, true));

        // Given a string, return a new string where "not " has been added to the front. However, if the string already begins with "not", return the string unchanged. Note: use .equals() to compare 2 strings.
        // notString("candy") → "not candy"
        // notString("x") → "not x"
        // notString("not bad") → "not bad"
        System.out.println(lc.notString("not bad"));

        // Given a non-empty string and an int n, return a new string where the char at index n has been removed. The value of n will be a valid index of a char in the original string (i.e. n will be in the range 0..str.length()-1 inclusive).
        // missingChar("kitten", 1) → "ktten"
        // missingChar("kitten", 0) → "itten"
        // missingChar("kitten", 4) → "kittn"
        System.out.println(lc.missingChar("kitten", 1));    

        // Given a string, return a new string where the first and last chars have been exchanged.
        // frontBack("code") → "eodc"
        // frontBack("a") → "a"
        // frontBack("ab") → "ba"
        System.out.println(lc.frontBack("code"));

        // Given a string, we'll say that the front is the first 3 chars of the string. If the string length is less than 3, the front is whatever is there. Return a new string which is 3 copies of the front.
        // front3("Java") → "JavJavJav"
        // front3("Chocolate") → "ChoChoCho"
        // front3("abc") → "abcabcabc"
        System.out.println(lc.front3("Chocolate"));

        // Given a string, take the last char and return a new string with the last char added at the front and back, so "cat" yields "tcatt". The original string will be length 1 or more.
        // backAround("cat") → "tcatt"
        // backAround("Hello") → "oHelloo"
        // backAround("a") → "aaa"
        System.out.println(lc.backAround("cat"));

        // Return true if the given non-negative number is a multiple of 3 or a multiple of 5. Use the % "mod" operator -- see Introduction to Mod
        // or35(3) → true
        // or35(10) → true
        // or35(8) → false
        System.out.println(lc.or35(8));

        // Given a string, take the first 2 chars and return the string with the 2 chars added at both the front and back, so "kitten" yields"kikittenki". If the string length is less than 2, use whatever chars are there.
        // front22("kitten") → "kikittenki"
        // front22("Ha") → "HaHaHa"
        // front22("abc") → "ababcab"
        System.out.println(lc.front22("kitten"));

        // Given a string, return true if the string starts with "hi" and false otherwise.
        // startHi("hi there") → true
        // startHi("hi") → true
        // startHi("hello hi") → false
        System.out.println(lc.startHi("hi there"));

        // Given two temperatures, return true if one is less than 0 and the other is greater than 100.
        // icyHot(120, -1) → true
        // icyHot(-1, 120) → true
        // icyHot(2, 120) → false
        System.out.println(lc.icyHot(120, -1));

        // Given 2 int values, return whichever value is nearest to the value 10, or return 0 in the event of a tie. Note that Math.abs(n) returns the absolute value of a number.
        // close10(8, 13) → 8
        // close10(13, 8) → 8
        // close10(13, 7) → 0
        System.out.println(lc.close10(8, 13));

        // Given 2 int values, return true if they are both in the range 30..40 inclusive, or they are both in the range 40..50 inclusive.
        // in3050(30, 31) → true
        // in3050(30, 41) → false
        // in3050(40, 50) → true
        System.out.println(lc.in3050(30, 31));

        // Given 2 positive int values, return the larger value that is in the range 10..20 inclusive, or return 0 if neither is in that range.
        // max1020(11, 19) → 19
        // max1020(19, 11) → 19
        // max1020(11, 9) → 11
        System.out.println(lc.max1020(11, 19));

        // Return true if the given string contains between 1 and 3 'e' chars.
        // stringE("Hello") → true
        // stringE("Heelle") → true
        // stringE("Heelele") → false
        System.out.println(lc.stringE("Hello"));

        // Given three int values, a b c, return the largest.
        // intMax(1, 2, 3) → 3
        // intMax(1, 3, 2) → 3
        // intMax(3, 2, 1) → 3
        System.out.println(lc.intMax(1, 2, 3));

        // Given a string, return a string made of the first 2 chars (if present), however include first char only if it is 'o' and include the second only if it is 'z', so "ozymandias" yields "oz".
        // startOz("ozymandias") → "oz"
        // startOz("bzoo") → "z"
        // startOz("oxx") → "o"
        System.out.println(lc.startOz("ozymandias"));

        // Given two non-negative int values, return true if they have the same last digit, such as with 27 and 57. Note that the % "mod" operator computes remainders, so 17 % 10 is 7.
        // lastDigit(7, 17) → true
        // lastDigit(6, 17) → false
        // lastDigit(3, 113) → true
        System.out.println(lc.lastDigit(7, 17));

        // Given a string, return a new string where the last 3 chars are now in upper case. If the string has less than 3 chars, uppercase whatever is there. Note that str.toUpperCase() returns the uppercase version of a string.
        // endUp("Hello") → "HeLLO"
        // endUp("hi there") → "hi thERE"
        // endUp("hi") → "HI"
        System.out.println(lc.endUp("Hello"));

        // Given a non-empty string and an int N, return the string made starting with char 0, and then every Nth char of the string. So if N is 3, use char 0, 3, 6, ... and so on. N is 1 or more.
        // everyNth("Miracle", 2) → "Mrce"
        // everyNth("abcdefg", 2) → "aceg"
        // everyNth("abcdefg", 3) → "adg"
        System.out.println(lc.everyNth("Miracle", 2));


        // Given a string and a non-negative int n, return a larger string that is n copies of the original string.
        // stringTimes("Hi", 2) → "HiHi"
        // stringTimes("Hi", 3) → "HiHiHi"
        // stringTimes("Hi", 1) → "Hi"
        System.out.println(lc.stringTimes("Hi", 3));

        // Given a string and a non-negative int n, we'll say that the front of the string is the first 3 chars, or whatever is there if the string is less than length 3. Return n copies of the front;
        // frontTimes("Chocolate", 2) → "ChoCho"
        // frontTimes("Chocolate", 3) → "ChoChoCho"
        // frontTimes("Abc", 3) → "AbcAbcAbc"
        System.out.println(lc.frontTimes("Chocolate", 2));

        // Count the number of "xx" in the given string. We'll say that overlapping is allowed, so "xxx" contains 2 "xx".
        // countXX("abcxx") → 1
        // countXX("xxx") → 2
        // countXX("xxxx") → 3
        System.out.println(lc.countXX("abcxx"));

        // Given a string, return true if the first instance of "x" in the string is immediately followed by another "x".
        // doubleX("axxbb") → true
        // doubleX("axaxax") → false
        // doubleX("xxxxx") → true
        System.out.println(lc.doubleX("axxbb"));

        // Given a string, return a new string made of every other char starting with the first, so "Hello" yields "Hlo".
        // stringBits("Hello") → "Hlo"
        // stringBits("Hi") → "H"
        // stringBits("Heeololeo") → "Hello"
        System.out.println(lc.stringBits("Hello"));

        // Given a non-empty string like "Code" return a string like "CCoCodCode".
        // stringSplosion("Code") → "CCoCodCode"
        // stringSplosion("abc") → "aababc"
        // stringSplosion("ab") → "aab"
        System.out.println(lc.stringSplosion("Code"));

        // Given a string, return the count of the number of times that a substring length 2 appears in the string and also as the last 2 chars of the string, so "hixxxhi" yields 1 (we won't count the end substring).
        // last2("hixxhi") → 1
        // last2("xaxxaxaxx") → 1
        // last2("axxxaaxx") → 2
        System.out.println(lc.last2("hixxhi"));

        // Given an array of ints, return the number of 9's in the array.
        // arrayCount9([1, 2, 9]) → 1
        // arrayCount9([1, 9, 9]) → 2
        // arrayCount9([1, 9, 9, 3, 9]) → 3
        System.out.println(lc.arrayCount9(new int[]{1, 2, 9}));

        // Given an array of ints, return true if one of the first 4 elements in the array is a 9. The array length may be less than 4.
        // arrayFront9([1, 2, 9, 3, 4]) → true
        // arrayFront9([1, 2, 3, 4, 9]) → false
        // arrayFront9([1, 2, 3, 4, 5]) → false
        System.out.println(lc.arrayFront9(new int[]{1, 2, 9, 3, 4}));

        // Given 2 strings, a and b, return the number of the positions where they contain the same length 2 substring. So "xxcaazz" and "xxbaaz" yields 3, since the "xx", "aa", and "az" substrings appear in the same place in both strings.
        // stringMatch("xxcaazz", "xxbaaz") → 3
        // stringMatch("abc", "abc") → 2
        // stringMatch("abc", "axc") → 0
        System.out.println(lc.stringMatch("xxcaazz", "xxbaaz"));


        // Given a string, return a version where all the "x" have been removed. Except an "x" at the very start or end should not be removed.
        // stringX("xxHxix") → "xHix"
        // stringX("abxxxcd") → "abcd"
        // stringX("xabxxxcdx") → "xabcdx"
        System.out.println(lc.stringX("xxHxix"));


        // Given a string, return a string made of the chars at indexes 0,1, 4,5, 8,9 ... so "kittens" yields "kien".
        // altPairs("kitten") → "kien"
        // altPairs("Chocolate") → "Chole"
        // altPairs("CodingHorror") → "Congrr"
        System.out.println(lc.altPairs("kitten"));


        //Suppose the string "yak" is unlucky. Given a string, return a version where all the "yak" are removed, but the "a" can be any char. The "yak" strings will not overlap.
        // stringYak("yakpak") → "pak"
        // stringYak("pakyak") → "pak"
        // stringYak("yak123ya") → "123ya"
        System.out.println(lc.stringYak("yakpak"));


        //Given an array of ints, return the number of times that two 6's are next to each other in the array. Also count instances where the second "6" is actually a 7.
        // array667([6, 6, 2]) → 1
        // array667([6, 6, 2, 6]) → 1
        // array667([6, 7, 2, 6]) → 1
        System.out.println(lc.array667(new int[]{6, 6, 2}));

        //Given an array of ints, we'll say that a triple is a value appearing 3 times in a row in the array. Return true if the array does not contain any triples.
        // noTriples([1, 1, 2, 2, 1]) → true
        // noTriples([1, 1, 2, 2, 2, 1]) → false
        // noTriples([1, 1, 1, 2, 2, 2, 1]) → false
        System.out.println(lc.noTriples(new int[]{1, 1, 2, 2, 1}));


        //Given an array of ints, return true if it contains a 2, 7, 1 pattern: a value, followed by the value plus 5, followed by the value minus 1. Additionally the 271 counts even if the "1" differs by 2 or less from the correct value.
        // has271([1, 2, 7, 1]) → true
        // has271([1, 2, 8, 1]) → false
        // has271([2, 7, 1]) → true
        System.out.println(lc.has271(new int[]{1, 2, 7, 1}));

        // Given an array of ints, return true if the sequence of numbers 1, 2, 3 appears in the array somewhere.
        // array123([1, 1, 2, 3, 1]) → true
        // array123([1, 1, 2, 4, 1]) → false
        // array123([1, 1, 2, 1, 2, 3]) → true
        System.out.println(lc.array123(new int[]{1, 1, 2, 3, 1}));

        // Given a string, if a length 2 substring appears at both its beginning and end, return a string without the substring at the beginning, so "HelloHe" yields "lloHe". The substring may overlap with itself, so "Hi" yields "". Otherwise, return the original string unchanged.
        // without2("HelloHe") → "lloHe"
        // without2("HelloHi") → "HelloHi"
        // without2("Hi") → ""
        System.out.println(lc.without2("HelloHe"));

        // Given a string, return a version without the first 2 chars. Except keep the first char if it is 'a' and keep the second char if it is 'b'. The string may be any length. Harder than it looks.
        // deFront("Hello") → "llo"
        // deFront("java") → "va"
        // deFront("away") → "aay"
        System.out.println(lc.deFront("Hello"));

        // Given a string and a second "word" string, we'll say that the word matches the string if it appears at the front of the string, except its first char does not need to match exactly. On a match, return the front of the string, or otherwise return the empty string. So, so with the string "hippo" the word "hi" returns "hi" and "xip" returns "hip". The word will be at least length 1.
        // startWord("hippo", "hi") → "hi"
        // startWord("hippo", "xip") → "hip"
        // startWord("hippo", "i") → "h"
        System.out.println(lc.startWord("hippo", "hi"));


        // Given a string, if the first or last chars are 'x', return the string without those 'x' chars, and otherwise return the string unchanged.
        // withoutX("xHix") → "Hi"
        // withoutX("xHi") → "Hi"
        // withoutX("Hxix") → "Hxi"
        System.out.println(lc.withoutX("xHix"));

        // Given a string, if one or both of the first 2 chars is 'x', return the string without those 'x' chars, and otherwise return the string unchanged. This is a little harder than it looks.
        // withoutX2("xHi") → "Hi"
        // withoutX2("Hxi") → "Hi"
        // withoutX2("Hi") → "Hi"
        System.out.println(lc.withoutX2("xHi"));


        //Return true if the string "cat" and "dog" appear the same number of times in the given string.
        // catDog("catdog") → true
        // catDog("catcat") → false
        // catDog("1cat1cadodog") → true
        System.out.println(lc.catDog("catdog"));


        // Return true if the given string contains an appearance of "xyz" where the xyz is not directly preceeded by a period (.). So "xxyz" counts but "x.xyz" does not.
        // xyzThere("abcxyz") → true
        // xyzThere("abc.xyz") → false
        // xyzThere("xyz.abc") → true
        System.out.println(lc.xyzThere("abcxyz"));


        // Return true if the given string contains a "bob" string, but where the middle 'o' char can be any char.
        // bobThere("abcbob") → true
        // bobThere("b9b") → true
        // bobThere("bac") → false
        System.out.println(lc.bobThere("abcbob"));

        // Given two strings, return true if either of the strings appears at the very end of the other string, ignoring upper/lower case differences (in other words, the computation should not be "case sensitive"). Note: str.toLowerCase() returns the lowercase version of a string.
        // endOther("Hiabc", "abc") → true
        // endOther("AbC", "HiaBc") → true
        // endOther("abc", "abXabc") → true
        System.out.println(lc.endOther("Hiabc", "abc"));

        // We'll say that a String is xy-balanced if for all the 'x' chars in the string, there exists a 'y' char somewhere later in the string. So "xxy" is balanced, but "xyx" is not. One 'y' can balance multiple 'x's. Return true if the given string is xy-balanced.
        // xyBalance("aaxbby") → true
        // xyBalance("aaxbb") → false
        // xyBalance("yaaxbb") → false
        System.out.println(lc.xyBalance("aaxbby"));

        // Given two strings, a and b, create a bigger string made of the first char of a, the first char of b, the second char of a, the second char of b, and so on. Any leftover chars go at the end of the result.
        // mixString("abc", "xyz") → "axbycz"
        // mixString("Hi", "There") → "HTihere"
        // mixString("xxxx", "There") → "xTxhxexre"
        System.out.println(lc.mixString("abc", "xyz"));

        //Given a string and an int n, return a string made of n repetitions of the last n characters of the string. You may assume that n is between 0 and the length of the string, inclusive.
        // repeatEnd("Hello", 3) → "llollollo"
        // repeatEnd("Hello", 2) → "lolo"
        // repeatEnd("Hello", 1) → "o"
        System.out.println(lc.repeatEnd("Hello", 3));

        // Given a string and an int n, return a string made of the first n characters of the string, followed by the first n-1 characters of the string, and so on. You may assume that n is between 0 and the length of the string, inclusive (i.e. n >= 0 and n <= str.length()).
        // repeatFront("Chocolate", 4) → "ChocChoChC"
        // repeatFront("Chocolate", 3) → "ChoChC"
        // repeatFront("Ice Cream", 2) → "IcI"
        System.out.println(lc.repeatFront("Chocolate", 4));

        // Given two strings, word and a separator sep, return a big string made of count occurrences of the word, separated by the separator string.
        // repeatSeparator("Word", "X", 3) → "WordXWordXWord"
        // repeatSeparator("This", "And", 2) → "ThisAndThis"
        // repeatSeparator("This", "And", 1) → "This"
        System.out.println(lc.repeatSeparator("Word", "X", 3));

        //Given a string, consider the prefix string made of the first N chars of the string. Does that prefix string appear somewhere else in the string? Assume that the string is not empty and that N is in the range 1..str.length().
        // prefixAgain("abXYabc", 1) → true
        // prefixAgain("abXYabc", 2) → true
        // prefixAgain("abXYabc", 3) → false
        System.out.println(lc.prefixAgain("abXYabc", 1));

        // Given a string, does "xyz" appear in the middle of the string? To define middle, we'll say that the number of chars to the left and right of the "xyz" must differ by at most one. This problem is harder than it looks.
        // xyzMiddle("AAxyzBB") → true
        // xyzMiddle("AxyzBB") → true
        // xyzMiddle("AxyzBBB") → false
        System.out.println(lc.xyzMiddle("AAxyzBB"));

        // A sandwich is two pieces of bread with something in between. Return the string that is between the first and last appearance of "bread" in the given string, or return the empty string "" if there are not two pieces of bread.
        // getSandwich("breadjambread") → "jam"
        // getSandwich("xxbreadjambreadyy") → "jam"
        // getSandwich("xxbreadyy") → ""
        System.out.println(lc.getSandwich("breadjambread"));

        // Returns true if for every '*' (star) in the string, if there are chars both immediately before and after the star, they are the same.
        // sameStarChar("xy*yzz") → true
        // sameStarChar("xy*zzz") → false
        // sameStarChar("*xa*az") → true
        System.out.println(lc.sameStarChar("xy*yzz"));

        // Given a string, compute a new string by moving the first char to come after the next two chars, so "abc" yields "bca". Repeat this process for each subsequent group of 3 chars, so "abcdef" yields "bcaefd". Ignore any group of fewer than 3 chars at the end.
        // oneTwo("abc") → "bca"
        // oneTwo("tca") → "cat"
        // oneTwo("tcagdo") → "catdog"
        System.out.println(lc.oneTwo("abc"));

        // Look for patterns like "zip" and "zap" in the string -- length-3, starting with 'z' and ending with 'p'. Return a string where for all such words, the middle letter is gone, so "zipXzap" yields "zpXzp".
        // zipZap("zipXzap") → "zpXzp"
        // zipZap("zopzop") → "zpzp"
        // zipZap("zzzopzop") → "zzzpzp"
        System.out.println(lc.zipZap("zipXzap"));

        // Return a version of the given string, where for every star (*) in the string the star and the chars immediately to its left and right are gone. So "ab*cd" yields "ad" and "ab**cd" also yields "ad".
        // starOut("ab*cd") → "ad"
        // starOut("ab**cd") → "ad"
        // starOut("sm*eilly") → "silly"
        System.out.println(lc.starOut("ab*cd"));

        // Given a string and a non-empty word string, return a version of the original String where all chars have been replaced by pluses ("+"), except for appearances of the word string which are preserved unchanged.
        // plusOut("12xy34", "xy") → "++xy++"
        // plusOut("12xy34", "1") → "1+++++"
        // plusOut("12xy34xyabcxy", "xy") → "++xy++xy+++xy"
        System.out.println(lc.plusOut("12xy34", "xy"));

        // Given a string and a non-empty word string, return a string made of each char just before and just after every appearance of the word in the string. Ignore cases where there is no char before or after the word, and a char may be included twice if it is between two words.
        // wordEnds("abcXY123XYijk", "XY") → "c13i"
        // wordEnds("XY123XY", "XY") → "13"
        // wordEnds("XY1XY", "XY") → "11"
        System.out.println(lc.wordEnds("abcXY123XYijk", "XY"));

        //Given an array of ints, return true if 6 appears as either the first or last element in the array. The array will be length 1 or more.
        // firstLast6([1, 2, 6]) → true
        // firstLast6([6, 1, 2, 3]) → true
        // firstLast6([13, 6, 1, 2, 3]) → false
        System.out.println(lc.firstLast6(new int[]{1, 2, 6}));

        //Given an array of ints, return true if the array is length 1 or more, and the first element and the last element are equal.
        // sameFirstLast([1, 2, 3]) → false
        // sameFirstLast([1, 2, 3, 1]) → true
        // sameFirstLast([1, 2, 1]) → true
        System.out.println(lc.sameFirstLast(new int[]{1, 2, 3}));

        // Return an int array length 3 containing the first 3 digits of pi, {3, 1, 4}.
        // makePi() → [3, 1, 4]
        System.out.println(Arrays.toString(lc.makePi()));

        // Given 2 arrays of ints, a and b, return true if they have the same first element or they have the same last element. Both arrays will be length 1 or more.
        // commonEnd([1, 2, 3], [7, 3]) → true
        // commonEnd([1, 2, 3], [7, 3, 2]) → false
        // commonEnd([1, 2, 3], [1, 3]) → true
        System.out.println(lc.commonEnd(new int[]{1, 2, 3}, new int[]{7, 3}));

        // Given an array of ints length 3, return the sum of all the elements.
        // sum3([1, 2, 3]) → 6
        // sum3([5, 11, 2]) → 18
        // sum3([7, 0, 0]) → 7
        System.out.println(lc.sum3(new int[]{1, 2, 3}));

        // Given an array of ints length 3, return an array with the elements "rotated left" so {1, 2, 3} yields {2, 3, 1}.
        // rotateLeft3([1, 2, 3]) → [2, 3, 1]
        // rotateLeft3([5, 11, 9]) → [11, 9, 5]
        // rotateLeft3([7, 0, 0]) → [0, 0, 7]
        System.out.println(Arrays.toString(lc.rotateLeft3(new int[]{1, 2, 3})));

        // Given an array of ints length 3, return a new array with the elements in reverse order, so {1, 2, 3} becomes {3, 2, 1}.
        // reverse3([1, 2, 3]) → [3, 2, 1]
        // reverse3([5, 11, 9]) → [9, 11, 5]
        // reverse3([7, 0, 0]) → [0, 0, 7]
        System.out.println(Arrays.toString(lc.reverse3(new int[]{1, 2, 3})));

        // Given an array of ints length 3, figure out which is larger, the first or last element in the array, and set all the other elements to be that value. Return the changed array.
        // maxEnd3([1, 2, 3]) → [3, 3, 3]
        // maxEnd3([11, 5, 9]) → [11, 11, 11]
        // maxEnd3([2, 11, 3]) → [3, 3, 3]
        System.out.println(Arrays.toString(lc.maxEnd3(new int[]{1, 2, 3})));

        // Given 2 int arrays, a and b, each length 3, return a new array length 2 containing their middle elements.
        // middleWay([1, 2, 3], [4, 5, 6]) → [2, 5]
        // middleWay([7, 7, 7], [3, 8, 0]) → [7, 8]
        // middleWay([5, 2, 9], [1, 4, 5]) → [2, 4]
        System.out.println(Arrays.toString(lc.middleWay(new int[]{1, 2, 3}, new int[]{4, 5, 6})));
        
        // Given an array of ints, return a new array length 2 containing the first and last elements from the original array. The original array will be length 1 or more.
        // makeEnds([1, 2, 3]) → [1, 3]
        // makeEnds([1, 2, 3, 4]) → [1, 4]
        // makeEnds([7, 4, 6, 2]) → [7, 2]
        System.out.println(Arrays.toString(lc.makeEnds(new int[]{1, 2, 3})));

        
        // Given an int array length 2, return true if it contains a 2 or a 3.
        // has23([2, 5]) → true
        // has23([4, 3]) → true
        // has23([4, 5]) → false
        System.out.println(lc.has23(new int[]{2, 5}));

        //Given an int array length 2, return true if it does not contain a 2 or 3.
        // no23([4, 5]) → true
        // no23([4, 2]) → false
        // no23([3, 5]) → false
        System.out.println(lc.no23(new int[]{4, 5}));

        //Given an int array, return true if the array contains 2 twice, or 3 twice. The array will be length 0, 1, or 2.
        // double23([2, 2]) → true
        // double23([3, 3]) → true
        // double23([2, 3]) → false
        System.out.println(lc.double23(new int[]{2, 2}));

        //Given an int array length 3, if there is a 2 in the array immediately followed by a 3, set the 3 element to 0. Return the changed array.
        // fix23([1, 2, 3]) → [1, 2, 0]
        // fix23([2, 3, 5]) → [2, 0, 5]
        // fix23([1, 2, 1]) → [1, 2, 1]
        System.out.println(Arrays.toString(lc.fix23(new int[]{1, 2, 3})));

        //Start with 2 int arrays, a and b, of any length. Return how many of the arrays have 1 as their first element.
        // start1([1, 2, 3], [1, 3]) → 2
        // start1([7, 2, 3], [1]) → 1
        // start1([1, 2], []) → 1
        System.out.println(lc.start1(new int[]{1, 2, 3}, new int[]{1, 3}));

        //Start with 2 int arrays, a and b, each length 2. Consider the sum of the values in each array. Return the array which has the largest sum. In event of a tie, return a.
        // biggerTwo([1, 2], [3, 4]) → [3, 4]
        // biggerTwo([3, 4], [1, 2]) → [3, 4]
        // biggerTwo([1, 1], [1, 2]) → [1, 2]
        System.out.println(Arrays.toString(lc.biggerTwo(new int[]{1, 2}, new int[]{3, 4})));

        // Given an array of ints of even length, return a new array length 2 containing the middle two elements from the original array. The original array will be length 2 or more.
        // makeMiddle([1, 2, 3, 4]) → [2, 3]
        // makeMiddle([7, 1, 2, 3, 4, 9]) → [2, 3]
        // makeMiddle([1, 2]) → [1, 2]
        System.out.println(Arrays.toString(lc.makeMiddle(new int[]{1, 2, 3, 4})));

        //Given 2 int arrays, each length 2, return a new array length 4 containing all their elements.
        // plusTwo([1, 2], [3, 4]) → [1, 2, 3, 4]
        // plusTwo([4, 4], [2, 2]) → [4, 4, 2, 2]
        // plusTwo([9, 2], [3, 4]) → [9, 2, 3, 4]
        System.out.println(Arrays.toString(lc.plusTwo(new int[]{1, 2}, new int[]{3, 4})));
        
        // Given an array of ints, swap the first and last elements in the array. Return the modified array. The array length will be at least 1.
        // swapEnds([1, 2, 3, 4]) → [4, 2, 3, 1]
        // swapEnds([1, 2, 3]) → [3, 2, 1]
        // swapEnds([8, 6, 7, 9, 5]) → [5, 6, 7, 9, 8]
        System.out.println(Arrays.toString(lc.swapEnds(new int[]{1, 2, 3, 4})));

        //Given an array of ints of odd length, return a new array length 3 containing the elements from the middle of the array. The array length will be at least 3.
        // midThree([1, 2, 3, 4, 5]) → [2, 3, 4]
        // midThree([8, 6, 7, 5, 3, 0, 9]) → [7, 5, 3]
        // midThree([1, 2, 3]) → [1, 2, 3]
        System.out.println(Arrays.toString(lc.midThree(new int[]{1, 2, 3, 4, 5})));

        //Given an array of ints of odd length, look at the first, last, and middle values in the array and return the largest. The array length will be a least 1.
        // maxTriple([1, 2, 3]) → 3
        // maxTriple([1, 5, 3]) → 5
        // maxTriple([5, 2, 3]) → 5
        System.out.println(lc.maxTriple(new int[]{1, 2, 3}));

        // Given an int array of any length, return a new array of its first 2 elements. If the array is smaller than length 2, use whatever elements are present.
        // frontPiece([1, 2, 3]) → [1, 2]
        // frontPiece([1, 2]) → [1, 2]
        // frontPiece([1]) → [1]
        System.out.println(Arrays.toString(lc.frontPiece(new int[]{1, 2, 3})));

        //We'll say that a 1 immediately followed by a 3 in an array is an "unlucky" 1. Return true if the given array contains an unlucky 1 in the first 2 or last 2 positions in the array.
        // unlucky1([1, 3, 4, 5]) → true
        // unlucky1([2, 1, 3, 4, 5]) → true
        // unlucky1([1, 1, 1]) → false
        System.out.println(lc.unlucky1(new int[]{1, 3, 4, 5}));

        //Given 2 int arrays, a and b, return a new array length 2 containing, as much as will fit, the elements from a followed by the elements from b. The arrays may be any length, including 0, but there will be 2 or more elements available between the 2 arrays.
        // make2([4, 5], [1, 2, 3]) → [4, 5]
        // make2([4], [1, 2, 3]) → [4, 1]
        // make2([], [1, 2]) → [1, 2]
        System.out.println(Arrays.toString(lc.make2(new int[]{4, 5}, new int[]{1, 2, 3})));

        //Given 2 int arrays, a and b, of any length, return a new array with the first element of each array. If either array is length 0, ignore that array.
        // front11([1, 2, 3], [7, 9, 8]) → [1, 7]
        // front11([1], [2]) → [1, 2]
        // front11([1, 7], []) → [1]
        System.out.println(Arrays.toString(lc.front11(new int[]{1, 2, 3}, new int[]{7, 9, 8})));

        //Return the number of even ints in the given array. Note: the % "mod" operator computes the remainder, e.g. 5 % 2 is 1.
        // countEvens([2, 1, 2, 3, 4]) → 3
        // countEvens([2, 2, 0]) → 3
        // countEvens([1, 3, 5]) → 0
        System.out.println(lc.countEvens(new int[]{2, 1, 2, 3, 4}));

        //Given an array length 1 or more of ints, return the difference between the largest and smallest values in the array. Note: the built-in Math.min(v1, v2) and Math.max(v1, v2) methods return the smaller or larger of two values.
        // bigDiff([10, 3, 5, 6]) → 7
        // bigDiff([7, 2, 10, 9]) → 8
        // bigDiff([2, 10, 7, 2]) → 8
        System.out.println(lc.bigDiff(new int[]{10, 3, 5, 6}));

        //Return the "centered" average of an array of ints, which we'll say is the mean average of the values, except ignoring the largest and smallest values in the array. If there are multiple copies of the smallest value, ignore just one copy, and likewise for the largest value. Use int division to produce the final average. You may assume that the array is length 3 or more.
        // centeredAverage([1, 2, 3, 4, 100]) → 3
        // centeredAverage([1, 1, 5, 5, 10, 8, 7]) → 5
        // centeredAverage([-10, -4, -2, -4, -2, 0]) → -3
        System.out.println(lc.centeredAverage(new int[]{-10, -4, -2, -4, -2, 0}));

        //Return the sum of the numbers in the array, returning 0 for an empty array. Except the number 13 is very unlucky, so it does not count and numbers that come immediately after a 13 also do not count.
        // sum13([1, 2, 2, 1]) → 6
        // sum13([1, 1]) → 2
        // sum13([1, 2, 2, 1, 13]) → 6
        System.out.println(lc.sum13(new int[]{1, 2, 2, 1, 13}));

        //Return the sum of the numbers in the array, except ignore sections of numbers starting with a 6 and extending to the next 7 (every 6 will be followed by at least one 7). Return 0 for no numbers.
        // sum67([1, 2, 2]) → 5
        // sum67([1, 2, 2, 6, 99, 99, 7]) → 5
        // sum67([1, 1, 6, 7, 2]) → 4
        System.out.println(lc.sum67(new int[]{1, 2, 2}));

        //Given an array of ints, return true if the array contains a 2 next to a 2 somewhere.
        // has22([1, 2, 2]) → true
        // has22([1, 2, 1, 2]) → false
        // has22([2, 1, 2]) → false
        System.out.println(lc.has22(new int[]{1, 2, 2}));

        //Given an array of ints, return true if the array contains no 1's and no 3's.
        // lucky13([0, 2, 4]) → true
        // lucky13([1, 2, 3]) → false
        // lucky13([1, 2, 4]) → false
        System.out.println(lc.lucky13(new int[]{0, 2, 4}));


        //Given an array of ints, return true if the sum of all the 2's in the array is exactly 8.
        // sum28([2, 3, 2, 2, 4, 2]) → true
        // sum28([2, 3, 2, 2, 4, 2, 2]) → false
        // sum28([1, 2, 3, 4]) → false
        System.out.println(lc.sum28(new int[]{2, 3, 2, 2, 4, 2}));

        //Given an array of ints, return true if the number of 1's is greater than the number of 4's
        // more14([1, 4, 1]) → true
        // more14([1, 4, 1, 4]) → false
        // more14([1, 1]) → true
        System.out.println(lc.more14(new int[]{1, 4, 1}));

        //Given a number n, create and return a new int array of length n, containing the numbers 0, 1, 2, ... n-1. The given n may be 0, in which case just return a length 0 array. You do not need a separate if-statement for the length-0 case; the for-loop should naturally execute 0 times in that case, so it just works. The syntax to make a new int array is: new int[desired_length]   (See also: FizzBuzz Code)
        // fizzArray(4) → [0, 1, 2, 3]
        // fizzArray(1) → [0]
        // fizzArray(10) → [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
        System.out.println(Arrays.toString(lc.fizzArray(4)));

        //Given an array of ints, return true if every element is a 1 or a 4.
        // only14([1, 4, 1, 4]) → true
        // only14([1, 4, 2, 4]) → false
        // only14([1, 1]) → true
        System.out.println(lc.only14(new int[]{1, 4, 1, 4}));

        //Given a number n, create and return a new string array of length n, containing the strings "0", "1" "2" .. through n-1. N may be 0, in which case just return a length 0 array. Note: String.valueOf(xxx) will make the String form of most types. The syntax to make a new string array is: new String[desired_length]  (See also: FizzBuzz Code)
        // fizzArray2(4) → ["0", "1", "2", "3"]
        // fizzArray2(10) → ["0", "1", "2", "3", "4", "5", "6", "7", "8", "9"]
        // fizzArray2(2) → ["0", "1"]
        System.out.println(Arrays.toString(lc.fizzArray2(4)));

        //Given an array of ints, return true if it contains no 1's or it contains no 4's.
        // no14([1, 2, 3]) → true
        // no14([1, 2, 3, 4]) → false
        // no14([2, 3, 4]) → true
        System.out.println(lc.no14(new int[]{1, 2, 3}));

        //We'll say that a value is "everywhere" in an array if for every pair of adjacent elements in the array, at least one of the pair is that value. Return true if the given value is everywhere in the array.
        // isEverywhere([1, 2, 1, 3], 1) → true
        // isEverywhere([1, 2, 1, 3], 2) → false
        // isEverywhere([1, 2, 1, 3, 4], 1) → false
        System.out.println(lc.isEverywhere(new int[]{1, 2, 1, 3}, 1));

        //Given an array of ints, return true if the array contains a 2 next to a 2 or a 4 next to a 4, but not both.
        // either24([1, 2, 2]) → true
        // either24([4, 4, 1]) → true
        // either24([4, 4, 1, 2, 2]) → false
        System.out.println(lc.either24(new int[]{1, 2, 2}));

        //Given arrays nums1 and nums2 of the same length, for every element in nums1, consider the corresponding element in nums2 (at the same index). Return the count of the number of times that the two elements differ by 2 or less, but are not equal.
        //matchUp([1, 2, 3], [2, 3, 10]) → 2
        //matchUp([1, 2, 3], [2, 3, 5]) → 3
        //matchUp([1, 2, 3], [2, 3, 3]) → 2
        System.out.println(lc.matchUp(new int[]{1, 2, 3}, new int[]{2, 3, 10}));

        //Given an array of ints, return true if the array contains two 7's next to each other, or there are two 7's separated by one element, such as with {7, 1, 7}.
        // has77([1, 7, 7]) → true
        // has77([1, 7, 1, 7]) → true
        // has77([1, 7, 1, 1, 7]) → false
        System.out.println(lc.has77(new int[]{1, 7, 7}));

        //Given an array of ints, return true if there is a 1 in the array with a 2 somewhere later in the array.
        // has12([1, 3, 2]) → true
        // has12([3, 1, 2]) → true
        // has12([3, 1, 4, 5, 2]) → true
        System.out.println(lc.has12(new int[]{1, 3, 2}));

        //Given an array of ints, return true if the array contains either 3 even or 3 odd values all next to each other.
        // modThree([2, 1, 3, 5]) → true
        // modThree([2, 1, 2, 5]) → false
        // modThree([2, 4, 2, 5]) → true
        System.out.println(lc.modThree(new int[]{2, 1, 3, 5}));

        //Given an array of ints, return true if the value 3 appears in the array exactly 3 times, and no 3's are next to each other.
        // haveThree([3, 1, 3, 1, 3]) → true
        // haveThree([3, 1, 3, 3]) → false
        // haveThree([3, 4, 3, 3, 4]) → false
        System.out.println(lc.haveThree(new int[]{3, 1, 3, 1, 3}));

        //Given an array of ints, return true if every 2 that appears in the array is next to another 2.
        //twoTwo([4, 2, 2, 3]) → true
        //twoTwo([2, 2, 4]) → true
        //twoTwo([2, 2, 4, 2]) → false
        System.out.println(lc.twoTwo(new int[]{4, 2, 2, 3}));

        //Return true if the group of N numbers at the start and end of the array are the same. For example, with {5, 6, 45, 99, 13, 5, 6}, the ends are the same for n=0 and n=2, and false for n=1 and n=3. You may assume that n is in the range 0..nums.length inclusive.
        //sameEnds([5, 6, 45, 99, 13, 5, 6], 1) → false
        //sameEnds([5, 6, 45, 99, 13, 5, 6], 2) → true
        //sameEnds([5, 6, 45, 99, 13, 5, 6], 3) → false
        System.out.println(lc.sameEnds(new int[]{5, 6, 45, 99, 13, 5, 6}, 2));

        //Return true if the array contains, somewhere, three increasing adjacent numbers like .... 4, 5, 6, ... or 23, 24, 25.
        // tripleUp([1, 4, 5, 6, 2]) → true
        // tripleUp([1, 2, 3]) → true
        // tripleUp([1, 2, 4]) → false
        System.out.println(lc.tripleUp(new int[]{1, 4, 5, 6, 2}));

        //Given start and end numbers, return a new array containing the sequence of integers from start up to but not including end, so start=5 and end=10 yields {5, 6, 7, 8, 9}. The end number will be greater or equal to the start number. Note that a length-0 array is valid. (See also: FizzBuzz Code)
        // fizzArray3(5, 10) → [5, 6, 7, 8, 9]
        // fizzArray3(11, 18) → [11, 12, 13, 14, 15, 16, 17]
        // fizzArray3(1, 3) → [1, 2]
        System.out.println(Arrays.toString(lc.fizzArray3(5, 10)));

        //Return an array that is "left shifted" by one -- so {6, 2, 5, 3} returns {2, 5, 3, 6}. You may modify and return the given array, or return a new array.
        // shiftLeft([6, 2, 5, 3]) → [2, 5, 3, 6]
        // shiftLeft([1, 2]) → [2, 1]
        // shiftLeft([1]) → [1]
        System.out.println(Arrays.toString(lc.shiftLeft(new int[]{6, 2, 5, 3})));


        //For each multiple of 10 in the given array, change all the values following it to be that multiple of 10, until encountering another multiple of 10. So {2, 10, 3, 4, 20, 5} yields {2, 10, 10, 10, 20, 20}.
        // tenRun([2, 10, 3, 4, 20, 5]) → [2, 10, 10, 10, 20, 20]
        // tenRun([10, 1, 20, 2]) → [10, 10, 20, 20]
        // tenRun([10, 1, 9, 20]) → [10, 10, 10, 20]
        System.out.println(Arrays.toString(lc.tenRun(new int[]{2, 10, 3, 4, 20, 5})));

        //Given a non-empty array of ints, return a new array containing the elements from the original array that come before the first 4 in the original array. The original array will contain at least one 4. Note that it is valid in java to create an array of length 0.
        // pre4([1, 2, 4, 1]) → [1, 2]
        // pre4([3, 1, 4]) → [3, 1]
        // pre4([1, 4, 4]) → [1]
        System.out.println(Arrays.toString(lc.pre4(new int[]{1, 2, 4, 1})));

        //Given a non-empty array of ints, return a new array containing the elements from the original array that come after the last 4 in the original array. The original array will contain at least one 4. Note that it is valid in java to create an array of length 0.
        // post4([2, 4, 1, 2]) → [1, 2]
        // post4([4, 1, 4, 2]) → [2]
        // post4([4, 4, 1, 2, 3]) → [1, 2, 3]
        System.out.println(Arrays.toString(lc.post4(new int[]{2, 4, 1, 2})));

        //We'll say that an element in an array is "alone" if there are values before and after it, and those values are different from it. Return a version of the given array where every instance of the given value which is alone is replaced by whichever value to its left or right is larger.
        //notAlone([1, 2, 3], 2) → [1, 3, 3]
        //notAlone([1, 2, 3, 2, 5, 2], 2) → [1, 3, 3, 5, 5, 2]
        //notAlone([3, 4], 3) → [3, 4]
        System.out.println(Arrays.toString(lc.notAlone(new int[]{1, 2, 3}, 2)));
        
        //Return an array that contains the exact same numbers as the given array, but rearranged so that all the zeros are grouped at the start of the array. The order of the non-zero numbers does not matter. So {1, 0, 0, 1} becomes {0 ,0, 1, 1}. You may modify and return the given array or make a new array.
        //zeroFront([1, 0, 0, 1]) → [0, 0, 1, 1]
        //zeroFront([0, 1, 1, 0, 1]) → [0, 0, 1, 1, 1]
        //zeroFront([1, 0]) → [0, 1]
        System.out.println(Arrays.toString(lc.zeroFront(new int[]{1, 0, 0, 1})));

        //Return a version of the given array where all the 10's have been removed. The remaining elements should shift left towards the start of the array as needed, and the empty spaces a the end of the array should be 0. So {1, 10, 10, 2} yields {1, 2, 0, 0}. You may modify and return the given array or make a new array.
        //withoutTen([1, 10, 10, 2]) → [1, 2, 0, 0]
        //withoutTen([10, 2, 10]) → [2, 0, 0]
        //withoutTen([1, 99, 10]) → [1, 99, 0]
        System.out.println(Arrays.toString(lc.withoutTen(new int[]{1, 10, 10, 2})));

        //Return a version of the given array where each zero value in the array is replaced by the largest odd value to the right of the zero in the array. If there is no odd value to the right of the zero, leave the zero as a zero.
        //zeroMax([0, 5, 0, 3]) → [5, 5, 3, 3]
        //zeroMax([0, 4, 0, 3]) → [3, 4, 3, 3]
        //zeroMax([0, 1, 0]) → [1, 1, 0]
        System.out.println(Arrays.toString(lc.zeroMax(new int[]{0, 5, 0, 3})));


        //Return an array that contains the exact same numbers as the given array, but rearranged so that all the even numbers come before all the odd numbers. Other than that, the numbers can be in any order. You may modify and return the given array, or make a new array.
        //evenOdd([1, 0, 1, 0, 0, 1, 1]) → [0, 0, 0, 1, 1, 1, 1]
        //evenOdd([3, 3, 2]) → [2, 3, 3]
        //evenOdd([2, 2, 2]) → [2, 2, 2]
        System.out.println(Arrays.toString(lc.evenOdd(new int[]{1, 0, 1, 0, 0, 1, 1})));

        //This is slightly more difficult version of the famous FizzBuzz problem which is sometimes given as a first problem for job interviews. (See also: FizzBuzz Code.) Consider the series of numbers beginning at start and running up to but not including end, so for example start=1 and end=5 gives the series 1, 2, 3, 4. Return a new String[] array containing the string form of these numbers, except for multiples of 3, use "Fizz" instead of the number, for multiples of 5 use "Buzz", and for multiples of both 3 and 5 use "FizzBuzz". In Java, String.valueOf(xxx) will make the String form of an int or other type. This version is a little more complicated than the usual version since you have to allocate and index into an array instead of just printing, and we vary the start/end instead of just always doing 1..100.
        //fizzBuzz(1, 6) → ["1", "2", "Fizz", "4", "Buzz"]
        //fizzBuzz(1, 8) → ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7"]
        //fizzBuzz(1, 11) → ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz"]
        System.out.println(Arrays.toString(lc.fizzBuzz(1, 6)));

        //Consider the leftmost and righmost appearances of some value in an array. We'll say that the "span" is the number of elements between the two inclusive. A single value has a span of 1. Returns the largest span found in the given array. (Efficiency is not a priority.)
        //maxSpan([1, 2, 1, 1, 3]) → 4
        //maxSpan([1, 4, 2, 1, 4, 1, 4]) → 6
        //maxSpan([1, 4, 2, 1, 4, 4, 4]) → 6
        System.out.println(lc.maxSpan(new int[]{1, 2, 1, 1, 3}));

        //Return an array that contains exactly the same numbers as the given array, but rearranged so that every 3 is immediately followed by a 4. Do not move the 3's, but every other number may move. The array contains the same number of 3's and 4's, every 3 has a number after it that is not a 3, and a 3 appears in the array before any 4.
        //fix34([1, 3, 1, 4]) → [1, 3, 4, 1]
        //fix34([1, 3, 1, 4, 4, 3, 1]) → [1, 3, 4, 1, 1, 3, 4]
        //fix34([3, 2, 2, 4]) → [3, 4, 2, 2]
        System.out.println(Arrays.toString(lc.fix34(new int[]{1, 3, 1, 4})));

        //(This is a slightly harder version of the fix34 problem.) Return an array that contains exactly the same numbers as the given array, but rearranged so that every 4 is immediately followed by a 5. Do not move the 4's, but every other number may move. The array contains the same number of 4's and 5's, and every 4 has a number after it that is not a 4. In this version, 5's may appear anywhere in the original array.
        //fix45([5, 4, 9, 4, 9, 5]) → [9, 4, 5, 4, 5, 9]
        //fix45([1, 4, 1, 5]) → [1, 4, 5, 1]
        //fix45([1, 4, 1, 5, 5, 4, 1]) → [1, 4, 5, 1, 1, 4, 5]
        System.out.println(Arrays.toString(lc.fix45(new int[]{5, 4, 9, 4, 9, 5})));

        //Given a non-empty array, return true if there is a place to split the array so that the sum of the numbers on one side is equal to the sum of the numbers on the other side.
        //canBalance([1, 1, 1, 2, 1]) → true
        //canBalance([2, 1, 1, 2, 1]) → false
        //canBalance([10, 10]) → true
        System.out.println(lc.canBalance(new int[]{1, 1, 1, 2, 1}));

        //Given two arrays of ints sorted in increasing order, outer and inner, return true if all of the numbers in inner appear in outer. The best solution makes only a single "linear" pass of both arrays, taking advantage of the fact that both arrays are already in sorted order.
        //linearIn([1, 2, 4, 6], [2, 4]) → true
        //linearIn([1, 2, 4, 6], [2, 3, 4]) → false
        //linearIn([1, 2, 4, 4, 6], [2, 4]) → true
        System.out.println(lc.linearIn(new int[]{1, 2, 4, 6}, new int[]{2, 4}));

        //Given n>=0, create an array length n*n with the following pattern, shown here for n=3 : {0, 0, 1,    0, 2, 1,    3, 2, 1} (spaces added to show the 3 groups).
        // squareUp(3) → [0, 0, 1, 0, 2, 1, 3, 2, 1]
        // squareUp(2) → [0, 1, 2, 1]
        // squareUp(4) → [0, 0, 0, 1, 0, 0, 2, 1, 0, 3, 2, 1, 4, 3, 2, 1]
        System.out.println(Arrays.toString(lc.squareUp(3)));

        //Given n>=0, create an array with the pattern {1,    1, 2,    1, 2, 3,   ... 1, 2, 3 .. n} (spaces added to show the grouping). Note that the length of the array will be 1 + 2 + 3 ... + n, which is known to sum to exactly n*(n + 1)/2.
        // seriesUp(3) → [1, 1, 2, 1, 2, 3]
        // seriesUp(4) → [1, 1, 2, 1, 2, 3, 1, 2, 3, 4]
        // seriesUp(2) → [1, 1, 2]
        System.out.println(Arrays.toString(lc.seriesUp(3)));

        //We'll say that a "mirror" section in an array is a group of contiguous elements such that somewhere in the array, the same group appears in reverse order. For example, the largest mirror section in {1, 2, 3, 8, 9, 3, 2, 1} is length 3 (the {1, 2, 3} part). Return the size of the largest mirror section found in the given array.
        // maxMirror([1, 2, 3, 8, 9, 3, 2, 1]) → 3
        // maxMirror([1, 2, 1, 4]) → 3
        // maxMirror([7, 1, 2, 9, 7, 2, 1]) → 2
        System.out.println(lc.maxMirror(new int[]{1, 2, 3, 8, 9, 3, 2, 1}));

        //Say that a "clump" in an array is a series of 2 or more adjacent elements of the same value. Return the number of clumps in the given array.
        // countClumps([1, 2, 2, 3, 4, 4]) → 2
        // countClumps([1, 1, 2, 1, 1]) → 2
        // countClumps([1, 1, 1, 1, 1]) → 1
        System.out.println(lc.countClumps(new int[]{1, 2, 2, 3, 4, 4}));

        //When squirrels get together for a party, they like to have cigars. A squirrel party is successful when the number of cigars is between 40 and 60, inclusive. Unless it is the weekend, in which case there is no upper bound on the number of cigars. Return true if the party with the given values is successful, or false otherwise.
        // cigarParty(30, false) → false
        // cigarParty(50, false) → true
        // cigarParty(70, true) → true
        System.out.println(lc.cigarParty(30, false));

        //You and your date are trying to get a table at a restaurant. The parameter "you" is the stylishness of your clothes, in the range 0..10, and "date" is the stylishness of your date's clothes. The result getting the table is encoded as an int value with 0=no, 1=maybe, 2=yes. If either of you is very stylish, 8 or more, then the result is 2 (yes). With the exception that if either of you has style of 2 or less, then the result is 0 (no). Otherwise the result is 1 (maybe).
        // dateFashion(5, 10) → 2
        // dateFashion(5, 2) → 0
        // dateFashion(5, 5) → 1
        System.out.println(lc.dateFashion(5, 10));
        
        //The squirrels in Palo Alto spend most of the day playing. In particular, they play if the temperature is between 60 and 90 (inclusive). Unless it is summer, then the upper limit is 100 instead of 90. Given an int temperature and a boolean isSummer, return true if the squirrels play and false otherwise.
        // squirrelPlay(70, false) → true
        // squirrelPlay(95, false) → false
        // squirrelPlay(95, true) → true
        System.out.println(lc.squirrelPlay(70, false));

        //You are driving a little too fast, and a police officer stops you. Write code to compute the result, encoded as an int value: 0=no ticket, 1=small ticket, 2=big ticket. If speed is 60 or less, the result is 0. If speed is between 61 and 80 inclusive, the result is 1. If speed is 81 or more, the result is 2. Unless it is your birthday -- on that day, your speed can be 5 higher in all cases.
        // caughtSpeeding(60, false) → 0
        // caughtSpeeding(65, false) → 1
        // caughtSpeeding(65, true) → 0
        System.out.println(lc.caughtSpeeding(60, false));

        //Given 2 ints, a and b, return their sum. However, sums in the range 10..19 inclusive, are forbidden, so in that case just return 20.
        // sortaSum(3, 4) → 7
        // sortaSum(9, 4) → 20
        // sortaSum(10, 11) → 21
        System.out.println(lc.sortaSum(3, 4));

        //Given a day of the week encoded as 0=Sun, 1=Mon, 2=Tue, ...6=Sat, and a boolean indicating if we are on vacation, return a string of the form "7:00" indicating when the alarm clock should ring. Weekdays, the alarm should be "7:00" and on the weekend it should be "10:00". Unless we are on vacation -- then on weekdays it should be "10:00" and weekends it should be "off".
        // alarmClock(1, false) → "7:00"
        // alarmClock(5, false) → "7:00"
        // alarmClock(0, false) → "10:00"
        System.out.println(lc.alarmClock(1, false));

        //The number 6 is a truly great number. Given two int values, a and b, return true if either one is 6. Or if their sum or difference is 6. Note: the function Math.abs(num) computes the absolute value of a number.
        // love6(6, 4) → true
        // love6(4, 5) → false
        // love6(1, 5) → true
        System.out.println(lc.love6(6, 4));

        //Given a number n, return true if n is in the range 1..10, inclusive. Unless outsideMode is true, in which case return true if the number is less or equal to 1, or greater or equal to 10.
        // in1To10(5, false) → true
        // in1To10(11, false) → false
        // in1To10(11, true) → true
        System.out.println(lc.in1To10(5, false));

        //We'll say a number is special if it is a multiple of 11 or if it is one more than a multiple of 11. Return true if the given non-negative number is special. Use the % "mod" operator -- see Introduction to Mod
        // specialEleven(22) → true
        // specialEleven(23) → true
        // specialEleven(24) → false
        System.out.println(lc.specialEleven(22));
        
        //Return true if the given non-negative number is 1 or 2 more than a multiple of 20. See also: Introduction to Mod
        // more20(20) → false
        // more20(21) → true
        // more20(22) → true
        System.out.println(lc.more20(20));

        //Return true if the given non-negative number is a multiple of 3 or 5, but not both. Use the % "mod" operator -- see Introduction to Mod
        // old35(3) → true
        // old35(10) → true
        // old35(15) → false
        System.out.println(lc.old35(3));

        //Return true if the given non-negative number is 1 or 2 less than a multiple of 20. So for example 38 and 39 return true, but 40 returns false. See also: Introduction to Mod
        // less20(18) → true
        // less20(19) → true
        // less20(20) → false
        System.out.println(lc.less20(18));

        //Given a non-negative number "num", return true if num is within 2 of a multiple of 10. Note: (a % b) is the remainder of dividing a by b, so (7 % 5) is 2. See also: Introduction to Mod
        // nearTen(12) → true
        // nearTen(17) → false
        // nearTen(19) → true
        System.out.println(lc.nearTen(12));

        // Given 2 ints, a and b, return their sum. However, "teen" values in the range 13..19 inclusive, are extra lucky. So if either value is a teen, just return 19.
        // teenSum(3, 4) → 7
        // teenSum(10, 13) → 19
        // teenSum(13, 2) → 19
        System.out.println(lc.teenSum(3, 4));

        //Your cell phone rings. Return true if you should answer it. Normally you answer, except in the morning you only answer if it is your mom calling. In all cases, if you are asleep, you do not answer.
        // answerCell(false, false, false) → true
        // answerCell(false, false, true) → false
        // answerCell(true, false, false) → false
        System.out.println(lc.answerCell(false, false, false));

        // We are having a party with amounts of tea and candy. Return the int outcome of the party encoded as 0=bad, 1=good, or 2=great. A party is good (1) if both tea and candy are at least 5. However, if either tea or candy is at least double the amount of the other one, the party is great (2). However, in all cases, if either tea or candy is less than 5, the party is always bad (0).
        // teaParty(6, 8) → 1
        // teaParty(3, 8) → 0
        // teaParty(20, 6) → 2
        System.out.println(lc.teaParty(6, 8));

        //Given a string str, if the string starts with "f" return "Fizz". If the string ends with "b" return "Buzz". If both the "f" and "b" conditions are true, return "FizzBuzz". In all other cases, return the string unchanged. (See also: FizzBuzz Code)
        // fizzString("fig") → "Fizz"
        // fizzString("dib") → "Buzz"
        // fizzString("fib") → "FizzBuzz"
        System.out.println(lc.fizzString("fig"));

        //Given an int n, return the string form of the number followed by "!". So the int 6 yields "6!". Except if the number is divisible by 3 use "Fizz" instead of the number, and if the number is divisible by 5 use "Buzz", and if divisible by both 3 and 5, use "FizzBuzz". Note: the % "mod" operator computes the remainder after division, so 23 % 10 yields 3. What will the remainder be when one number divides evenly into another? (See also: FizzBuzz Code and Introduction to Mod)
        // fizzString2(1) → "1!"
        // fizzString2(2) → "2!"
        // fizzString2(3) → "Fizz!"
        System.out.println(lc.fizzString2(1));

        //Given three ints, a b c, return true if it is possible to add two of the ints to get the third.
        // twoAsOne(1, 2, 3) → true
        // twoAsOne(3, 1, 2) → true
        // twoAsOne(3, 2, 2) → false
        System.out.println(lc.twoAsOne(1, 2, 3));

        //Given three ints, a b c, return true if b is greater than a, and c is greater than b. However, with the exception that if "bOk" is true, b does not need to be greater than a.
        // inOrder(1, 2, 4, false) → true
        // inOrder(1, 2, 1, false) → false
        // inOrder(1, 1, 2, true) → true
        System.out.println(lc.inOrder(1, 2, 4, false));

        //Given three ints, a b c, return true if they are in strict increasing order, such as 2 5 11, or 5 6 7, but not 6 5 7 or 5 5 7. However, with the exception that if "equalOk" is true, equality is allowed, such as 5 5 7 or 5 5 5.
        // inOrderEqual(2, 5, 11, false) → true
        // inOrderEqual(5, 7, 6, false) → false
        // inOrderEqual(5, 5, 7, true) → true
        System.out.println(lc.inOrderEqual(2, 5, 11, false));

        //Given three ints, a b c, return true if two or more of them have the same rightmost digit. The ints are non-negative. Note: the % "mod" operator computes the remainder, e.g. 17 % 10 is 7.
        // lastDigit(23, 19, 13) → true
        // lastDigit(23, 19, 12) → false
        // lastDigit(23, 19, 3) → true
        System.out.println(lc.lastDigit(23, 19, 13));

        //Given three ints, a b c, return true if one of them is 10 or more less than one of the others.
        // lessBy10(1, 7, 11) → true
        // lessBy10(1, 7, 10) → false
        // lessBy10(11, 1, 7) → true
        System.out.println(lc.lessBy10(1, 7, 11));

        //Return the sum of two 6-sided dice rolls, each in the range 1..6. However, if noDoubles is true, if the two dice show the same value, increment one die to the next value, wrapping around to 1 if its value was 6.
        // withoutDoubles(2, 3, true) → 5
        // withoutDoubles(3, 3, true) → 7
        // withoutDoubles(3, 3, false) → 6
        System.out.println(lc.withoutDoubles(2, 3, true));

        //Given two int values, return whichever value is larger. However if the two values have the same remainder when divided by 5, then the return the smaller value. However, in all cases, if the two values are the same, return 0. Note: the % "mod" operator computes the remainder, e.g. 7 % 5 is 2.
        // maxMod5(2, 3) → 3
        // maxMod5(6, 2) → 6
        // maxMod5(3, 2) → 3
        System.out.println(lc.maxMod5(2, 3));

        //You have a red lottery ticket showing ints a, b, and c, each of which is 0, 1, or 2. If they are all the value 2, the result is 10. Otherwise if they are all the same, the result is 5. Otherwise so long as both b and c are different from a, the result is 1. Otherwise the result is 0.
        // redTicket(2, 2, 2) → 10
        // redTicket(2, 2, 1) → 0
        // redTicket(0, 0, 0) → 5
        System.out.println(lc.redTicket(2, 2, 2));

        //You have a green lottery ticket, with ints a, b, and c on it. If the numbers are all different from each other, the result is 0. If all of the numbers are the same, the result is 20. If two of the numbers are the same, the result is 10.
        // greenTicket(1, 2, 3) → 0
        // greenTicket(2, 2, 2) → 20
        // greenTicket(1, 1, 2) → 10
        System.err.println(lc.greenTicket(1, 2, 3));

        //You have a blue lottery ticket, with ints a, b, and c on it. This makes three pairs, which we'll call ab, bc, and ac. Consider the sum of the numbers in each pair. If any pair sums to exactly 10, the result is 10. Otherwise if the ab sum is exactly 10 more than either bc or ac sums, the result is 5. Otherwise the result is 0.
        // blueTicket(9, 1, 0) → 10
        // blueTicket(9, 2, 0) → 0
        // blueTicket(6, 1, 4) → 10
        System.out.println(lc.blueTicket(9, 1, 0));

        //Given two ints, each in the range 10..99, return true if there is a digit that appears in both numbers, such as the 2 in 12 and 23. (Note: division, e.g. n/10, gives the left digit while the % "mod" n%10 gives the right digit.)
        // shareDigit(12, 23) → true
        // shareDigit(12, 43) → false
        // shareDigit(12, 44) → false
        System.out.println(lc.shareDigit(12, 23));

        //Given 2 non-negative ints, a and b, return their sum, so long as the sum has the same number of digits as a. If the sum has more digits than a, just return a without b. (Note: one way to compute the number of digits of a non-negative int n is to convert it to a string with String.valueOf(n) and then check the length of the string.)
        // sumLimit(2, 3) → 5
        // sumLimit(8, 3) → 8
        // sumLimit(8, 1) → 9
        System.out.println(lc.sumLimit(2, 3));

        //We want to make a row of bricks that is goal inches long. We have a number of small bricks (1 inch each) and big bricks (5 inches each). Return true if it is possible to make the goal by choosing from the given bricks. This is a little harder than it looks and can be done without any loops. See also: Introduction to MakeBricks
        // makeBricks(3, 1, 8) → true
        // makeBricks(3, 1, 9) → false
        // makeBricks(3, 2, 10) → true
        System.out.println(lc.makeBricks(3, 1, 8));

        //Given 3 int values, a b c, return their sum. However, if one of the values is the same as another of the values, it does not count towards the sum.
        // loneSum(1, 2, 3) → 6
        // loneSum(3, 2, 3) → 2
        // loneSum(3, 3, 3) → 0
        System.out.println(lc.loneSum(1, 2, 3));

        //Given 3 int values, a b c, return their sum. However, if one of the values is 13 then it does not count towards the sum and values to its right do not count. So for example, if b is 13, then both b and c do not count.
        // luckySum(1, 2, 3) → 6
        // luckySum(1, 2, 13) → 3
        // luckySum(1, 13, 3) → 1
        System.out.println(lc.luckySum(1, 2, 3));

        //Given 3 int values, a b c, return their sum. However, if any of the values is a teen -- in the range 13..19 inclusive -- then that value counts as 0, except 15 and 16 do not count as a teens. Write a separate helper "public int fixTeen(int n) {"that takes in an int value and returns that value fixed for the teen rule. In this way, you avoid repeating the teen code 3 times (i.e. "decomposition"). Define the helper below and at the same indent level as the main noTeenSum().
        // noTeenSum(1, 2, 3) → 6
        // noTeenSum(2, 13, 1) → 3
        // noTeenSum(2, 1, 14) → 3
        System.out.println(lc.noTeenSum(1, 2, 3));

        //For this problem, we'll round an int value up to the next multiple of 10 if its rightmost digit is 5 or more, so 15 rounds up to 20. Alternately, round down to the previous multiple of 10 if its rightmost digit is less than 5, so 12 rounds down to 10. Given 3 ints, a b c, return the sum of their rounded values. To avoid code repetition, write a separate helper "public int round10(int num) {" and call it 3 times. Write the helper entirely below and at the same indent level as roundSum().
        // roundSum(16, 17, 18) → 60
        // roundSum(12, 13, 14) → 30
        // roundSum(6, 4, 4) → 10
        System.out.println(lc.roundSum(16, 17, 18));

        //Given three ints, a b c, return true if one of b or c is "close" (differing from a by at most 1), while the other is "far", differing from both other values by 2 or more. Note: Math.abs(num) computes the absolute value of a number.
        // closeFar(1, 2, 10) → true
        // closeFar(1, 2, 3) → false
        // closeFar(4, 1, 3) → true
        System.out.println(lc.closeFar(1, 2, 10));

        //Given 2 int values greater than 0, return whichever value is nearest to 21 without going over. Return 0 if they both go over.
        // blackjack(19, 21) → 21
        // blackjack(21, 19) → 21
        // blackjack(19, 22) → 19
        System.out.println(lc.blackjack(19, 21));

        //Given three ints, a b c, one of them is small, one is medium and one is large. Return true if the three values are evenly spaced, so the difference between small and medium is the same as the difference between medium and large.
        // evenlySpaced(2, 4, 6) → true
        // evenlySpaced(4, 6, 2) → true
        // evenlySpaced(4, 6, 3) → false
        System.out.println(lc.evenlySpaced(2, 4, 6));

        //We want make a package of goal kilos of chocolate. We have small bars (1 kilo each) and big bars (5 kilos each). Return the number of small bars to use, assuming we always use big bars before small bars. Return -1 if it can't be done.
        // makeChocolate(4, 1, 9) → 4
        // makeChocolate(4, 1, 10) → -1
        // makeChocolate(4, 1, 7) → 2
        System.out.println(lc.makeChocolate(4, 1, 9));

        //Modify and return the given map as follows: if the key "a" has a value, set the key "b" to have that value, and set the key "a" to have the value "". Basically "b" is a bully, taking the value and replacing it with the empty string.
        // mapBully({"a": "candy", "b": "dirt"}) → {"a": "", "b": "candy"}
        // mapBully({"a": "candy"}) → {"a": "", "b": "candy"}
        // mapBully({"a": "candy", "b": "carrot", "c": "meh"}) → {"a": "", "b": "candy", "c": "meh"}
        System.out.println(lc.mapBully(new HashMap<String, String>() {{
            put("a", "candy");
            put("b", "dirt");
        }}));

        //Modify and return the given map as follows: if the key "a" has a value, set the key "b" to have that same value. In all cases remove the key "c", leaving the rest of the map unchanged.
        // mapShare({"a": "aaa", "b": "bbb", "c": "ccc"}) → {"a": "aaa", "b": "aaa"}
        // mapShare({"b": "xyz", "c": "ccc"}) → {"b": "xyz"}
        // mapShare({"a": "aaa", "c": "meh", "d": "hi"}) → {"a": "aaa", "b": "aaa", "d": "hi"}
        System.out.println(lc.mapShare(new HashMap<String, String>() {{
            put("a", "aaa");
            put("b", "bbb");
            put("c", "ccc");
        }}));

        //Modify and return the given map as follows: for this problem the map may or may not contain the "a" and "b" keys. If both keys are present, append their 2 string values together and store the result under the key "ab".
        // mapAB({"a": "Hi", "b": "There"}) → {"a": "Hi", "ab": "HiThere", "b": "There"}
        // mapAB({"a": "Hi"}) → {"a": "Hi"}
        // mapAB({"b": "There"}) → {"b": "There"}
        System.out.println(lc.mapAB(new HashMap<String, String>() {{
            put("a", "Hi");
            put("b", "There");
        }}));

        //Given a map of food keys and topping values, modify and return the map as follows: if the key "ice cream" is present, set its value to "cherry". In all cases, set the key "bread" to have the value "butter".
        // topping1({"ice cream": "peanuts"}) → {"bread": "butter", "ice cream": "cherry"}
        // topping1({}) → {"bread": "butter"}
        // topping1({"pancake": "syrup"}) → {"bread": "butter", "pancake": "syrup"}
        System.out.println(lc.topping1(new HashMap<String, String>() {{
            put("ice cream", "peanuts");
        }}));

        //Given a map of food keys and their topping values, modify and return the map as follows: if the key "ice cream" has a value, set that as the value for the key "yogurt" also. If the key "spinach" has a value, change that value to "nuts".
        // topping2({"ice cream": "cherry"}) → {"yogurt": "cherry", "ice cream": "cherry"}
        // topping2({"spinach": "dirt", "ice cream": "cherry"}) → {"yogurt": "cherry", "spinach": "nuts", "ice cream": "cherry"}
        // topping2({"yogurt": "salt"}) → {"yogurt": "salt"}
        System.out.println(lc.topping2(new HashMap<String, String>() {{
            put("ice cream", "cherry");
        }}));

        //Given a map of food keys and topping values, modify and return the map as follows: if the key "potato" has a value, set that as the value for the key "fries". If the key "salad" has a value, set that as the value for the key "spinach".
        // topping3({"potato": "ketchup"}) → {"potato": "ketchup", "fries": "ketchup"}
        // topping3({"potato": "butter"}) → {"potato": "butter", "fries": "butter"}
        // topping3({"salad": "oil", "potato": "ketchup"}) → {"spinach": "oil", "salad": "oil", "potato": "ketchup", "fries": "ketchup"}
        System.out.println(lc.topping3(new HashMap<String, String>() {{
            put("potato", "ketchup");
        }}));

        //Modify and return the given map as follows: if the keys "a" and "b" are both in the map and have equal values, remove them both.
        // mapAB2({"a": "aaa", "b": "aaa", "c": "cake"}) → {"c": "cake"}
        // mapAB2({"a": "aaa", "b": "bbb"}) → {"a": "aaa", "b": "bbb"}
        // mapAB2({"a": "aaa", "b": "bbb", "c": "aaa"}) → {"a": "aaa", "b": "bbb", "c": "aaa"}
        System.out.println(lc.mapAB2(new HashMap<String, String>() {{
            put("a", "aaa");
            put("b", "aaa");
            put("c", "cake");
        }}));

        //Modify and return the given map as follows: if exactly one of the keys "a" or "b" has a value in the map (but not both), set the other to have that same value in the map.
        // mapAB3({"a": "aaa", "c": "cake"}) → {"a": "aaa", "b": "aaa", "c": "cake"}
        // mapAB3({"b": "bbb", "c": "cake"}) → {"a": "bbb", "b": "bbb", "c": "cake"}
        // mapAB3({"a": "aaa", "b": "bbb", "c": "cake"}) → {"a": "aaa", "b": "bbb", "c": "cake"}
        System.out.println(lc.mapAB3(new HashMap<String, String>() {{
            put("a", "aaa");
            put("c", "cake");
        }}));

        //Modify and return the given map as follows: if the keys "a" and "b" have values that have different lengths, then set "c" to have the longer value. If the values exist and have the same length, change them both to the empty string in the map.
        // mapAB4({"a": "aaa", "b": "bb", "c": "cake"}) → {"a": "aaa", "b": "bb", "c": "aaa"}
        // mapAB4({"a": "aa", "b": "bbb", "c": "cake"}) → {"a": "aa", "b": "bbb", "c": "bbb"}
        // mapAB4({"a": "aa", "b": "bbb"}) → {"a": "aa", "b": "bbb", "c": "bbb"}
        System.out.println(lc.mapAB4(new HashMap<String, String>() {{
            put("a", "aaa");
            put("b", "bb");
            put("c", "cake");
        }}));

        //Given an array of strings, return a Map<String, Integer> containing a key for every different string in the array, always with the value 0. For example the string "hello" makes the pair "hello":0. We'll do more complicated counting later, but for this problem the value is simply 0.
        // word0(["a", "b", "a", "b"]) → {"a": 0, "b": 0}
        // word0(["a", "b", "a", "c", "b"]) → {"a": 0, "b": 0, "c": 0}
        // word0(["c", "b", "a"]) → {"a": 0, "b": 0, "c": 0}
        System.out.println(lc.word0(new String[]{"a", "b", "a", "b"}));

        //Given an array of strings, return a Map<String, Integer> containing a key for every different string in the array, and the value is that string's length.
        // wordLen(["a", "bb", "a", "bb"]) → {"bb": 2, "a": 1}
        // wordLen(["this", "and", "that", "and"]) → {"that": 4, "and": 3, "this": 4}
        // wordLen(["code", "code", "code", "bug"]) → {"code": 4, "bug": 3}
        System.out.println(lc.wordLen(new String[]{"a", "bb", "a", "bb"}));

        //Given an array of non-empty strings, create and return a Map<String, String> as follows: for each string add its first character as a key with its last character as the value.
        // pairs(["code", "bug"]) → {"b": "g", "c": "e"}
        // pairs(["man", "moon", "main"]) → {"m": "n"}
        // pairs(["man", "moon", "good", "night"]) → {"g": "d", "m": "n", "n": "t"}
        System.out.println(lc.pairs(new String[]{"code", "bug"}));

        //The classic word-count algorithm: given an array of strings, return a Map<String, Integer> with a key for each different string, with the value the number of times that string appears in the array.
        // wordCount(["a", "b", "a", "c", "b"]) → {"a": 2, "b": 2, "c": 1}
        // wordCount(["c", "b", "a"]) → {"a": 1, "b": 1, "c": 1}
        // wordCount(["c", "c", "c", "c"]) → {"c": 4}
        System.out.println(lc.wordCount(new String[]{"a", "b", "a", "c", "b"}));

        //Given an array of non-empty strings, return a Map<String, String> with a key for every different first character seen, with the value of all the strings starting with that character appended together in the order they appear in the array.
        // firstChar(["salt", "tea", "soda", "toast"]) → {"s": "saltsoda", "t": "teatoast"}
        // firstChar(["aa", "bb", "cc", "aAA", "cCC", "d"]) → {"a": "aaaAA", "b": "bb", "c": "cccCC", "d": "d"}
        // firstChar([]) → {}
        System.out.println(lc.firstChar(new String[]{"salt", "tea", "soda", "toast"}));

        //Loop over the given array of strings to build a result string like this: when a string appears the 2nd, 4th, 6th, etc. time in the array, append the string to the result. Return the empty string if no string appears a 2nd time.
        // wordAppend(["a", "b", "a"]) → "a"
        // wordAppend(["a", "b", "a", "c", "a", "d", "a"]) → "aa"
        // wordAppend(["a", "", "a"]) → "a"
        System.out.println(lc.wordAppend(new String[]{"a", "b", "a"}));

        //Given an array of strings, return a Map<String, Boolean> where each different string is a key and its value is true if that string appears 2 or more times in the array.
        // wordMultiple(["a", "b", "a", "c", "b"]) → {"a": true, "b": true, "c": false}
        // wordMultiple(["c", "b", "a"]) → {"a": false, "b": false, "c": false}
        // wordMultiple(["c", "c", "c", "c"]) → {"c": true}
        System.out.println(lc.wordMultiple(new String[]{"a", "b", "a", "c", "b"}));

        //We'll say that 2 strings "match" if they are non-empty and their first chars are the same. Loop over and then return the given array of non-empty strings as follows: if a string matches an earlier string in the array, swap the 2 strings in the array. When a position in the array has been swapped, it no longer matches anything. Using a map, this can be solved making just one pass over the array. More difficult than it looks.
        // allSwap(["ab", "ac"]) → ["ac", "ab"]
        // allSwap(["ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz"]) → ["ay", "by", "cy", "cx", "bx", "ax", "azz", "aaa"]
        // allSwap(["ax", "bx", "ay", "by", "ai", "aj", "bx", "by"]) → ["ay", "by", "ax", "bx", "aj", "ai", "by", "bx"]
        System.out.println(Arrays.toString(lc.allSwap(new String[]{"ab", "ac"})));

        //We'll say that 2 strings "match" if they are non-empty and their first chars are the same. Loop over and then return the given array of non-empty strings as follows: if a string matches an earlier string in the array, swap the 2 strings in the array. A particular first char can only cause 1 swap, so once a char has caused a swap, its later swaps are disabled. Using a map, this can be solved making just one pass over the array. More difficult than it looks.
        // firstSwap(["ab", "ac"]) → ["ac", "ab"]
        // firstSwap(["ax", "bx", "cx", "cy", "by", "ay", "aaa", "azz"]) → ["ay", "by", "cy", "cx", "bx", "ax", "aaa", "azz"]
        // firstSwap(["ax", "bx", "ay", "by", "ai", "aj", "bx", "by"]) → ["ay", "by", "ax", "bx", "ai", "aj", "bx", "by"]
        System.out.println(Arrays.toString(lc.firstSwap(new String[]{"ab", "ac"})));

        //Given n of 1 or more, return the factorial of n, which is n * (n-1) * (n-2) ... 1. Compute the result recursively (without loops).
        // factorial(1) → 1
        // factorial(2) → 2
        // factorial(3) → 6
        System.out.println(lc.factorial(1));

        //We have a number of bunnies and each bunny has two big floppy ears. We want to compute the total number of ears across all the bunnies recursively (without loops or multiplication).
        // bunnyEars(0) → 0
        // bunnyEars(1) → 2
        // bunnyEars(2) → 4
        System.out.println(lc.bunnyEars(0));

        //The fibonacci sequence is a famous bit of mathematics, and it happens to have a recursive definition. The first two values in the sequence are 0 and 1 (essentially 2 base cases). Each subsequent value is the sum of the previous two values, so the whole sequence is: 0, 1, 1, 2, 3, 5, 8, 13, 21 and so on. Define a recursive fibonacci(n) method that returns the nth fibonacci number, with n=0 representing the start of the sequence.
        // fibonacci(0) → 0
        // fibonacci(1) → 1
        // fibonacci(2) → 1
        System.out.println(lc.fibonacci(0));

        //We have bunnies standing in a line, numbered 1, 2, ... The odd bunnies (1, 3, ..) have the normal 2 ears. The even bunnies (2, 4, ..) we'll say have 3 ears, because they each have a raised foot. Recursively return the number of "ears" in the bunny line 1, 2, ... n (without loops or multiplication).
        // bunnyEars2(0) → 0
        // bunnyEars2(1) → 2
        // bunnyEars2(2) → 5
        System.out.println(lc.bunnyEars2(0));

        //We have triangle made of blocks. The topmost row has 1 block, the next row down has 2 blocks, the next row has 3 blocks, and so on. Compute recursively (no loops or multiplication) the total number of blocks in such a triangle with the given number of rows.
        // triangle(0) → 0
        // triangle(1) → 1
        // triangle(2) → 3
        System.out.println(lc.triangle(0));

        //Given a non-negative int n, return the sum of its digits recursively (no loops). Note that mod (%) by 10 yields the rightmost digit (126 % 10 is 6), while divide (/) by 10 removes the rightmost digit (126 / 10 is 12).
        // sumDigits(126) → 9
        // sumDigits(49) → 13
        // sumDigits(12) → 3
        System.out.println(lc.sumDigits(126));

        //Given a non-negative int n, return the count of the occurrences of 7 as a digit, so for example 717 yields 2. (no loops). Note that mod (%) by 10 yields the rightmost digit (126 % 10 is 6), while divide (/) by 10 removes the rightmost digit (126 / 10 is 12).
        // count7(717) → 2
        // count7(7) → 1
        // count7(123) → 0
        System.out.println(lc.count7(717));

        //Given a non-negative int n, compute recursively (no loops) the count of the occurrences of 8 as a digit, except that an 8 with another 8 immediately to its left counts double, so 8818 yields 4. Note that mod (%) by 10 yields the rightmost digit (126 % 10 is 6), while divide (/) by 10 removes the rightmost digit (126 / 10 is 12).
        // count8(8) → 1
        // count8(818) → 2
        // count8(8818) → 4
        System.out.println(lc.count8(8));

        //Given base and n that are both 1 or more, compute recursively (no loops) the value of base to the n power, so powerN(3, 2) is 9 (3 squared).
        // powerN(3, 1) → 3
        // powerN(3, 2) → 9
        // powerN(3, 3) → 27
        System.out.println(lc.powerN(3, 1));

        //Given a string, compute recursively (no loops) the number of lowercase 'x' chars in the string.
        // countX("xxhixx") → 4
        // countX("xhixhix") → 3
        // countX("hi") → 0
        System.out.println(lc.countX("xxhixx"));

        //Given a string, compute recursively (no loops) the number of times lowercase "hi" appears in the string.
        // countHi("xxhixx") → 1
        // countHi("xhixhix") → 2
        // countHi("hi") → 1
        System.out.println(lc.countHi("xxhixx"));
    }
}
